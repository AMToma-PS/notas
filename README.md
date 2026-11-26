# Ejercicio: Notas de un alumno con integración continua

## Objetivo

1. Crear un workflow de GitHub Actions que, en cada `push`:
   - compile el proyecto Java,
   - ejecute `NotasTest`,
   - ejecute `Main`.
2. Comprobar en la pestaña **Actions** que el test falla.
3. Encontrar el fallo del código, corregirlo y hacer `push` hasta que todo salga en verde.

## Archivos

| Archivo | Descripción |
|---|---|
| `Notas.java` | Clase con `media()` y `aprobado()` (se aprueba con un 5 o más) |
| `NotasTest.java` | Test con `assert` |
| `Main.java` | Programa principal que muestra la nota media y si está aprobado |

El workflow (`.github/workflows/...`) lo tienes que crear tú.
