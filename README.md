![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 Actividad Sumativa – Desarrollo Orientado a Objetos I (Semana 8)

## 👤 Autor del proyecto
- **Nombre completo:** Roxana Villarroel Liberona  
- **Sección:** 002A  
- **Carrera:** Analista Programador Computacional  
- **Sede:** Online  

---

## 📘 Descripción general del sistema
Este proyecto corresponde a la Actividad Sumativa de la **Semana 8** de la asignatura Desarrollo Orientado a Objetos I.  
El sistema, desarrollado en Java, modela entidades de una empresa salmonera (unidades operativas, empleados y proveedores) utilizando herencia, polimorfismo, la interfaz `Registrable` y una colección polimórfica combinada con el operador `instanceof`. Además, incluye una interfaz gráfica básica con `JOptionPane` para registrar entidades y visualizar un resumen general de los datos.

---

## 🧱 Estructura del Proyecto

```plaintext
EmpresaSalmontt/
 ├── pom.xml
 ├── README.md
 └── src/
     ├── main/
     │   ├── java/
     │   │   └── com/duoc/empresasalmontt/
     │   │       ├── model/
     │   │       │   ├── Registrable.java
     │   │       │   ├── UnidadOperativa.java
     │   │       │   ├── CentroCultivo.java
     │   │       │   ├── PlantaProceso.java
     │   │       │   ├── Persona.java
     │   │       │   ├── Empleado.java
     │   │       │   └── Proveedor.java
     │   │       ├── data/
     │   │       │   └── GestorEntidades.java
     │   │       └── ui/
     │   │           └── Main.java
     │   └── resources/
     └── test/
         
