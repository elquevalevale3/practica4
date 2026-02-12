import java.time.LocalDateTime;
import java.util.Scanner;

public class principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("¿Cuántos usuarios quieres crear?");
        int n = sc.nextInt();
        sc.nextLine();

        Usuario[] usuarios = crearUsuarios(n, sc);

        for (Usuario u : usuarios) {
            u.mostrar();
        }
    }

    public static Usuario[] crearUsuarios(int n, Scanner sc) {
        Usuario[] array = new Usuario[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Usuario " + (i + 1));
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Apellidos: ");
            String apellidos = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();

            array[i] = new Usuario(nombre, apellidos, email);
        }

        return array;
    }
}