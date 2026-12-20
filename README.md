# Tamagotchi en Java - Práctica MP03

Práctica de programación en **Java** (1º DAM) donde hay que programar una mascota virtual por consola. La idea es ir cuidándola turno a turno para que no se le acabe la energía, el hambre o la felicidad.

## Cómo funciona el programa por dentro

Todo el código está en `src/Main.java` y está dividido en varias partes usando bucles `while`, `switch` e `if`:

### 1. Inicio y reinicio de partida
Al arrancar hay un `while (otraPartida)` que engloba todo el juego. Dentro se crean las variables de la mascota desde cero: `energia`, `hambre`, `felicidad`, `dinero` y `comida`, todas empezando en **5**. Así, si la mascota muere y quieres empezar otra vez, se reinician todos los valores solos.

### 2. Elegir nombre y aspecto
Antes de entrar al juego hay otro `while (!continuar)` para configurar la mascota:
* Te pide escribir el nombre por teclado con `Scanner`.
* Te deja elegir entre 4 emojis con un `switch` (⛰️, 🐎, 🐉, 🐸) y si pones otro número te asigna una canoa (🛶) por defecto.
* Al final te pregunta si quieres confirmar (`F`) o volver a cambiarlo (`V`). Hasta que no pongas `F` no empieza la partida.

### 3. El menú principal (`while (jugando)`)
Mientras la mascota siga viva y no le des a salir, se repite el menú con las 6 opciones. Para leer los números uso `Integer.parseInt(sc.nextLine())` para que no se quede pillado el `Scanner` con los saltos de línea.

Dentro del `switch` principal pasa esto:
* **1. Dar de comer:** Mira si tienes comida (`comida > 0`). Si tienes, te resta 1 de comida, te suma `+3` de hambre y te quita `-1` de energía. Si no tienes, te avisa para que vayas a la tienda.
* **2. Jugar:** Tiene otro `switch` dentro con 3 minijuegos:
    * *Dados:* Saca dos números aleatorios del 1 al 6 con `Random` (uno para ti y otro para la mascota) y gana el mayor.
    * *Piedra, papel o tijera:* Pide tu opción del 1 al 3, la máquina saca otro aleatorio y comprueba quién gana con varios `if`.
    * *Adivina el número (Extra):* Genera un número secreto del 1 al 10 y tienes un `while` de 3 intentos para acertarlo. Te va diciendo si es más alto o más bajo y si aciertas hace `break`.
    * Al salir del juego, si has ganado (`resultado == 1`) te da `+2` de felicidad, `+3` monedas y `-2` de energía. Si pierdes te quita `-1` de felicidad.
* **3. Dormir:** Sube `+4` de energía pero baja `-1` de felicidad.
* **4. Tienda:** Entra en un bucle `while (enTienda)` donde ves tus monedas y puedes comprar comida (vale **3 monedas** cada una) hasta que pulses `2` para salir.
* **5. Ver estado:** Muestra por pantalla el nombre en mayúsculas, el emoji, los stats sobre 10 y cuántas monedas y comida te quedan.
* **6. Salir:** Pone `jugando = false` para terminar la partida.

### 4. Límites y muerte de la mascota
En cada acción hay `if` para controlar que ningún valor pase de **10** ni baje de **0**.

Al final de cada turno se comprueba `if (energia == 0 || hambre == 0 || felicidad == 0)`. Si alguno llega a 0, `muerto` pasa a `true` y se corta el bucle del juego. Fuera ya te sale el mensaje de que ha muerto y te pregunta si quieres crear otra mascota (`S/N`).

---

## Cómo ejecutarlo

Se puede abrir directamente en **IntelliJ IDEA** y darle a *Run* en `src/Main.java`, o hacerlo desde la consola:

```bash
git clone https://github.com/DanielHaedo/Juego_tamagotchi.git
cd Juego_Tamagotchi
javac src/Main.java
java -cp src Main
```
*(Si en la consola de Windows no se ven bien los emojis, mejor ejecutarlo desde la terminal de IntelliJ).*

---

## Criterios de Evaluación (RA3 - MP03)

* **3.b (Estructuras de repetición):** Uso de bucles `while` para repetir partidas, validar el menú de creación, mantener el menú principal activo, navegar por la tienda y contar los 3 intentos en el juego de adivinar el número.
* **3.c (Sentencias de salto):** Uso de `break` para salir de los `switch` y para cortar el bucle del minijuego cuando se acierta el número antes de gastar los intentos.
* **3.e (Estructuras de control):** Uso de `if / else if / else` y `switch` para los menús, controlar los topes de 0 a 10, calcular quién gana en los minijuegos y detectar cuándo muere la mascota.

---

## Autor
* **Daniel Haedo** - 1º DAM ([DanielHaedo](https://github.com/DanielHaedo))
