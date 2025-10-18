<div align="center">
  <h1 align="center">🛍️ TIENDA ONLINE 🛍️</h1>
  <p align="center">
    Un proyecto de tienda online robusto y escalable construido con Spring Boot y Maven.
  </p>
</div>

---

## 📝 Descripción

Este proyecto es una implementación de una tienda online desarrollada con el framework **Spring Boot**. La aplicación utiliza una base de datos en memoria **H2** para agilizar el desarrollo y las pruebas, permitiendo una configuración rápida y sencilla sin necesidad de un gestor de base de datos externo.

El objetivo principal es proporcionar una base sólida para una aplicación de comercio electrónico, incluyendo funcionalidades como la gestión de productos, usuarios y pedidos.

---

## 👨‍💻 Autor

- **Sergio Andrés Castro Velásquez**

---

## 🚀 Cómo ejecutar el proyecto

Sigue estos sencillos pasos para tener el proyecto funcionando en tu máquina local.

1.  **Clona el repositorio:**
    ```bash
    git clone https://github.com/SERGIO-ANDRES-CASTRO-VELASQUEZ/Tienda-Online.git
    ```

2.  **Navega al directorio del proyecto:**
    ```bash
    cd TIENDAONLINE
    ```

3.  **Ejecuta el proyecto utilizando el wrapper de Maven:**
    > 💡 Este comando compilará el proyecto y lo iniciará.

    ```bash
    ./mvnw spring-boot:run
    ```

4.  **¡Listo!** La aplicación se iniciará y estará disponible en `http://localhost:8080`.

---

## 🗄️ Acceso a la consola de H2

La base de datos H2 en memoria viene con una consola web muy útil para visualizar y manipular los datos en tiempo real.

1.  Abre tu navegador web y ve a la siguiente URL:
    [**http://localhost:8080/h2-console**](http://localhost:8080/h2-console)

2.  Asegúrate de que los detalles de conexión sean los siguientes:
    -   **Driver Class:** `org.h2.Driver`
    -   **JDBC URL:** `jdbc:h2:mem:testdb`
    -   **User Name:** `sa`
    -   **Password:** (dejar en blanco)

3.  Haz clic en `Connect` para acceder a la base de datos.

---

## 📸 CAPTURAS CONSOLE LOG DE H2

Aquí puedes añadir capturas de pantalla de la consola de H2 para documentar el estado de la base de datos en diferentes puntos de la ejecución.

**Captura 1:**
*<p align="center"><img width="1365" height="367" alt="image" src="https://github.com/user-attachments/assets/bde5c88d-bf9a-4439-84c6-f37d916a85b2" /></p>*

---

**Captura 2:**
*<p align="center"><img width="1365" height="351" alt="image" src="https://github.com/user-attachments/assets/313d0555-239a-4366-9762-ea579368140f" /></p>*

---

**Captura 3:**
*<p align="center"><img width="1365" height="370" alt="image" src="https://github.com/user-attachments/assets/e297ab5b-11de-4fb8-84ec-8e31861f45d9" /></p>*

---

**Captura 4:**
*<p align="center"><img width="1365" height="353" alt="image" src="https://github.com/user-attachments/assets/4406d5fe-3c2a-46e6-813a-4fcede228ba3" /></p>*

---

**Captura 5:**
*<p align="center"><img width="1365" height="395" alt="image" src="https://github.com/user-attachments/assets/3a31074c-3666-44bd-bb4f-50fe14c16291" /></p>*

---

**Captura 6:**
*<p align="center"><img width="1365" height="322" alt="image" src="https://github.com/user-attachments/assets/e49542f9-edf3-4ead-a1b3-9f7db0617f6b" /></p>*

---
