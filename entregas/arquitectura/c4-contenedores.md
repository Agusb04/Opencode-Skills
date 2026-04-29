## Proposito
Describir los contenedores principales del sistema.

```mermaid
flowchart LR
  ClienteWeb --> BackendAPI
  BackendAPI --> Persistencia[Base de Datos]
```