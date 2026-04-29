## Proposito
Representar los componentes internos del backend.

```mermaid
flowchart LR
  Controller --> Service
  Service --> Domain
  Service --> Repository
```