# 💻 Bootcamp Backend Java - ATL Academy

Este README documenta en **detalle exhaustivo** mi experiencia en el **Bootcamp Intensivo de Desarrollo Backend con Java** de ATL Academy. Aunque ya contaba con experiencia en programación y proyectos reales en frontend/backend, este programa fue clave para profesionalizar mi stack Java, dominar Spring Boot, implementar testing serio con TDD/BDD, y profundizar en buenas prácticas de arquitectura moderna.

---

## 🧭 Estructura General del Bootcamp

+100 horas de contenido intensivo dividido en 10 módulos con prácticas reales:

1. Computación Básica
2. Análisis de Sistemas & Metodologías Ágiles (SCRUM)
3. Bases de Datos Relacionales
4. GIT y GitHub para trabajo colaborativo
5. Java desde cero hasta avanzado
6. Spring Boot y Desarrollo Web REST
7. Testing profesional con Java
8. Microservicios y Arquitectura Hexagonal (contenido extra)
9. Preparación laboral y entrevista técnica
10. Simulación de Entrevista Técnica Final (Proyecto Rover)

---

## 🔧 Módulo 1: Computación Básica

Aunque ya tenía experiencia técnica, este módulo sirvió para repasar fundamentos clave:

* Partes de una PC: RAM, CPU, placas madre, almacenamiento
* Windows y automatización: scripts batch, encriptado, backup, recuperación de archivos
* Uso de herramientas de ofimática (Word, Excel, PowerPoint) + formularios de Google
* Virtualización con VirtualBox, acceso remoto con TeamViewer / AnyDesk / VNC
* Seguridad digital: protección de datos personales, uso seguro de la nube

> ⚙️ Prácticas: Encriptado de disco, backup, automatización en Windows

---

## 📊 Módulo 2: Análisis de Sistemas & SCRUM

* Modelado de sistemas: UML, casos de uso, Modelo V, organigramas
* Requerimientos funcionales, entrevistas a usuarios
* Roles de Scrum: PO, SM, Dev Team
* Ceremonias (daily, sprint review, retrospective)
* Jira, Trello, Scrum Poker, Issues en GitHub

> 📝 Proyecto práctico: planificación de backlog real + prototipo funcional

---

## 🗃️ Módulo 3: Bases de Datos

* Modelado entidad-relación, relaciones y normalización hasta 3FN
* MySQL, H2: `SELECT`, `JOIN`, `GROUP BY`, `HAVING`, subconsultas, índices
* Exportación/importación CSV, backups, seguridad y concurrencia
* Looker Studio

> 🧪 Proyectos: base de datos de blog, ecommerce, análisis multimedia

---

## 🛠️ Módulo 4: GIT & GitHub

* `git init`, `add`, `commit`, `push`, `pull`, `merge`, `branch`, `rebase`, `stash`
* Resolución de conflictos y flujos colaborativos reales
* Markdown para documentación técnica
* Uso de GitHub Projects + Pull Requests + Code Reviews

---

## ☕ Módulo 5 y 6: Programación en Java

### Fundamentos:

* Sintaxis, tipos primitivos, operadores, condicionales, bucles
* Arreglos, listas, modularización del código
* Entrada/Salida, Scanner, System.out

### POO (Programación Orientada a Objetos):

* Clases, objetos, constructores, métodos
* Herencia, encapsulamiento, polimorfismo
* Sobrecarga de métodos, `this`, `super`
* `toString`, `equals`, `hashCode`

### Java Avanzado:

* Generics, Optional, Enum
* Lambdas & Streams: `map`, `filter`, `reduce`, `sorted`
* Colecciones: `List`, `Map`, `Set`, `HashMap`, `TreeMap`
* Manejo de errores (checked/unchecked), excepciones personalizadas
* Patrón Singleton, principios SOLID

### Mini Apps desarrolladas:

* Generador de contraseñas
* Lista de tareas en consola
* Juego Piedra-Papel-Tijera
* Encriptador de texto
* IMC y gestor de clientes con Swing
* Laberinto, BubbleSort, Contratos, Recetas, CurrencyConverter

---

## 🚀 Módulo 7: Spring Boot & Desarrollo Web

### Fundamentos Spring:

* `@SpringBootApplication`, `@Component`, `@Service`, `@Repository`, `@Controller`
* Ciclo de vida de Beans y DI con `@Autowired`

### APIs REST:

* `@RestController`, `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping`
* DTOs, validaciones con `@Valid`, `@NotNull`, `@Size`
* Spring Data JPA + Hibernate + relaciones entre entidades
* Bases de datos en memoria (H2) y externas (MySQL)

### Seguridad:

* JWT para autenticación y autorización
* `BCryptPasswordEncoder`, verificación de usuarios y roles
* Protección de endpoints con filtros

### Proyecto WebScrapper:

* Indexador y crawler con Spring
* Frontend integrado estilo Google
* API + consumo JS con HTML y DOM

### Proyectos:

* `CalculadoraTDD` (TDD aplicado desde cero)
* `ConcesionariaTDD` y `super-mercadoTDD` (CRUDs completos)
* `FixJsonFormatter`, `GoogleWebScrapper`, `CustomersJavaBootstrap`
* `Rover`: examen técnico final que simuló una entrevista técnica real. En dicha simulación, defendí en inglés la arquitectura del proyecto, su estructura, y los patrones aplicados: `Singleton` (para asegurar una única instancia global) y `Flyweight` (usado en la implementación de un mazo de cartas eficiente para el manejo de memoria).

> 📂 Estructura del proyecto `Rover` incluye controllers, DTOs, modelos, servicios, repositorios, recursos estáticos (imágenes y sonidos), pruebas automatizadas y paquetes bien modularizados (`singleton`, `repository`, `dto`, etc.).

---

## 🧪 Módulo 8: Testing con Java

### JUnit 5:

* Ciclo de vida de tests: `@BeforeEach`, `@AfterEach`, `@Test`
* Asserts comunes: `assertEquals`, `assertThrows`, `assertTrue`, etc.

### Mockito:

* `@Mock`, `@InjectMocks`, `when().thenReturn()`, `verify()`
* Mocks de servicios y repositorios

### TDD:

* Desarrollo guiado por tests
* Refactor seguro basado en pruebas

### BDD con Cucumber:

* Gherkin: `Given`, `When`, `Then`
* Integración con REST APIs + Wiremock
* Feature files + step definitions con Java

---

## 🏗️ Módulo 9: Arquitectura y Microservicios

### Arquitectura por capas:

* Controller → Service → Repository
* Separación de responsabilidades + uso de DTOs

### Arquitectura Hexagonal:

* Ports & Adapters
* Desacoplamiento de lógica del framework
* Inversión de dependencias

### Microservicios:

* Introducción a comunicación entre servicios
* Ventajas, desafíos, escalabilidad, resiliencia

---

## 📁 Estructura de Proyectos Locales

```bash
ATLAcademy/
├── Java/
│   ├── EjerciciosSimples/            # Condicionales, funciones, arrays
│   ├── StreamsLambda/               # Java funcional
│   ├── ClasesGenericas/             # Generics + POO
│   ├── Singleton/, Optional/, Enums # Patrones y estructuras comunes
│   ├── RecetasCocina/, IMC/, etc.   # Mini apps funcionales
├── Spring/
│   ├── CalculadoraTDD/
│   ├── ConcesionariaTDD/
│   ├── Rover/                        # Proyecto de evaluación final
│   ├── GoogleWebScrapper/
│   ├── super-mercadoTDD/
```

---

## 🛠️ Herramientas y Tecnologías

* **Lenguajes:** Java, SQL, JavaScript (frontend básico), PHP (Laravel)
* **Frameworks:** Spring Boot, JPA, Hibernate, JUnit, Mockito, Cucumber
* **Bases de Datos:** MySQL, H2 (in-memory)
* **Herramientas:** Git, GitHub, IntelliJ IDEA, Postman, Trello, Jira, Looker Studio
* **Principios y Prácticas:** SOLID, TDD, BDD, Clean Code, Hexagonal Architecture, Singleton, Flyweight

---

# 🧠 Defensa Final del Proyecto Rover

El cierre del bootcamp consistió en una simulación de entrevista técnica **real**, completamente en inglés, donde defendí el proyecto **Rover** desde una perspectiva funcional y arquitectónica.

## 🌟 Objetivo del Proyecto

El proyecto simula el control de un **vehículo explorador (rover)** en una cuadrícula, permitiendo:

* Recibir comandos (`F`, `B`, `L`, `R`) para moverse o rotar.
* Detectar y evitar obstáculos en tiempo real.
* Persistir el estado del rover y los obstáculos en base de datos.
* Exponer un API REST funcional para consumir desde frontend.

---

## 🧱 Diseño, Arquitectura y Patrones Aplicados

### 🔹 Arquitectura por Capas + Modularización

El código sigue una estructura clara y mantenible:

```
Controller → Service → Repository → Model
```

Cada capa tiene una única responsabilidad, favoreciendo el principio de separación de preocupaciones y facilitando el testing y mantenimiento del sistema. Los paquetes están bien separados (`controllers`, `services`, `dto`, `models`, `repository`, `singleton`), lo que permite escalar fácilmente la app y aplicar testing de manera efectiva.

### 🔹 Principios SOLID

Se aplicaron varios principios de diseño, destacando:

* **S (Single Responsibility):** cada clase tiene una única razón para cambiar. Por ejemplo, `RoverService` se encarga exclusivamente de la lógica de movimiento.
* **D (Dependency Inversion):** la lógica está desacoplada mediante interfaces (`IRoverService`, `IObstacleService`), facilitando pruebas unitarias y permitiendo futuras implementaciones alternativas.

---

## 🗂️ Estructura del Proyecto

```bash
src/main/java/atl/academy/rover/
├── controllers/
├── dto/
├── models/
│   ├── Direction.java
│   ├── Rover.java
│   ├── Obstacle.java
├── services/
├── repository/
├── singleton/          # (reservado para utilidades o gestión compartida)
```

También incluye recursos estáticos (sonidos/imágenes), templates, pruebas automatizadas y estructura lista para deploy.

---

## 🔒 Persistencia y Validaciones

* `Rover` y `Obstacle` están modelados como entidades JPA y persistidos en MySQL.
* El endpoint `POST /api/rover/command/` permite enviar comandos en lote.
* La función `canMoveToThisPosition()` valida la presencia de obstáculos antes de modificar la posición del rover, asegurando que la lógica de negocio se respete.

---

## 🎤 Defensa Técnica (Preguntas en Inglés)

Además de presentar el proyecto `Rover`, la simulación incluyó una sección de **preguntas técnicas en inglés**, donde tuve que demostrar dominio de conceptos clave. Algunas de las preguntas abordadas fueron:

* Explicación y justificación de los principios **SOLID**, con ejemplos aplicados al código del proyecto.
* Análisis de la arquitectura por capas y responsabilidades de cada paquete.
* Buenas prácticas de testing, enfoque **TDD**, y uso de **mocks** para servicios y repositorios.

Se me pidió también nombrar y defender dos **patrones de diseño** en inglés:

* **Singleton:** Justifiqué su aplicación como forma de garantizar una única instancia activa del `Rover` accedida mediante el método `getRover()`. Aunque no se usó el patrón explícitamente, el enfoque simula este comportamiento utilizando la persistencia como control de unicidad.

* **Flyweight:** Defendido usando el ejemplo de una **baraja de cartas**, donde múltiples objetos comparten datos comunes para ahorrar memoria. En el proyecto, esta idea se traslada a la gestión de obstáculos: en vez de crear nuevas instancias cada vez, se reutilizan las existentes desde la base de datos, optimizando la eficiencia.

Estas respuestas formaron parte clave de la evaluación, demostrando tanto **capacidad técnica** como **comunicación efectiva en inglés** en contexto de entrevista profesional.

---

## 💬 Resultado de la Defensa

Durante la presentación técnica:

* Expliqué el diseño modular del sistema y su ciclo de vida.
* Respondí preguntas en inglés sobre patrones y estructura del código.
* Justifiqué el uso de SOLID, DTOs, y separación de capas.
* Planteé cómo escalar la arquitectura con múltiples rovers, mapas dinámicos, y eventualmente refactorizar hacia una **Arquitectura Hexagonal**, con Ports & Adapters bien definidos.

---

> 🧭 *"El rover no solo esquiva obstáculos... también demuestra que con buena arquitectura, hasta el código explora con confianza."*


## 🎯 Resultado Final

✅ Bootcamp completado con todos los módulos

🧪 Testing y buenas prácticas aplicadas desde el inicio

🏗️ Dominio de APIs REST con Spring Boot + Seguridad JWT

🧠 Fundamentos sólidos de arquitectura limpia y escalable

📈 Capacidad para trabajar en entornos reales con herramientas modernas

---

## 📬 Contacto

* Linkedin: [@Jose Hernandez](https://www.linkedin.com/in/jose-gabriel-hernandez-512899251/)

---

> *“Primero entendé los fundamentos, después escribí buen código, y eventualmente vas a liderar proyectos. Pero no te saltees ningún paso.”*


![alt text](image.png)