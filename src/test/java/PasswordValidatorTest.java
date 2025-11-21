import org.example.PasswordValidator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PasswordValidatorTest {
    private PasswordValidator validator;

    @BeforeEach
    public void instancia(){
        validator = new PasswordValidator();
    }

    @Test
    public void usuarioIngresaContrasenaNull() {
        Assertions.assertThrows(IllegalArgumentException.class, ()->{
            validator.isValid(null);
        });
    }

    @Test
    public void usuarioIngresaContrasenaLongitudCorrecta(){
        String contrasenia = "Secure123!";
        Assertions.assertTrue(validator.isValid(contrasenia));
    }

    @Test
    public void usuarioIngresaContrasenaInvalida(){
        String contrasenia = "nosecura!";
        Assertions.assertFalse(validator.isValid(contrasenia));
    }

    @Test
    public void usuarioIngresaContrasenaConLongitudIncorrecta (){
        String contrasenia1 = "h";
        String contrasenia2 = "hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh";
        Assertions.assertFalse(validator.isValid(contrasenia1));
        Assertions.assertFalse(validator.isValid(contrasenia2));
    }

    @Test
    public void usuarioIngresaContrasenaConEspaciosEntreCarateres (){
        String contrasenia1 = "S e c u r e 1 2 3 !";
        Assertions.assertTrue(validator.isValid(contrasenia1));
    }

    @Test
    public void usuarioIngresaContrasenaSinCaracteresNumericos (){
        String contrasenia1 = "Secure!!!!!!";
        Assertions.assertFalse(validator.isValid(contrasenia1));
    }

    @Test
    public void usuarioIngresaContrasenaVaciaOSoloEspaciosAlInicioOAlFinal() {
        String contrasenia1 = "";
        String contrasenia2 = "   ";

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            validator.isValid(contrasenia1);
        });
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            validator.isValid(contrasenia2);
        });
    }

    @Test
    public void UsuarioIngresaContraseñaConEspacioAlInicioYAlFinal(){
        String contrasenia1 = " Secure123!";
        String contrasenia2 = "Secure123! ";

        Assertions.assertFalse(validator.isValid(contrasenia1));
        Assertions.assertFalse(validator.isValid(contrasenia2));
    }

    @Test
    public void usuarioIngresaContrasenaSinEspecificaciones() {
        String contrasenia1 = "secure123!";
        String contrasenia2 = "SECURE123!";
        String contrasenia3 = "SecurePassword123";
        String contrasenia4 = "Secure  123!";
        String contrasenia5 = "Secure123!´ñ";
        Assertions.assertAll(
                () -> Assertions.assertFalse(validator.isValid(contrasenia1)),
                () -> Assertions.assertFalse(validator.isValid(contrasenia2)),
                () -> Assertions.assertFalse(validator.isValid(contrasenia3)),
                () -> Assertions.assertFalse(validator.isValid(contrasenia4)),
                () -> Assertions.assertFalse(validator.isValid(contrasenia5))
        );
    }
}
