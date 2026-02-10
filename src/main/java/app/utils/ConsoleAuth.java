package app.utils;

import java.util.Scanner;

/**
 * Utilidad para manejar la autenticacion por consola.
 * Credenciales fijas: usuario=patmic, contrasena=123
 */
public class ConsoleAuth {
    private static final String epValidUser = "patmic";
    private static final String epValidPassword = "123";

    /**
     * Solicita credenciales desde la consola y valida.
     * Si son incorrectas, termina la ejecucion.
     * 
     * @return true si las credenciales son validas
     */
    public static boolean epAuthenticate() {
        Scanner epScanner = new Scanner(System.in);
        int epAttempts = 0;
        final int epMaxAttempts = 3;

        while (epAttempts < epMaxAttempts) {
            System.out.println("========================================");
            System.out.println("   BioSystem Laboratory - Autenticacion");
            System.out.println("========================================");
            System.out.println("Intento " + (epAttempts + 1) + " de " + epMaxAttempts);

            System.out.print("Usuario: ");
            String epUser = epScanner.nextLine();

            System.out.print("Contrasena: ");
            String epPassword = epScanner.nextLine();

            if (epUser.equals(epValidUser) && epPassword.equals(epValidPassword)) {
                System.out.println("\n[+] Autenticacion exitosa. Iniciando aplicacion...\n");
                return true;
            } else {
                System.out.println("\n[-] Error: Usuario o contrasena incorrectos.");
                epAttempts++;
            }
        }

        System.out.println("\n[!] Maximo de intentos alcanzado. Cerrando sistema.");
        return false;
    }
}
