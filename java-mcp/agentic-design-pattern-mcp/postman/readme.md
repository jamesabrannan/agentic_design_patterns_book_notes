# Postman Collections

This folder stores Postman collections as directories of YAML files. Each request has its own file; supporting files define the collection and associate local resources with a Postman Cloud workspace.

The files currently contain the REST API collection only. They do not contain an exported MCP collection, MCP tool request, PDF resource request, or prompt request.

## 1. Directory structure

```text
postman/
├── .postman/
│   └── resources.yaml
├── MCP Blog - API/
│   ├── .resources/
│   │   └── definition.yaml
│   ├── List Products.request.yaml
│   ├── Add Desk Lamp.request.yaml
│   └── Delete Desk Lamp.request.yaml
└── postman/
    └── globals/
        └── workspace.globals.yaml
```

The nested `postman` directory contains generated workspace-level data. It is separate from the collection directory.

## 2. Workspace and collection mapping

[.postman/resources.yaml](.postman/resources.yaml) connects local files to their corresponding Postman Cloud resources:

```yaml
workspace:
  id: 7fa9d7c9-2a43-4e35-81da-8a2df57c88ee

localResources:
  collections:
    - ../MCP Blog - API

cloudResources:
  collections:
    ../MCP Blog - API: 32006972-7b241473-16f2-424d-935c-4f0ff2454e24
```

| Section | Purpose |
|---|---|
| `workspace` | Identifies the associated Postman workspace |
| `localResources` | Identifies the local collection directory |
| `cloudResources` | Associates the directory with an existing cloud collection |

The relative path starts from `.postman`, so `../MCP Blog - API` points to the adjacent collection folder.

This mapping lets Postman associate local edits with an existing collection. It does not automatically commit or push files to GitHub. Access to the referenced cloud workspace still requires the appropriate Postman account permissions.

## 3. Collection definition and authentication variable

[MCP Blog - API/.resources/definition.yaml](<MCP Blog - API/.resources/definition.yaml>) defines the collection:

```yaml
$kind: collection
description: ""
variables:
  - key: auth_password_0p46
    secret: true
```

`$kind: collection` identifies the directory as a Postman collection.

The variable provides a named password placeholder. Its value is not present in the exported definition. To run these requests elsewhere, supply `auth_password_0p46` with the local demo password, `password`, through Postman.

`secret: true` marks the variable as sensitive. It does not supply its value or make the collection self-contained. The demo username is `bob`.

## 4. Request files

Each `.request.yaml` file defines one HTTP request.

### List products

[List Products.request.yaml](<MCP Blog - API/List Products.request.yaml>):

```yaml
$kind: http-request
url: http://localhost:8083/products
method: GET
auth:
  type: basic
  credentials:
    username: bob
    password: "{{auth_password_0p46}}"
order: 1000
```

Postman resolves the password variable, constructs HTTP Basic authentication, sends the request to SimpleApi, and displays the response. The filename identifies the request, and `order` controls its position in the collection.

### Add a product

[Add Desk Lamp.request.yaml](<MCP Blog - API/Add Desk Lamp.request.yaml>) sends a POST request with a JSON body:

```yaml
$kind: http-request
url: http://localhost:8083/products
method: POST
body:
  type: json
  content: "{\r\n  \"name\": \"Desk Lamp\"\r\n}"
```

The escaped body represents:

```json
{
  "name": "Desk Lamp"
}
```

The request also includes the same Basic authentication configuration as the list request. SimpleApi returns HTTP 201 and the created product's generated ID and name.

### Delete a product

[Delete Desk Lamp.request.yaml](<MCP Blog - API/Delete Desk Lamp.request.yaml>) contains:

```yaml
$kind: http-request
url: http://localhost:8083/products/13
method: DELETE
```

It also uses Bob's Basic authentication. The request targets ID 13; its name does not make Postman look up a product named Desk Lamp. SimpleApi returns HTTP 204 even if the ID does not exist.

## 5. Ordering and workflow limitations

| Order | Request |
|---|---|
| `1000` | List Products |
| `2000` | Add Desk Lamp |
| `3000` | Delete Desk Lamp |

These files save an ordered set of requests, not a complete automated create-and-delete workflow.

The deletion ID is hard-coded to `13`. No script extracts the ID from the add response or substitutes it into the delete URL. On a freshly started API containing the 12 seed products, the first added product normally receives ID 13. After other operations, that assumption may no longer hold.

Check the add response and update the deletion ID before deleting. There are no assertions or test scripts in these files to verify response codes, returned names, or cleanup.

## 6. Workspace globals

[workspace.globals.yaml](postman/globals/workspace.globals.yaml) contains:

```yaml
name: Globals
values: []
```

No global variables are defined. The password placeholder is declared at the collection level.

## 7. Relationship to the demo applications

Start SimpleApi on port 8083 and supply the collection password variable before running the requests.

These requests follow this path:

```text
Postman → SimpleApi → in-memory H2
```

They do not use SimpleMcp, SimpleApplication, or OpenAI. Every saved request explicitly declares `$kind: http-request` and targets port 8083.

The MCP server is a separate application at `http://localhost:8082/mcp`. Saving its Postman collection into this local project is a separate step. Merely using YAML does not make an HTTP request an MCP request.

For the application architecture and security implementation, see the [parent README](../README.MD).

> **Note:** This document was generated by Codex.
