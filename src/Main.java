import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nombre = "";
        String aspecto = "🛶";
        int energia = 5;
        int hambre = 5;
        int felicidad = 5;
        int dinero = 5;
        int comida = 5;

        boolean continuar = false;
        while (!continuar) {
            System.out.print("\n¿Qué nombre quiere ponerle a tu mascota?");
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
                    System.out.println("Opción aún en desarrollo o no válida");

            }
        }
    }
}
