# TODO - Proyecto Backend Uniremington 2026

## Objetivo
Asegurar comunicación correcta entre **Backend + Front + Base de Datos** y que los **botones funcionen sin errores**.

## Paso 1: Estabilizar CORS (100% compatibilidad con Angular)
- [ ] Elegir una sola estrategia global (recomendada: `CorsFilterConfig`).
- [ ] Ajustar credenciales a `false` (front: no usa cookies).
- [ ] Eliminar/neutralizar configuraciones CORS duplicadas para evitar conflictos.
- [ ] Eliminar redundancias `@CrossOrigin` si entran en conflicto.

## Paso 2: Validar contratos de endpoints (paths + payloads)
- [ ] Revisar todos los controllers `@RequestMapping("/api/...")`.
- [ ] Validar que los nombres de campos del body coincidan con el front.
- [ ] Asegurar respuestas de error consistentes.

## Paso 3: Validar JPA/BD
- [ ] Revisar entidades para `@Entity/@Id` correctos.
- [ ] Corregir naming de repositorios (ej: `indicadorRepository` vs `IndicadorRepository`).

## Paso 4: Compilar y ejecutar pruebas
- [ ] Ejecutar `mvn test` o al menos `mvn -q -DskipTests=false test`.
- [ ] Levantar backend y hacer llamadas manuales a endpoints críticos.

