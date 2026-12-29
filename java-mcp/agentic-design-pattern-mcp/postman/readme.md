# Postman REST and MCP Collections

This folder contains generated YAML collections for testing SimpleApi directly and SimpleMcp through MCP. This review describes the saved files; it did not run requests or modify their configuration.

## 1. Directory structure

```text
postman/
├── .postman/
│   ├── resources.yaml
│   └── workflows.yaml
└── postman/
    ├── collections/
    │   ├── MCP Blog - API/
    │   │   ├── .resources/definition.yaml
    │   │   ├── List Products.request.yaml
    │   │   ├── Add Desk Lamp.request.yaml
    │   │   └── Delete Desk Lamp.request.yaml
    │   └── MCP Blog - MCP/
    │       ├── .resources/definition.yaml
    │       └── Load Capabilities.request.yaml
    └── specs/
        ├── MCP Blog - API/MCP Blog - API.yaml
        └── MPC Blog - MCP Client/MPC Blog - MCP Client.yaml
```

The outer folder is the project root. The inner `postman` folder holds generated resources. The existing MCP specification name uses `MPC`; that spelling is preserved here.

## 2. Workspace mappings and synchronization

[resources.yaml](.postman/resources.yaml) identifies the Postman Cloud workspace and maps local collections to cloud collection IDs:

```yaml
workspace:
  id: 7fa9d7c9-2a43-4e35-81da-8a2df57c88ee
cloudResources:
  collections:
    ../postman/collections/MCP Blog - MCP: 6b32d401972f1b68b7729750
    ../postman/collections/MCP Blog - API: 32006972-7b241473-16f2-424d-935c-4f0ff2454e24
```

Paths are relative to `.postman`. `localResources.specs` lists the OpenAPI files, and `resourceNameMappings.specs` provides their display names. These mappings do not grant cloud access or automatically commit or push to GitHub.

[workflows.yaml](.postman/workflows.yaml) declares both specification-to-collection and collection-to-specification relationships. Each pair sets:

```yaml
options:
  syncExamples: false
  deleteOrphanedRequests: false
```

This is declarative synchronization metadata, not an executable test workflow or continuous synchronization process.

## 3. Collection definitions and authentication

Both collection directories contain `.resources/definition.yaml`:

```yaml
$kind: collection
description: ""
variables:
  - key: auth_password_0p46
    secret: true
```

Each collection declares its own password variable without exporting its value. Supply `auth_password_0p46` with the demo password, `password`, in each collection's Postman configuration.

All saved requests use:

```yaml
auth:
  type: basic
  credentials:
    username: bob
    password: "{{auth_password_0p46}}"
```

Postman resolves the variable and sends Basic authentication. `secret: true` marks the variable as sensitive; it does not supply its value.

The API collection authenticates to SimpleApi. The MCP collection authenticates to SimpleMcp, which independently uses its configured Bob credentials for downstream REST calls.

## 4. REST API collection

[MCP Blog - API](<postman/collections/MCP Blog - API>) saves three HTTP requests:

| Order | Request | Method and URL |
|---|---|---|
| 1000 | List Products | `GET http://localhost:8083/products` |
| 2000 | Add Desk Lamp | `POST http://localhost:8083/products` |
| 3000 | Delete Desk Lamp | `DELETE http://localhost:8083/products/13` |

The request kind and HTTP settings are explicit:

```yaml
$kind: http-request
url: http://localhost:8083/products
method: GET
```

The add request's JSON body is equivalent to:

```json
{"name": "Desk Lamp"}
```

Expected application responses are HTTP 200 for listing, HTTP 201 with the generated product for adding, and HTTP 204 for deletion.

Deletion uses the literal ID 13. No script extracts the ID from the add response. Check the actual generated ID before deleting. The API returns HTTP 204 even when the requested ID does not exist.

`order` controls request ordering. The collection has no exported test assertions or scripts that chain requests automatically.

## 5. MCP collection and its saved message

[MCP Blog - MCP](<postman/collections/MCP Blog - MCP>) has one saved request, [Load Capabilities](<postman/collections/MCP Blog - MCP/Load Capabilities.request.yaml>):

```yaml
$kind: mcp-request
description: ""
transport: sse
url: http://localhost:8082/mcp
```

The MCP request kind selects Postman's MCP client. The URL targets SimpleMcp rather than SimpleApi.

Despite its name, the request currently saves an invocation that adds Lava Lamp:

```yaml
message: |-
  {
    "method": "tools/call",
    "params": {
      "name": "addProduct",
      "arguments": {
        "name": "Lava Lamp"
      }
    }
  }
```

Loading capabilities discovers available operations. Running the saved message requests creation of Lava Lamp; the request title does not change the message's behavior.

Only this message is saved. The export contains no separate list/delete invocations, PDF reads, or prompt retrievals. Interactive calls are not necessarily saved as separate request files.

```yaml
settings:
  version: auto
  strictSSL: false
  requestTimeout: 0
```

- `version: auto` leaves protocol-version selection to Postman.
- `strictSSL: false` records certificate verification as disabled. The saved connection uses plain HTTP, so certificates are not involved.
- `requestTimeout: 0` records a zero timeout setting rather than a positive request deadline.

**Transport detail to review:** the export literally records `transport: sse`, while SimpleMcp uses `spring.ai.mcp.server.protocol=MODERN`. These settings belong to different applications and should not be treated as equivalent protocol declarations. The files alone do not establish how this Postman version interprets its exported transport label. Verify connection behavior when reopening the collection; this review did not change or rerun it.

## 6. Generated OpenAPI specifications

The [API specification](<postman/specs/MCP Blog - API/MCP Blog - API.yaml>) uses OpenAPI 3.0.0. It describes the server on port 8083, GET and POST at `/products`, DELETE at `/products/13`, Basic authentication, and an example product body.

```yaml
components:
  securitySchemes:
    BasicAuth:
      type: http
      scheme: basic
```

This specification is minimal: operations contain `responses: {}`, without response codes or schemas. Its delete path is a fixed example rather than a parameterized `/products/{id}`. It does not configure the Java application.

The [MCP-named specification](<postman/specs/MPC Blog - MCP Client/MPC Blog - MCP Client.yaml>) is an empty OpenAPI scaffold:

```yaml
openapi: 3.0.0
info:
  title: MPC Blog - MCP Client
  version: 1.0.0
  description: ''
servers: []
paths: {}
```

It does not describe MCP tools, resources, prompts, or messages. The MCP connection and saved invocation are in the `.request.yaml` file. The synchronization metadata does not make this empty specification a complete MCP contract.

## 7. Running and interpreting the demonstrations

For REST requests:

1. Start SimpleApi on port 8083.
2. Supply the API collection's password variable.
3. Run list and add.
4. Check the generated ID before running delete.

```text
Postman → SimpleApi → in-memory H2
```

For MCP requests:

1. Start SimpleApi on port 8083 and SimpleMcp on port 8082.
2. Supply the MCP collection's password variable.
3. Connect and load capabilities.
4. Inspect the saved message before running: it currently adds Lava Lamp.
5. Select other tools, resources, or prompts interactively as needed.

```text
Postman → SimpleMcp → SimpleApi → in-memory H2
```

Neither collection calls OpenAI or runs SimpleApplication. Reading the PDF returns catalog content; retrieving `summarize-catalog` returns instructions. Neither generates an LLM summary by itself.

These are saved request definitions rather than automated verification suites. No exported assertions verify authentication failures, response contents, PDF decoding, prompt contents, or cleanup. Repeating the MCP message can create duplicate Lava Lamp products because the API allows duplicate names.

The database resets when SimpleApi's JVM stops. The MCP PDF remains the static initial catalog and does not reflect later additions or deletions.

For Java application architecture and security, see the [parent README](../README.MD).

> **Note:** This document was generated by Codex.
