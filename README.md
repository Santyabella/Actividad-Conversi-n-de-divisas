# 💱 Sistema Conversor de Divisas

Aplicación web desarrollada como proyecto académico para la asignatura **Sistematización de Datos**, implementada bajo arquitectura **MVC** utilizando **Jakarta Faces (JSF)**, **PrimeFaces**, **CDI** y **Apache Tomcat**.

El sistema permite realizar conversiones de divisas entre **COP ↔ USD**, mostrando el historial de las últimas conversiones realizadas durante la sesión activa.

---

## 📌 Características

✔ Conversión de monedas:

- COP → USD
- USD → COP

✔ Historial de las últimas 5 conversiones realizadas.

✔ Actualización dinámica mediante AJAX.

✔ Interfaz moderna implementada con PrimeFaces.

✔ Configuración externa de tasas mediante archivo `.properties`.

✔ Arquitectura MVC.

✔ Uso de Inyección de Dependencias (CDI).

✔ Persistencia temporal del historial en sesión.

---

## 🛠 Tecnologías utilizadas

| Tecnología | Versión |
|------------|---------|
| Java | JDK 21 |
| Eclipse IDE Enterprise | 2025 |
| Apache Maven | 3.x |
| Apache Tomcat | 10.x |
| Jakarta EE | 10 |
| Jakarta Faces (JSF) | 4.0 |
| PrimeFaces | 14+ |
| CDI (Weld) | 4 |
| HTML5 / CSS3 | - |

---

## 📂 Estructura del proyecto

```bash
ConversionDivisaMaven/

│── src/main/java/

│   ├── controlador/
│   │     └── ConversionBean.java
│   │
│   ├── modelo/
│   │     └── Conversion.java
│   │
│   ├── servicio/
│   │     └── ConversionServicio.java
│   │
│   └── utilidades/
│         └── ConfigManager.java

│── src/main/resources/
│     └── tasas.properties

│── src/main/webapp/
│     │
│     ├── resources/css/
│     │     └── style.css
│     │
│     ├── WEB-INF/
│     │     ├── beans.xml
│     │     └── web.xml
│     │
│     └── index.xhtml

└── pom.xml
```

---

## 🧩 Arquitectura MVC implementada

### Modelo (Model)

Responsable del almacenamiento y representación de datos.

Clase:

```java
Conversion.java
```

Atributos principales:

- monto
- monedaOrigen
- monedaDestino
- resultado

---

### Vista (View)

Interfaz gráfica desarrollada con:

- JSF
- XHTML
- PrimeFaces

Archivo principal:

```bash
index.xhtml
```

Incluye:

- Formulario de conversión
- Resultado dinámico
- Historial
- Componentes AJAX

---

### Controlador (Controller)

Gestiona la interacción entre vista y lógica.

Clase:

```java
ConversionBean.java
```

Implementado mediante:

```java
@Named("dto")
@SessionScoped
```

---

### Servicio (Business Layer)

Responsable de la lógica de conversión.

Clase:

```java
ConversionServicio.java
```

---

## ⚙ Configuración de tasa de cambio

Archivo:

```bash
src/main/resources/tasas.properties
```

Ejemplo:

```properties
USD_TO_COP=3600
```

El valor puede modificarse sin alterar el código fuente.

---

## ▶ Ejecución del proyecto

### 1. Clonar repositorio

```bash
git clone URL_DEL_REPOSITORIO
```

---

### 2. Importar proyecto Maven

Eclipse:

```text
File → Import → Existing Maven Project
```

---

### 3. Actualizar dependencias

```bash
mvn clean install
```

---

### 4. Configurar Tomcat 10

Agregar servidor:

```text
Apache Tomcat v10.x
```

---

### 5. Ejecutar aplicación

Abrir:

```text
http://localhost:8080/ConversionDivisaMaven/
```

---

## 👨‍🎓 Autor

**Santiago Abella Bello**

📧 sabellab@distrital.edu.co

📅 2026

🏫 Universidad Distrital Francisco José de Caldas

Asignatura: **Sistematización de Datos**

---