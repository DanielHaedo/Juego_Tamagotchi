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
            String resp =  sc.nextLine();
            if (resp.equalsIgnoreCase("F")) {
                continuar = true;
            }
        }
    }
}
