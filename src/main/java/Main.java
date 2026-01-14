import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la contraseña: ");
        String password = sc.nextLine();

        String hashGuardado = generarHash(password);

        System.out.println("Resumen SHA-256: " + hashGuardado);
        System.out.println("------------------------------");
        System.out.println("Usuario registrado con éxito, intente iniciar sesión.");
        System.out.println("Contraseña: ");

        String paswword2 = sc.nextLine();

        if (comprobarPassword(hashGuardado, paswword2)) {
            System.out.println("ACCESO CONCEDIDO.");
        } else {
            System.out.println("ERROR: Credenciales inválidas.");
        }

    }

    /**
     * Comprueba si la contraseña ingresada coincide con el hash almacenado.
     *
     * @param hashGuardado  El hash almacenado de la contraseña.
     * @param passwordLogin La contraseña ingresada por el usuario.
     * @return true si la contraseña es correcta, false en caso contrario.
     */
    public static boolean comprobarPassword(String hashGuardado, String passwordLogin) {
        String hashLogin = generarHash(passwordLogin);
        return hashLogin.equals(hashGuardado);
    }

    /**
     * Genera el hash SHA-256 de una contraseña dada.
     *
     * @param password La contraseña a hashear.
     * @return El hash SHA-256 en formato hexadecimal.
     */
    private static String generarHash(String password) {
        MessageDigest md = null;
        try {
            md = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            System.out.println("Error: Algoritmo no encontrado." + e.getMessage());
        }

        md.update(password.getBytes(StandardCharsets.UTF_8));
        byte[] resumen = md.digest();
        return HexFormat.of().formatHex(resumen);
    }
}
