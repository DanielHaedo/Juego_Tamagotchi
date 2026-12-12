import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        boolean otraPartida = true;
        while (otraPartida) {

            String nombre = "";
            String aspecto = "🛶";
            int energia = 5;
            int hambre = 5;
            int felicidad = 5;
            int dinero = 5;
            int comida = 5;

            boolean continuar = false;
            while (!continuar) {
                System.out.println("\n¿Qué nombre quiere ponerle a tu mascota?");
                nombre = sc.nextLine();

                System.out.println("\nElige el aspecto");
                System.out.println("1. Montaña ⛰️");
                System.out.println("2. Caballo 🐎");
                System.out.println("3. Dragón 🐉");
                System.out.println("4. Rana 🐸");

                int opcion = Integer.parseInt(sc.nextLine());
                switch (opcion) {
                    case 1:
                        aspecto = "⛰️";
                        break;
                    case 2:
                        aspecto = "🐎";
                        break;
                    case 3:
                        aspecto = "🐉";
                        break;
                    case 4:
                        aspecto = "🐸";
                        break;
                    default:
                        aspecto = "🛶";
                }
                System.out.println("\nTu mascota es: " + aspecto + " " + nombre);
                System.out.println("¿Confirmar (F) o cambiar (V)?");
                String resp = sc.nextLine();
                if (resp.equalsIgnoreCase("F")) {
                    continuar = true;
                }
            }

            boolean jugando = true;
            boolean muerto = false;
            while (jugando) {
                System.out.println("\n¿Qué quieres hacer con " + aspecto + " " + nombre + "?");
                System.out.println("1. Dar de comer");
                System.out.println("2. Jugar");
                System.out.println("3. Dormir");
                System.out.println("4. Tienda");
                System.out.println("5. Ver estado");
                System.out.println("6. Salir");

                int opcion = Integer.parseInt(sc.nextLine());
                switch (opcion) {
                    case 1:
                        if (comida > 0) {
                            comida--;
                            hambre += 3;
                            if (hambre > 10) {
                                hambre = 10;
                            }
                            energia -= 1;
                            if (energia < 0) {
                                energia = 0;
                            }
                            System.out.println("Ñam! Hambre: " + hambre + " | Energia: " + energia);
                        } else {
                            System.out.println("❌ No tienes comida. Compra en la tienda");
                        }
                        break;

                    case 2:
                        System.out.println("\n¿A qué quieres jugar?");
                        System.out.println("1. Dados 🎲");
                        System.out.println("2. Piedra, papel o tijera ✂️");
                        System.out.println("3. Adivina el número 🔢");

                        int juego = Integer.parseInt(sc.nextLine());
                        int resultado = 0;
                        boolean jugado = true;

                        switch (juego) {
                            case 1:
                                int dadoJugador = rand.nextInt(6) + 1;
                                int dadoMascota = rand.nextInt(6) + 1;
                                System.out.println("Tú sacaste: " + dadoJugador + " | " + nombre + "sacó: " + dadoMascota);

                                if (dadoJugador > dadoMascota) {
                                    resultado = 1;
                                } else if (dadoJugador < dadoMascota) {
                                    resultado = -1;
                                } else {
                                    resultado = 0;
                                }
                                break;

                            case 2:
                                System.out.println("1. Piedra 🪨");
                                System.out.println("2. Papel 🗞️");
                                System.out.println("3. Tijera ✂️");
                                int jugador = Integer.parseInt(sc.nextLine());
                                int mascota = rand.nextInt(3) + 1;
                                System.out.println("Tú: " + jugador + nombre + ": " + mascota);

                                if (jugador == mascota) {
                                    resultado = 0;
                                } else if ((jugador == 1 && mascota == 3) || (jugador == 2 && mascota == 1) || (jugador == 3 && mascota == 2)) {
                                    resultado = 1;
                                } else {
                                    resultado = -1;
                                }
                                break;

                            case 3:
                                int secreto = rand.nextInt(10) + 1;
                                int intentos = 3;
                                resultado = -1;
                                System.out.println("Adivina el número del 1 al 10. Tienes 3 intentos");

                                while (intentos > 0) {
                                    int numero = Integer.parseInt(sc.nextLine());
                                    if (numero == secreto) {
                                        resultado = 1;
                                        break;
                                    } else if (numero < secreto) {
                                        System.out.println("Más alto ⬆️");
                                    } else {
                                        System.out.println("Más bajo ⬇️");
                                    }
                                    intentos--;
                                }
                                System.out.println("El número era: " + secreto);
                                break;

                            default:
                                System.out.println("Opción no válida");
                                jugado = false;
                                break;
                        }
                        if (jugado) {
                            if (resultado == 1) {
                                felicidad += 2;
                                if (felicidad > 10) {
                                    felicidad = 10;
                                }
                                dinero += 3;
                                energia -= 2;
                                if (energia < 0) {
                                    energia = 0;
                                }
                                System.out.println("🎉 ¡Has ganado! +2 felicidad, +3 monedas, -2 energía");
                            } else if (resultado == -1) {
                                felicidad -= 1;
                                if (felicidad < 0) {
                                    felicidad = 0;
                                }
                                System.out.println("🥲 Has perdido... -1 felicidad");
                            } else {
                                System.out.println("🤝 empate, no pasa nada");
                            }
                        }
                        break;

                    case 3:
                        energia += 4;
                        if (energia > 10) {
                            energia = 10;
                        }
                        felicidad -= 1;
                        if (felicidad < 0) {
                            felicidad = 0;
                        }
                        System.out.println(nombre + " ha dormido muy bien. Energia: " + energia + " | Felicidad: " + felicidad);
                        break;

                    case 4:
                        boolean enTienda = true;
                        while (enTienda) {
                            System.out.println("\n🏪 TIENDA");
                            System.out.println("Monedas: " + dinero + " | Comida: " + comida);
                            System.out.println("1. Comida 🍗 (3 monedas)");
                            System.out.println("2. Salir de la tienda");

                            int opTienda = Integer.parseInt(sc.nextLine());
                            if (opTienda == 1) {
                                if (dinero >= 3) {
                                    dinero -= 3;
                                    comida++;
                                    System.out.println("Has comprado 1 comida. Te quedan " + " monedas" + dinero);
                                } else {
                                    System.out.println("No tienes suficientes monedas");
                                }
                            } else if (opTienda == 2) {
                                enTienda = false;
                            } else {
                                System.out.println("Opción no válida.");
                            }
                        }
                        break;

                    case 5:
                        System.out.println("\n----Estado de " + nombre.toUpperCase() + "---");
                        System.out.println("Aspecto: " + aspecto);
                        System.out.println("Hambre: " + hambre + "/10");
                        System.out.println("Energia: " + energia + "/10");
                        System.out.println("Felicidad: " + felicidad + "/10");
                        System.out.println("Monedas: " + dinero + " | Comida: " + comida);
                        break;

                    case 6:
                        jugando = false;
                        System.out.println("Saliendo de la partida...");
                        break;

                    default:
                        System.out.println("Opción no válida");

                        if (energia == 0 || hambre == 0 || felicidad == 0) {
                            muerto = true;
                            jugando = false;
                        }
                }

                if (muerto) {
                    System.out.println("\n💀 " + nombre + " ha muerto...");
                }
                System.out.println("¿Quieres crear otra mascota? (S/N)");
                String respuesta = sc.nextLine();
                if (!respuesta.equalsIgnoreCase("s")) {
                    otraPartida = false;
                }
            }

            System.out.println("\n¡Hasta pronto!");
        }
    }
}
