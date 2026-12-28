# Sistema de Pedidos y Aprobaciones

Proyecto base del laboratorio de la Sesión 1. Los pasos 1 y 2 ya están hechos: proyecto con sus clases y prueba, y `analisis.schema.json`.

Necesitas JDK 25, Git, `jq` y Claude Code con sesión iniciada. En Windows, usa Git Bash. Ejecuta todo dentro de esta carpeta.

## 1. Comprueba que compila

```bash
./mvnw verify
```

La primera vez descarga Maven y las dependencias. Debe terminar en `BUILD SUCCESS`, con 4 pruebas ejecutadas.

## 2. Guarda el punto de partida

```bash
git init
git add .
git commit -m "chore: proyecto inicial"
```

## 3. Lanza el agente

```bash
claude -p "Ticket PED-123: los pedidos grandes los debe aprobar gerencia general. Que avise por correo y que funcione cuanto antes. Lee el código. No implementes nada. Lista las preguntas para el autor, los archivos que cambiarían y el riesgo." \
  --allowedTools "Read" \
  --permission-mode dontAsk \
  --max-turns 15 \
  --output-format json \
  --json-schema "$(cat analisis.schema.json)" > analisis.json
```

## 4. Mira el resultado

```bash
jq '.is_error, .structured_output, .total_cost_usd' analisis.json
git status --short
```

`git status` solo debe mostrar `analisis.json`: el agente leyó, pero no cambió nada.
