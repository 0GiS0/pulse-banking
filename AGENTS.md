# AGENTS.md

## Convenciones de colaboración para este repositorio

- Usa `GH_PAGER=cat` en comandos de `gh` para evitar bloqueos por paginación dentro de VS Code.
- Sigue GitHub Flow como estrategia de trabajo.
- Cuando se pida una tarea nueva, crea siempre una rama nueva antes de empezar a implementarla. No reutilices una rama anterior para trabajo distinto.
- Mantén issues y PRs en español.
- Los títulos de issues deben incluir un emoji y seguir la estética visual ya usada en el repositorio.
- Al crear issues, usa labels existentes y asigna el milestone que mejor encaje con el alcance real del trabajo.
- Cuando se reporte un bug, documenta la experiencia observada, el resultado esperado y los pasos para reproducirlo.
- Mantén los commits y las PRs enfocados. No mezcles cambios no relacionados en la misma rama o en el mismo commit.
- Antes de hacer un commit, ejecuta siempre las pruebas relevantes del área tocada: si el cambio afecta al backend, corre los tests de Java; si afecta al frontend, corre las comprobaciones del frontend antes de confirmar el cambio.
- Si aparecen cambios colaterales en `package.json` o `package-lock.json`, revísalos antes de incluirlos y evita meter ruido técnico en PRs funcionales.
- Antes de asumir que algo es un problema de navegación o routing en frontend, comprueba si hay errores de runtime en el navegador.
- Si una corrección requiere cambios en backend o frontend fuera del alcance inicial pero son necesarios para que la CI pase, inclúyelos de forma mínima y explícita.