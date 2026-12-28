# Guia de Trabajo Autonomo (TA — 1.0h) — Clean Code y Analisis Estatico (POO Sesion 23)

**Asignatura:** Programacion Orientada a Objetos (`CDS-0201`) — Unidad 3, Semana 12  
**Fecha:** Lunes 28 de diciembre de 2026 (`17:00 – 19:00` • 2 horas)  
**Docente:** Ing. Luiggi Alexander Jalca Saltos

---

## Parte 1 — Guia Visual y 2 Ejercicios de Preguntas (Responder en el informe)

### Tabla guia resuelta — Checklist corto de Clean Code (solo referencia)
Esta tabla **ya esta resuelta como guia visual** (no es necesario llenarla ni copiarla):

| Criterio de revision | Ejemplo deficiente | Ejemplo limpio |
| :--- | :--- | :--- |
| Nombres significativos | `int d;`, `double calc()` | `int diasVencidos;`, `double calcularSubtotal()` |
| Constantes con nombre | `r * 0.15` (numero magico) | `subtotal * TASA_DESCUENTO_VIP` |
| Metodos cortos y cohesivos | Un metodo de 50 lineas que calcula, valida e imprime | Metodos breves con una unica responsabilidad |
| Manejo limpio de errores | `catch (Exception e) { }` | Excepcion de dominio con mensaje y codigo claro |

### Ejercicio 1 — Refactorizacion y Checklist de Codigo Limpio (3 preguntas)
Observando la tabla guia anterior, responde de forma breve en la **Seccion 2** de tu informe:
1. ¿Por que reemplazar numeros magicos (como `0.15`) por constantes con nombre facilita el mantenimiento?
2. ¿Que beneficio practico se obtiene al dividir un metodo extenso en metodos auxiliares cortos?
3. ¿Que criterio del checklist consideras mas util antes de entregar una practica y por que?

### Ejercicio 2 — Analisis Estatico e Integracion de la Unidad 3 (4 preguntas)
Responde de forma breve y clara en la **Seccion 2** de tu informe:
1. ¿Que ventaja aporta el analisis estatico automatico frente a revisar el codigo unicamente a simple vista?
2. ¿Por que las variables de una sola letra (`x`, `s`, `n`) suelen perjudicar la legibilidad de un proyecto en equipo?
3. ¿Como se complementan los principios SOLID, las excepciones personalizadas y Clean Code al integrar un modulo?
4. ¿Que riesgo implica desactivar o ignorar las advertencias de calidad antes de cerrar una version?

---

## Parte 2 — Practica en Java (`2 TODO`)

Completa los **2 bloques `TODO`** en `src/`:
1. **`TODO 1` (`src/ProcesadorPedidos.java`):** refactorizar nombres confusos y dividir `procesar(...)` en `calcularSubtotal`, `calcularDescuento` y `formatearResumen`, usando constantes con nombre y manteniendo la firma publica.
2. **`TODO 2` (`src/AnalizadorCalidad.java`):** implementar las 3 reglas estaticas basicas (`catch` vacio, variable de una sola letra y bloque mayor a 20 lineas).

Compila y ejecuta despues de cada `TODO`:
```bash
javac -d out src/*.java
java -cp out Main
```

---

## Parte 3 — Informe PDF y Entrega Directa en GitHub Publico (2 horas)

Descarga **`Plantilla_Informe_Practica_Con_IA_ESPAM.docx`** (adjunta en Moodle), completala y exportala a **PDF** (`Apellido_Nombre_Taller_S23_POO.pdf`) respetando sus 5 secciones:
- **Seccion 1:** Objetivo de la practica.
- **Seccion 2:** Respuestas a los **2 ejercicios de preguntas** (Parte 1).
- **Seccion 3:** Capturas de pantalla de compilacion y ejecucion en consola de Java.
- **Seccion 4 (`4.1`–`4.6`):** Declaracion etica y uso de IA (ESPAM MFL).
- **Seccion 5 (`5.1`–`5.3`):** Conclusiones, recomendaciones y enlace a tu **repositorio publico de GitHub** (sesion de 2 horas: subida directa de tus archivos Java).

**Plazo de entrega en Moodle:** `Domingo 03/01/2027 — 23:59`.
