# Sistema de gestión de citas odontológicas

Integrantes:
- Edgar David Acosta Bernal
- Cristian Felipe Ortiz Cucucuba

Universidad de Cundinamarca — Ingeniería de Sistemas y Computación

## Descripción de la Solución
Este sistema modela la gestión de citas de una clínica odontológica que cuenta con 6 consultorios fijos. Fue desarrollado en Java, aplicando los principios de la Programación Orientada a Objetos (POO).

## ¿Que hace?
El sistema realiza

1. Registro de pacientes, odontólogos y asistentes mediante la consola.
2. Asignación de consultorios según la fecha y el horario elegido para evitar desorden.
3. En la creación de citas hay 2 maneras:
   - Si la crea el paciente, esta es automática.
   - Si la crea el odontólogo o el asistente, esta se realiza manualmente.
4. Cancelación de citas.
5. Consulta del historial clínico de los pacientes.

## Diagrama UML
![DIAGRAMA UML Sistema de gestión de citas odontológicas2](https://github.com/user-attachments/assets/bd5ffb74-e2b1-47cc-b0b9-d95c4df580d0)

## Relaciones entre clases
- Herencia: Se utiliza desde la clase PERSONAL (clase padre) hacia ASISTENTES y ODONTÓLOGOS (clases hijas)
Esto se hace con el fin de evitar la repetición de código, ya que ambos representan empleados y comparten información en común

- Agregación: La clase CALENDARIO organiza las citas, ya que reúne toda la información necesaria. Por esta razón, se relaciona con ASISTENTES, PACIENTES, ODONTÓLOGOS y CONSULTORIOS.
En pocas palabras, CALENDARIO depende de estos elementos para poder gestionar las citas

- Asociación: Los ASISTENTES y ODONTÓLOGOS se relacionan con los CONSULTORIOS, ya que cada uno tiene asignado un espacio donde realiza su trabajo.
Esta relación es importante porque permite identificar en qué lugar atiende cada empleado

## Guía de Instalación

### Requisitos
- Tener instalado Java JDK 11 o superior
- Contar con todos los archivos .java del proyecto en la misma carpeta

### Archivos necesarios
- ASISTENTES.java
- CALENDARIOjava
- CONSULTORIOS.java
- Main.java
- ODONTOLOGOS.java
- PACIENTES.java
- PERSONAL.java

### Ejecución por consola (CMD)
1. Descargar el proyecto desde GitHub
2. Descomprimir el archivo ZIP en una carpeta
3. Abrir la carpeta donde están los archivos del proyecto
4. En la barra superior del explorador de archivos, escribir cmd y presionar Enter
<img width="1470" height="569" alt="image" src="https://github.com/user-attachments/assets/f1edf7ae-b361-493d-a9d7-78871e023a43" />
6. Se abrirá una terminal ubicada directamente en esa carpeta (lista para ejecutar Java)
  
7. Compilar el programa con el comando: javac Main.java
   
8. Ejecutar el programa con el comando: java Main

<img width="1919" height="1033" alt="image" src="https://github.com/user-attachments/assets/8b9faad3-473c-4db9-812c-91870d06451c" />

### Ejecución en Visual Studio Code
1. Tener visual studio code
2. Instalar la extensión Java Extension Pack
3. Abrir la carpeta del proyecto en visual studio code
4. Verificar que todos los archivos .java estén en la misma ubicación
5. Abrir el archivo Main.java
6. Ejecutar el programa con el botón Run

<img width="1919" height="1033" alt="image" src="https://github.com/user-attachments/assets/5a8f94ee-d1ac-4c59-ba6b-790add317f4c" />

## Evidencias
1. Menu principal
<img width="834" height="584" alt="image" src="https://github.com/user-attachments/assets/5ecb757d-718f-4bf5-8c64-082317b7db34" />

2. Registro de pacientes, odontologos y asistentes / Cita creada por paciente / Citas no disponibles (por causa de que estan ocupados)
<img width="1919" height="1079" alt="image" src="https://github.com/user-attachments/assets/c2c2224f-de9a-47a4-924b-75720ab1ed14" />

3. Cita creada por asistente o odontologo
<img width="1447" height="1079" alt="image" src="https://github.com/user-attachments/assets/434fba09-38b5-461f-9771-fa7b6e6f91a2" />

4. Todas las citas registradas
<img width="1291" height="87" alt="image" src="https://github.com/user-attachments/assets/343cca78-2bf3-465a-bd14-0ec399269fb0" />

5. Historial clinico
<img width="1138" height="80" alt="image" src="https://github.com/user-attachments/assets/b194c37a-081c-4edd-878b-c67a4694a503" />

## Descripción de Clases
- PERSONAL: Es la base de todos los empleados, aquí se guardan datos como nombre, documento y teléfono, y de esta clase nacen los odontólogos y asistentes
- ODONTOLOGOS: Son quienes atienden a los pacientes y realizan los procedimientos, además tienen un consultorio asignado donde trabajan
- ASISTENTES: Apoyan al odontólogo durante la atención y también cuentan con un consultorio asignado
- PACIENTES: Son las personas que reciben el tratamiento, el sistema guarda sus datos personales y su historial clínico
- CONSULTORIOS: Son los espacios donde se realizan las citas, el sistema ya incluye 6 consultorios creados automáticamente
- CALENDARIO: Es donde se organizan las citas, aquí se conecta toda la información como paciente, odontólogo, asistente, consultorio, fecha y hora

## Repositorio del compañero
- Cristian Felipe Ortiz Cucunuba: https://github.com/cristianortizcucunuba-creator/SISTEMA-ODONTOLOGIA2.git
