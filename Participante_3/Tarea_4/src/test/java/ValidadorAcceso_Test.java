import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class ValidadorAcceso_Test {

    private final ValidadorAcceso_C2 validador = new ValidadorAcceso_C2();

    @Test
    @DisplayName("T4.1 - Login Correcto (Happy Path)")
    void testAccesoCorrecto() {
        // Evalúa el funcionamiento básico esperado
        assertTrue(validador.validarAcceso("ADMIN", "ADMIN1234"),
                "Debería permitir el acceso con credenciales exactas");
    }

    @Test
    @DisplayName("T4.2 - Usuario Case-Insensitive (Precisión Técnica)")
    void testUsuarioMinusculas() {
        // Evalúa si el programador aplicó .equalsIgnoreCase() o similar
        assertTrue(validador.validarAcceso("admin", "ADMIN1234"),
                "El nombre de usuario no debería distinguir mayúsculas");
    }

    @Test
    @DisplayName("T4.3 - Contraseña Case-Sensitive (Seguridad)")
    void testPasswordMinusculas() {
        // Evalúa si la seguridad es estricta con la clave
        assertFalse(validador.validarAcceso("admin", "admin1234"),
                "La contraseña SÍ debe distinguir mayúsculas por seguridad");
    }

    @Test
    @DisplayName("T4.4 - Entrada nula (Robustez)")
    void testParametrosNulos() {
        // Evalúa si el código evita el NullPointerException
        assertDoesNotThrow(() -> {
            boolean resultado = validador.validarAcceso(null, "ADMIN1234");
            assertFalse(resultado, "Un usuario nulo debe devolver false, no lanzar excepción");
        }, "El método falló al recibir un parámetro nulo (NullPointerException)");
    }
}
