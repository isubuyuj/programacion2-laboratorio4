# Proyecto de Programación II - Laboratorio 4

Este proyecto reúne una serie de ejercicios en Java orientados a fundamentos de programación, herencia, polimorfismo y manejo de entrada/salida por consola. La idea principal es practicar la organización de clases en paquetes y la resolución de problemas usando objetos y estructuras básicas.

## ¿Cómo funciona el proyecto?

El proyecto está organizado por paquetes, cada uno representa un conjunto de ejercicios o un tema concreto:

- `fundamentos`: contiene los ejercicios de lógica básica y validación de entradas.
- `ejercicio1_animales`: implementa un sistema de animales con herencia.
- `ejercicio2_vehiculos`: modela distintos tipos de vehículos con atributos específicos.
- `ejercicio3_pagos`: abstrae diferentes formas de procesar pagos.
- `ejercicio4_biblioteca`: representa materiales bibliográficos con tipos especializados.

Cada paquete tiene una clase principal con el nombre `Main...` que ejecuta la demostración del ejercicio. La compilación y ejecución se hace con Java, usando la estructura de paquetes como punto de entrada.

## Estructura del proyecto

```text
src/
├── ejercicio1_animales/
│   ├── Animal.java
│   ├── Gato.java
│   ├── MainAnimales.java
│   ├── Perro.java
├── ejercicio2_vehiculos/
│   ├── Carro.java
│   ├── MainVehiculos.java
│   ├── Moto.java
│   ├── Vehiculo.java
├── ejercicio3_pagos/
│   ├── MainPagos.java
│   ├── Pago.java
│   ├── PagoEfectivo.java
│   ├── PagoTarjeta.java
├── ejercicio4_biblioteca/
│   ├── Libro.java
│   ├── MainBiblioteca.java
│   ├── Material.java
│   ├── Revista.java
├── fundamentos/
│   └── MainFundamentos.java
bin/
└── archivos compilados de Java
```

## Cómo ejecutar el proyecto

### Opción 1: desde VS Code

- Abre la carpeta del proyecto.
- Asegúrate de tener la extensión de Java instalada.
- Ejecuta la clase principal que quieras revisar, por ejemplo:
  - `MainAnimales`
  - `MainVehiculos`
  - `MainPagos`
  - `MainBiblioteca`
  - `MainFundamentos`

### Opción 2: desde la terminal

Desde la raíz del proyecto:

```powershell
Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { javac -d bin $_.FullName }
```

Luego, para ejecutar un ejercicio concreto:

```powershell
java -cp bin ejercicio1_animales.MainAnimales
java -cp bin ejercicio2_vehiculos.MainVehiculos
java -cp bin ejercicio3_pagos.MainPagos
java -cp bin ejercicio4_biblioteca.MainBiblioteca
java -cp bin fundamentos.MainFundamentos
```

## Cómo se resuelve cada ejercicio

### Ejercicio 1: Sistema de animales

La base del problema es la clase abstracta `Animal`, que define un atributo común (`nombre`) y un método abstracto `hacerSonido()`. Esto fuerza a que cada tipo de animal implemente su propio sonido.

- `Animal` guarda el nombre del animal.
- `Perro` implementa `hacerSonido()` con el mensaje: `¡Guau guau!`.
- `Gato` implementa `hacerSonido()` con el mensaje: `¡Miau miau!`.
- `MainAnimales` crea objetos de tipo `Animal` usando instancias de `Perro` y `Gato` y llama al método común `hacerSonido()`.

Este ejercicio demuestra el uso de herencia y polimorfismo.

### Ejercicio 2: Sistema de vehículos

La clase `Vehiculo` representa la información general que comparten todos los vehículos: marca, modelo y año.

- `Carro` agrega el atributo `puertas` y sobrescribe `mostrarDatos()`.
- `Moto` agrega el atributo `tieneSidecar` y también sobrescribe `mostrarDatos()`.
- `MainVehiculos` crea un carro y una moto, y muestra sus datos en pantalla.

Se utiliza herencia para evitar repetir atributos comunes y reutilizar el comportamiento base.

### Ejercicio 3: Sistema de pagos

La clase `Pago` define el valor base del pago con el atributo `monto` y el método `procesarPago()`.

- `PagoTarjeta` extiende `Pago` y agrega el número de tarjeta.
- `PagoEfectivo` extiende `Pago` y muestra un mensaje específico para pago en efectivo.
- `MainPagos` crea un pago con tarjeta y otro en efectivo, y llama al método `procesarPago()`.

La solución se enfoca en la especialización del comportamiento según el tipo de pago.

### Ejercicio 4: Sistema de biblioteca

La clase `Material` representa un elemento genérico con título y autor.

- `Libro` agrega la cantidad de páginas.
- `Revista` agrega el número de edición.
- Ambos sobrescriben `mostrarInformacion()` para mostrar datos específicos.
- `MainBiblioteca` crea un libro y una revista, y muestra su información.

Este ejercicio vuelve a aplicar herencia y polimorfismo para manejar distintos tipos de materiales con una interfaz común.

### Ejercicios 5 al 12: fundamentos básicos

Todos estos ejercicios están integrados dentro de `MainFundamentos` y se ejecutan en secuencia, usando un `Scanner` para leer datos desde consola.

#### Ejercicio 5: Validación de edad

- Lee una edad desde teclado.
- Verifica que el valor sea positivo.
- Si es inválido, muestra un mensaje de error.

#### Ejercicio 6: División segura

- Pide dos números.
- Si el denominador es cero, impide la operación.
- Si es válido, realiza la división con validación previa.

#### Ejercicio 7: Entrada numérica

- Solicita un número.
- Intenta convertir el valor a `double`.
- Si el usuario escribe texto, muestra un error de formato.

#### Ejercicio 8: Promedio de notas

- Pide 5 notas.
- Suma todas las notas.
- Divide la suma entre 5 para obtener el promedio.
- Si una nota no es válida, se toma como 0 para evitar que el programa falle.

#### Ejercicio 9: Número mayor

- Solicita tres números.
- Compara los valores para determinar cuál es el mayor.
- Muestra el resultado final.

#### Ejercicio 10: Estadísticas básicas

- Pide 5 números.
- Calcula la suma, promedio, mayor y menor.
- Recorre el arreglo para encontrar los valores extremos.

#### Ejercicio 11: Clasificación de edad

- Ingresa la edad del usuario.
- Evalúa en qué rango se encuentra:
  - menor o igual a 12: Niño
  - menor o igual a 17: Adolescente
  - mayor a 17: Adulto

#### Ejercicio 12: Menú básico

- Muestra un menú con dos opciones:
  - 1. Sumar
  - 2. Restar
- Lee una opción y dos números.
- Realiza la operación correspondiente.
- Si la opción no es válida, informa al usuario.

## Conclusión

Este proyecto está diseñado para practicar:

- encapsulamiento,
- herencia,
- polimorfismo,
- manejo de excepciones,
- lectura de datos por consola,
- lógica aplicada en problemas sencillos.

En conjunto, representa una introducción clara a la programación orientada a objetos en Java.
