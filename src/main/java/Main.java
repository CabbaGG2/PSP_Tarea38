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

        MessageDigest md = null;
        try {
            md = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            System.out.println("Error: Algoritmo no encontrado." + e.getMessage());
        }

        md.update(password.getBytes());

        byte[] resumen = md.digest();

        String hashGuardado = HexFormat.of().formatHex(resumen);
        System.out.println("Resumen SHA-256: " + hashGuardado);
        System.out.println("Usuario registrado con éxito, intente iniciar sesión.");
        String paswword2 = sc.nextLine();

        md.update(paswword2.getBytes(StandardCharsets.UTF_8));
        byte[] resumen2 = md.digest();
        String hashLogin = HexFormat.of().formatHex(resumen2);

        if (hashGuardado.equals(hashLogin)) {
            System.out.println("ACCESO CONCEDIDO.");
        } else {
            System.out.println("ERROR: Credenciales inválidas.");
        }

    }

    public static void comprobarPassword(String hashGuardado, String hashLogin) {

    }
}
