# Ejercicio 1: Análisis y Teoría Aplicada 
## Enunciado:
<<<<<<< HEAD
## 1
=======

>>>>>>> 1c37eba092897d7395b28d24307801a23bf01b61
Explica con tus propias palabras qué es el "desfase objeto-relacional" (pág. 4-5 de los apuntes).

El desfase objeto-relacional es la diferencia que existe entre la estructuración, representación y persistencia de datos y objetos. Ambos modelos representan la informacion de manera distinta.

Algunas caracteristicas de POO o de los lenguajes difieren, por lo que hay que revisar algunos aspectos como los tipos complejos o las relaciones dentro de los objetos ,para saber plasmarlas en la base de datos.

<<<<<<< HEAD
## 2
De los 4 tipos de drivers JDBC (pág. 14), ¿cuál elegirías para una aplicación web distribuida en Internet y por qué? ¿Y para una aplicación de escritorio que se conecta a una base de datos local?
-Para una aplicación web usaria Protocolo Nativo Thin / Pure Java por que actualmente es el estandar por que se comunica directamente con la base de datos mediante sockets TCP/IP usando un protocolo estandar de SGBD si necesidad de un servidor middleware.
-Para una aplicación de escritorio usaria Protocolo Nativo Thin / Pure Java por que con incluir un único archivo .jar dentro de tu aplicación para que funcione en cualquier sistema operativo sin instalaciones extra, manteniendo además un rendimiento excelente.

## 3
¿Qué ventajas e inconvenientes tiene usar un conector (driver) frente a intentar comunicarse con la base de datos 
### VENTAJAS:
-Portabilidad si en un futuro se cambia de de MySQL a PostgresSQL solo cambias el archivo .jar del driver sin modificar la lógica de acceso.
-Facilidad de aprendizaje.
-Compatibilidad: permite integrar tu aplicación fácilmente con frameworks modernos.
-Seguridad :los conectores estan auditados y facilitan la prevencion de inyecciones SQL,mediante consultas parametrizadas.
### DESVENTAJAS
-Menor acceso a caracteristicas exclusivas del motor.
-Ligera sobre carga del rendimeinto,traducir las consultas añde una capa extra de procesamiento en memoria.
-Dependencia de las actualizaciones del conector.
=======
De los 4 tipos de drivers JDBC (pág. 14), ¿cuál elegirías para una aplicación web distribuida en Internet y por qué? ¿Y para una aplicación de escritorio que se conecta a una base de datos local?


¿Qué ventajas e inconvenientes tiene usar un conector (driver) frente a intentar comunicarse con la base de datos de forma propietaria?
>>>>>>> 1c37eba092897d7395b28d24307801a23bf01b61
