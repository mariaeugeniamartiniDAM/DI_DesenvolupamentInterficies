# Reloj digital con alarma - DAM

Componente JavaBean de reloj digital para NetBeans, con alarma y eventos,
junto con un formulario de prueba.

## Contenido

- `ProyectoRelojDigital/`: proyecto Maven con el componente.
  - `Reloj.RelojDigitalBean`: componente que hereda de `JLabel`.
  - `Reloj.AlarmaEvent`: evento que hereda de `EventObject`.
  - `Reloj.AlarmaListener`: interfaz para recibir la alarma.
- `PruebaRelojDigital/`: proyecto Maven con el formulario de prueba.
