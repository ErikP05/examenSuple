package app.utils;

import java.util.Scanner;

/**
 * Utilidad para manejar la autenticación por consola.
 * Credenciales fijas: usuario=patmic, contraseña=123
 */
public class ConsoleAuth {
    private static final String VALID_USER = "patmic";
    private static final String VALID_PASSWORD = "123";

    /**
     * Solicita credenciales desde la consola y valida.
     * Si son incorrectas, termina la ejecución.
     * @return true si las credenciales son válidas
     */
    public static boolean authenticate() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("========================================");
        System.out.println("   BioSystem Laboratory - Autenticación");
        System.out.println("========================================");
        System.out.print("Usuario: ");
        String user = scanner.nextLine();
        
        System.out.print("Contraseña: ");
        String password = scanner.nextLine();
        
        if (user.equals(VALID_USER) && password.equals(VALID_PASSWORD)) {
            System.out.println("\n✓ Autenticación exitosa. Iniciando aplicación...\n");
            return true;
        } else {
            System.out.println("\n✗ Error: Usuario o contraseña incorrectos.");
            System.exit(1);
            return false;
        }
    }
}
