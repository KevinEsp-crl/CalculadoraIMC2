# Calculadora IMC

Aplicación web desarrollada en Java para el registro de usuarios, inicio de sesión, cálculo del Índice de Masa Corporal (IMC) y almacenamiento del historial de mediciones.

## Tabla de contenidos

1. [Resumen ejecutivo](#1-resumen-ejecutivo)
2. [Requisitos](#2-requisitos)
3. [Instalación](#3-instalación)
4. [Configuración](#4-configuración)
5. [Uso](#5-uso)
6. [Contribución](#6-contribución)
7. [Roadmap](#7-roadmap)
8. [Producto y demostración](#8-producto-y-demostración)

---

# 1. Resumen ejecutivo

## Descripción

Calculadora IMC es una aplicación web desarrollada con Java que permite a los usuarios registrarse, iniciar sesión, ingresar su peso y consultar su Índice de Masa Corporal (IMC).

La aplicación también permite conservar un historial de las mediciones realizadas por cada usuario.

## Problema identificado

El cálculo del IMC puede realizarse manualmente y llevar un registro de las mediciones puede resultar poco práctico.

La aplicación busca proporcionar una herramienta sencilla para realizar el cálculo y conservar las mediciones de cada usuario.

## Solución propuesta

La solución consiste en una aplicación web que permite:

- Registrar usuarios.
- Iniciar sesión.
- Almacenar información del usuario.
- Registrar peso.
- Calcular el IMC.
- Guardar las mediciones.
- Consultar el historial de mediciones.
- Realizar pruebas unitarias del cálculo del IMC.

## Arquitectura

La aplicación utiliza una arquitectura basada en capas:

- **Presentación:** páginas JSP.
- **Controlador:** Servlets Java.
- **Modelo:** clases Java para representar usuarios y mediciones.
- **DAO:** acceso a la base de datos.
- **Base de datos:** Microsoft SQL Server.
- **Servidor de aplicaciones:** GlassFish.
- **Gestión del proyecto:** Maven.
- **Pruebas:** JUnit.

Flujo general:

```text
Usuario
   ↓
JSP
   ↓
Servlet
   ↓
DAO
   ↓
SQL Server
```

---

# 2. Requisitos

## Software

Para ejecutar y desarrollar el proyecto se requiere:

- Java JDK 8 o superior.
- Apache NetBeans.
- Apache Maven.
- GlassFish Server.
- Microsoft SQL Server.
- SQL Server JDBC Driver.
- Git.

## Dependencias principales

El proyecto utiliza dependencias administradas mediante Maven, entre ellas:

- Java EE Web API.
- Microsoft SQL Server JDBC Driver.
- JUnit Jupiter.
- Maven WAR Plugin.

## Base de datos

Se requiere una instancia de Microsoft SQL Server para almacenar:

- Usuarios.
- Mediciones de IMC.
- Historial de mediciones.

---

# 3. Instalación

## 3.1 Clonar el repositorio

Clonar el repositorio utilizando Git:

```bash
git clone https://github.com/KevinEsp-crl/CalculadoraIMC2.git
```

Entrar al directorio:

```bash
cd CalculadoraIMC2
```

## 3.2 Abrir el proyecto

Abrir el proyecto desde Apache NetBeans.

NetBeans reconocerá el proyecto como un proyecto Maven debido a la presencia del archivo:

```text
pom.xml
```

## 3.3 Descargar dependencias

Ejecutar:

```bash
mvn clean install
```

Maven descargará las dependencias necesarias y realizará la compilación del proyecto.

## 3.4 Ejecutar pruebas manualmente

Para ejecutar las pruebas unitarias:

```bash
mvn test
```

Las pruebas verifican principalmente el cálculo del IMC y el comportamiento ante valores inválidos.

## 3.5 Generar el archivo WAR

Ejecutar:

```bash
mvn package
```

El archivo WAR será generado dentro de:

```text
target/
```

El archivo puede desplegarse posteriormente en un servidor compatible.

## 3.6 Desplegar la aplicación

Configurar GlassFish Server en NetBeans y desplegar el archivo WAR generado.

Una vez iniciado el servidor, acceder a la aplicación mediante la dirección local proporcionada por GlassFish.

---

# 4. Configuración

## 4.1 Configuración de la base de datos

La conexión con SQL Server se encuentra implementada mediante la clase:

```text
Conexion.java
```

Esta clase debe configurarse con los datos correspondientes al servidor de base de datos:

- Servidor.
- Puerto.
- Nombre de la base de datos.
- Usuario.
- Contraseña.

## 4.2 Configuración de Maven

La configuración principal del proyecto se encuentra en:

```text
pom.xml
```

Este archivo contiene:

- Dependencias.
- Versión de Java utilizada para compilación.
- Configuración del empaquetado WAR.
- Configuración de pruebas.
- Configuración del servidor web.

## 4.3 Configuración del servidor

La aplicación se despliega como una aplicación web WAR en GlassFish.

El contexto de la aplicación corresponde a:

```text
/CalculadoraIMC
```

---

# 5. Uso

## 5.1 Registro de usuario

1. Abrir la aplicación.
2. Seleccionar **Registrarse**.
3. Introducir los datos solicitados.
4. Enviar el formulario.
5. El usuario será almacenado en la base de datos.

## 5.2 Inicio de sesión

1. Seleccionar **Iniciar sesión**.
2. Introducir nombre de usuario.
3. Introducir contraseña.
4. Seleccionar **Iniciar sesión**.
5. Si las credenciales son correctas, se accede a la calculadora.

## 5.3 Cálculo del IMC

Después de iniciar sesión:

1. La aplicación muestra la estatura registrada.
2. Introducir el peso en kilogramos.
3. Seleccionar **Calcular IMC**.
4. El sistema calcula el IMC.
5. La medición se guarda en el historial.

La fórmula utilizada es:

```text
IMC = peso / (estatura × estatura)
```

## 5.4 Historial

El usuario puede consultar las mediciones almacenadas.

El historial muestra información como:

- Fecha.
- Peso.
- Estatura.
- IMC.

## 5.5 Referencia administrativa

La versión actual del proyecto no implementa un módulo administrativo independiente. Las funciones disponibles están orientadas al usuario final.

---

# 6. Contribución

Para contribuir al proyecto:

## 6.1 Clonar el repositorio

```bash
git clone https://github.com/KevinEsp-crl/CalculadoraIMC2.git
```

## 6.2 Crear una rama

Crear una rama para la nueva funcionalidad:

```bash
git checkout -b nueva-funcionalidad
```

## 6.3 Realizar los cambios

Modificar el código necesario y verificar que la aplicación continúe funcionando.

## 6.4 Ejecutar las pruebas

```bash
mvn test
```

## 6.5 Guardar los cambios

```bash
git add .
git commit -m "Descripción de los cambios"
```

## 6.6 Subir la rama

```bash
git push origin nueva-funcionalidad
```

## 6.7 Pull Request

Crear un Pull Request en GitHub para solicitar la revisión e integración de los cambios.

Los cambios deberán ser revisados antes de incorporarse a la rama principal del proyecto.

---

# 7. Roadmap

Las futuras mejoras consideradas para el proyecto son:

- Mejorar el diseño visual de la interfaz.
- Agregar validaciones adicionales en los formularios.
- Implementar diferentes categorías de IMC.
- Mejorar la consulta del historial.
- Agregar gráficos de evolución del peso y del IMC.
- Mejorar la seguridad de las credenciales.
- Implementar configuración externa para la conexión a la base de datos.
- Agregar pruebas unitarias adicionales.
- Mejorar el despliegue de la aplicación.
- Implementar un módulo administrativo.

---

# 8. Producto y demostración

## Funcionalidades demostradas

La aplicación permite demostrar las siguientes funcionalidades:

- Registro de usuarios.
- Almacenamiento de usuarios en SQL Server.
- Inicio de sesión.
- Consulta de la estatura registrada.
- Registro del peso.
- Cálculo del IMC.
- Almacenamiento de mediciones.
- Consulta del historial.
- Pruebas unitarias del cálculo del IMC.

## Video de demostración

El video de demostración muestra el funcionamiento de la aplicación y sus principales funcionalidades.

**Video:** Evidencia final de Java.

## Archivo de producto

La aplicación se puede generar como un archivo WAR mediante:

```bash
mvn package
```

El archivo generado se encuentra en:

```text
target/
```

Este archivo WAR puede utilizarse para desplegar la aplicación en un servidor de aplicaciones compatible.

---

## Autor

**Kevin**

Proyecto académico desarrollado para Tecmilenio.

**Tecnologías principales:** Java, JSP, Servlets, Maven, SQL Server, GlassFish y JUnit.


## Inicio de sesión

La aplicación permite a los usuarios iniciar sesión mediante su usuario y contraseña. Las credenciales son verificadas mediante la base de datos y, si son correctas, el usuario puede acceder a la calculadora de IMC.
