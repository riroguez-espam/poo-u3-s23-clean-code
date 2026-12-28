---
name: static-code-analysis-rules
description: Defines and applies the three basic static code analysis rules for Java source lines in AnalizadorCalidad (empty catch blocks, single-letter variable declarations, and oversized blocks > 20 lines). Use when implementing, reviewing, or testing TODO 2 in this project.
---

# Static Code Analysis Rules (Java)

Guidelines and detection criteria for the static analyzer implemented in `src/AnalizadorCalidad.java` (`analizar(String[] lineas)`).

## Rules

### 1. Empty `catch` block
- **What to detect:** Exception handlers with no body or whitespace-only body, e.g. `catch (Exception e) { }` or `catch (IOException ex) {}`.
- **Suggested regex:** `catch\s*\([^)]*\)\s*\{\s*\}`
- **Alert message:** Clear description including the line number (1-indexed), e.g. `Linea X: bloque catch vacio detectado`.
- **Rationale:** Empty catch blocks swallow errors silently and hinder debugging and observability.

### 2. Single-letter variable declaration
- **What to detect:** Local declarations of `int`, `double`, or `String` whose identifier is a single ASCII letter (`a-z`, `A-Z`), e.g. `int x = 5;`, `double s = 0;`, `String n = "a";`.
- **Suggested regex:** `\b(int|double|String)\s+[a-zA-Z]\s*(=|;)`
- **Alert message:** Clear description including the line number, e.g. `Linea X: declaracion de variable de una sola letra`.
- **Rationale:** Non-descriptive single-letter identifiers degrade readability and maintainability in team projects.

### 3. Oversized code block (> 20 lines)
- **What to detect:** Input arrays where `lineas.length > 20`.
- **Condition:** `if (lineas.length > MAX_LINEAS_BLOQUE)` where `MAX_LINEAS_BLOQUE = 20`.
- **Alert message:** Clear description stating the actual line count and limit, e.g. `Bloque extenso: N lineas (maximo permitido: 20)`.
- **Rationale:** Long blocks/methods usually combine multiple responsibilities and should be decomposed into cohesive helpers.

## Implementation Standards
- Keep rule constants named (`private static final int MAX_LINEAS_BLOQUE = 20;`, compiled `Pattern` constants).
- Guard against `null` input (`lineas == null`) and `null` individual lines.
- Preserve the public method signature: `public List<String> analizar(String[] lineas)`.
- Extract each check or helper cleanly if the method grows.

## Verification
Run from the repository root:
```bash
javac -d out src/*.java && java -cp out Main
```
Expected behavior for the sample inputs in `Main.java`:
- `codigoLimpio`: `0` alerts.
- `codigoConAlertas`: `2` alerts (single-letter variable `int x = 5;` and empty `catch (Exception e) { }`).
