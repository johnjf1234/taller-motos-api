# Taller de Motos API — Arquitectura Limpia (KISS)

Tarea Semana 3 · Desarrollo de Software I (UISRAEL)

Sistema para agendar citas en un taller de motos.

## Roles (encabezado `X-Usuario-Id`)

- **ADMINISTRADOR** (id 1, se crea al arrancar): crea/modifica/elimina técnicos y clientes, asigna técnicos, consulta requerimientos por técnico, citas por estado y NPS.
- **TECNICO**: inicia la cita a su hora, reporta avances (repuestos + foto) y finaliza.
- **CLIENTE**: agenda, consulta el estado (A TIEMPO / DEMORADO), recibe notificaciones, informa su kilometraje y califica (NPS 0-10).

## Endpoints principales

| Método | Ruta | Rol |
|---|---|---|
| POST/GET/PUT/DELETE | `/api/usuarios` | ADMINISTRADOR |
| GET | `/api/usuarios/{id}/requerimientos` | ADMINISTRADOR |
| POST | `/api/citas` | CLIENTE |
| PUT | `/api/citas/{id}/asignar/{tecnicoId}` | ADMINISTRADOR |
| POST | `/api/citas/{id}/solicitar-informacion` | ADMINISTRADOR |
| PUT | `/api/citas/{id}/kilometraje` | CLIENTE |
| PUT | `/api/citas/{id}/iniciar` | TECNICO |
| POST | `/api/citas/{id}/avances` (form-data) | TECNICO |
| PUT | `/api/citas/{id}/finalizar` | TECNICO |
| PUT | `/api/citas/{id}/calificar` | CLIENTE |
| GET | `/api/citas/notificaciones` · `/api/citas/mis-citas` | CLIENTE / TECNICO |
| GET | `/api/citas/{id}` · `/api/citas/{id}/avances` · `/api/citas/nps` | — |

Base de datos: PostgreSQL `taller_motos`; contraseña en la variable `DB_PASSWORD`.
