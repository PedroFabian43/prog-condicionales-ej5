import java.util.Scanner;

public class InicioSesion {
    public static void main(String[] args) throws Exception {

        final String USER = "user";
        final String PASSWORD = "contra";

        final String MSG_INICIO_OK = "Bienvenid@";
        final String MSG_USER_FAIL = "El usuario no es correcto o no existe";
        final String MSG_PASS_FAIL = "La contraseña no es correcta";

        final String PETICION_USER= "Usuario: ";
        final String PETICION_PASS= "Contraseña: ";

        String usuario;
        String contrasenya;
        String msg = MSG_INICIO_OK;

        Scanner sc = new Scanner(System.in);

        System.out.print(PETICION_USER);
        usuario = sc.nextLine().trim();

        System.out.print(PETICION_PASS);
        contrasenya = sc.nextLine().trim();

        if(USER.equals(usuario) && !PASSWORD.equals(contrasenya)){
            msg = MSG_PASS_FAIL;
        }
        else if(!USER.equals(usuario)){
            msg = MSG_USER_FAIL;
        }
        

        System.out.println(msg);

        sc.close();
    }
}
