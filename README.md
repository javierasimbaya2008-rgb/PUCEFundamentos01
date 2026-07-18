 Sistema de Matrícula - PUCE TEC (README.md)

## Descripción del proyecto

Este proyecto consiste en una aplicación desarrollada en Java que simula una parte del proceso de matrícula de la carrera de Desarrollo de Software de la PUCE TEC. El programa se ejecuta por consola y permite comprobar si un estudiante puede matricularse en la materia *Estructuras de Datos*, verificando previamente si cumple con el prerrequisito establecido.

La idea principal de este proyecto es representar de una manera sencilla cómo funcionan las validaciones que realizan los sistemas académicos antes de permitir que un estudiante se inscriba en una asignatura.

---

# Problema que resuelve la aplicación

En muchas universidades no es posible matricularse en una materia sin haber aprobado otra que sirve como base. A este requisito se le conoce como *prerrequisito*.

Por ejemplo, un estudiante no debería poder cursar *Estructuras de Datos* si todavía no ha aprobado *Fundamentos de Programación*, ya que los conocimientos de esa materia son necesarios para comprender la siguiente.

Este programa automatiza esa verificación. En lugar de revisar el historial académico de forma manual, el sistema analiza la información ingresada por el usuario y determina si cumple o no con el requisito.

De esta forma se evita que un estudiante se matricule en una asignatura para la cual aún no está preparado.

---

# Funcionamiento de la aplicación

Cuando el programa inicia, primero muestra un pequeño encabezado con el nombre de la institución y la carrera.

Después solicita al usuario la siguiente información:

- Nombre del estudiante.
- Si el estudiante es de reingreso o de arrastre.
- En caso de ser de reingreso, solicita la nota obtenida en la materia *Fundamentos de Programación*.

Una vez registrada esta información, el sistema presenta la materia *Estructuras de Datos* como la asignatura que el estudiante desea cursar.

Finalmente, el programa analiza los datos ingresados y muestra un mensaje indicando si la matrícula fue aprobada o rechazada.

---

# Flujo de datos

El funcionamiento del programa sigue el siguiente proceso:

### 1. Registro del estudiante

El sistema solicita el nombre del estudiante y pregunta si pertenece a un estudiante nuevo o a uno de reingreso.

↓

### 2. Registro del historial académico

- Si el estudiante es de reingreso, el sistema registra la materia *Fundamentos de Programación* y solicita la nota obtenida.
- Si es un estudiante nuevo, se considera que todavía no posee historial académico.

↓

### 3. Solicitud de matrícula

El estudiante indica si desea solicitar un cupo para la materia *Estructuras de Datos*.

↓

### 4. Validación del prerrequisito

El programa revisa si el estudiante tiene registrada la materia *Fundamentos de Programación* en su historial.

Si la encuentra, también verifica que la nota obtenida sea igual o superior a *7.0*.

↓

### 5. Resultado

Dependiendo de la información ingresada, el sistema muestra uno de los siguientes mensajes:

- Matrícula aprobada porque cumple con el prerrequisito.
- Matrícula rechazada porque la nota fue menor a 7.0.
- Matrícula rechazada porque el estudiante no posee el prerrequisito.

---

# Ejemplo de ejecución


Ingrese el nombre del estudiante:
Joan

¿Es estudiante de reingreso o arrastre? (S/N):
S

Ingrese la nota final obtenida en "Fundamentos de Programación":
8.5

¿Desea solicitar el cupo para Estructuras de Datos? (S/N):
S

Resultado:
MATRÍCULA APROBADA: Cumple con el prerrequisito.


Si el estudiante obtiene una nota menor a 7 o no posee la materia aprobada, el sistema rechazará automáticamente la matrícula.

---

# Tecnologías utilizadas

- Java
- Programación orientada a objetos (conceptos básicos)
- Arreglos
- Entrada y salida de datos por consola

---

# Conclusión

Con este proyecto se buscó comprender cómo se puede aplicar la programación para resolver un problema cotidiano dentro del ámbito universitario. A través de estructuras de control, arreglos y validaciones, fue posible simular un proceso básico de matrícula, verificando automáticamente que un estudiante cumpla con los prerrequisitos antes de inscribirse en una materia.

Aunque el programa es una versión simplificada de un sistema académico real, permite entender la importancia de validar la información antes de realizar un proceso de matrícula y cómo estas reglas pueden implementarse mediante programación.
