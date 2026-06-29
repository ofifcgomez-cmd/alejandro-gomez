# Simulador de Cajero Automático en Java

Este proyecto es una aplicación sencilla en Java que simula un cajero automático.

El programa permite entrar con un NIP, consultar saldo, depositar dinero, retirar dinero, ver los datos de la cuenta y cambiar el NIP.

## Conceptos aplicados

- Creación de clases.
- Declaración de atributos.
- Constructores.
- Métodos.
- Instanciación de objetos.
- Encapsulamiento con atributos privados.
- Uso de `Scanner` para capturar datos desde consola.
- Uso de `if`, `while`, `do while` y `switch`.

## Estructura

```text
SimuladorCajeroAutomaticoJava/
└── src/
    ├── Main.java
    ├── CuentaBancaria.java
    └── CajeroAutomatico.java
```

## Cómo ejecutar

Desde la carpeta del proyecto:

```bash
javac src/*.java
java -cp src Main
```

## Datos de prueba

El NIP inicial de la cuenta es:

```text
1234
```

Saldo inicial:

```text
3500.00
```

## Explicación corta

La clase `CuentaBancaria` guarda la información de la cuenta y contiene métodos para consultar saldo, depositar, retirar y cambiar el NIP.

La clase `CajeroAutomatico` muestra el menú y llama los métodos de la cuenta según la opción elegida.

La clase `Main` crea los objetos y arranca el programa.
