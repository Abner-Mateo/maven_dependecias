 Proyecto – Validación de Expresiones Algebraicas con Pila y Ofuscación

 Descripción General
Este proyecto implementa un sistema de validación de expresiones algebraicas utilizando una estructura de datos tipo pila, desarrollada manualmente sin utilizar la clase Stack de Java.

Además, se aplicó ofuscación reproducible utilizando Maven y ProGuard, y se realizaron pruebas de ingeniería inversa y regresión desde consola, con el fin de demostrar que la protección del código no afecta el comportamiento funcional del programa.

 Objetivos del Proyecto
- Implementar una estructura de pila manualmente.
- Validar expresiones algebraicas correctamente balanceadas.
- Generar un JAR ejecutable.
- Aplicar ofuscación reproducible con Maven.
- Realizar ingeniería inversa sobre el JAR ofuscado.
- Ejecutar pruebas de regresión desde consola.

 Tecnologías Utilizadas
- Java 
- Maven
- ProGuard
- JD-GUI (ingeniería inversa)
- Consola del sistema

---

 Estructura del Proyecto

 Parte A – Diseño de la solución
Se diseñó un algoritmo que utiliza una pila para verificar si una expresión algebraica está correctamente balanceada en cuanto al uso de paréntesis.

El algoritmo recorre la expresión carácter por carácter:
- Si encuentra un paréntesis de apertura, lo apila.
- Si encuentra un paréntesis de cierre, desapila.
- Al finalizar, si la pila está vacía, la expresión es válida.

 Parte B – Implementación funcional
Se implementó una estructura de pila propia, sin utilizar la clase Stack de Java.

Se desarrolló un handler que recibe la expresión desde la consola y determina si la expresión es válida o inválida.

La aplicación recibe la expresión como argumento:

```bash
java -jar stackHandler.jar "(a+b)*(c-d)"

Parte C – Ofuscación reproducible 
<id>obfuscate</id>
mvn clean package -Pobfuscate

stackHandler-0.0.1-SNAPSHOT.jar
stackHandler-0.0.1-SNAPSHOT-obfuscated.jar


--Parte D – Ingeniería Inversa

Se utilizó la herramienta JD-GUI para decompilar el JAR ofuscado.

Observaciones:

Los nombres de clases, métodos y variables fueron reemplazados por identificadores sin significado.

La lectura del código se vuelve considerablemente más compleja.

La estructura lógica se conserva, pero la claridad se pierde.

conclucion
La ofuscación dificulta notablemente la comprensión del código, sin afectar su funcionalidad.

----Parte E – Prueba de Regresión desde Consola

Se ejecutaron ambos JAR desde consola utilizando la misma expresión.

JAR normal:
java -jar stackHandler-0.0.1-SNAPSHOT.jar "(a+b)*(c-d)"

Las capturas de pantalla solicitadas se encuentran en la carpeta