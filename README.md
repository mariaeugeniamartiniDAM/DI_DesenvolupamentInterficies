# Reloj digital con alarma - DAM

Componente JavaBean de reloj digital para NetBeans, con alarma y eventos,
junto con un formulario de prueba.

## Contenido

- `RelojDigital/`: proyecto Maven con el componente.
  - `Reloj.RelojDigitalBean`: componente que hereda de `JLabel`.
  - `Reloj.AlarmaEvent`: evento que hereda de `EventObject`.
  - `Reloj.AlarmaListener`: interfaz para recibir la alarma.
- `PruebaRelojDigital/`: proyecto Maven con el formulario de prueba.

## Ejecución

1. Abrir `RelojDigital/` en NetBeans y ejecutar **Build**.
2. Abrir `PruebaRelojDigital/` y ejecutar la clase `pruebarelojdigital.FormularioVisual`.
