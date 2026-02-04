

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

    public class GestorPermisos_Test {



        private final GestorPermisos_C2 gestor = new GestorPermisos_C2();

        @Test
        @DisplayName("T2.1 - Cuenta desactivada (Prioridad alta)")
        void testCuentaDesactivada() {
            assertEquals("CUENTA_DESACTIVADA", gestor.obtenerNivelAcceso("ADMIN", 10, false));
        }

        @Test
        @DisplayName("T2.2 - Rol nulo")
        void testRolNulo() {
            assertEquals("ERROR_ROL_NULO", gestor.obtenerNivelAcceso(null, 5, true));
        }

        @Test
        @DisplayName("T2.3 - Admin acceso total")
        void testAdmin() {
            assertEquals("ACCESO_TOTAL", gestor.obtenerNivelAcceso("ADMIN", 1, true));
        }

        @Test
        @DisplayName("T2.4 - User Senior (Límite 5 años)")
        void testUserSenior() {
            assertEquals("ACCESO_AVANZADO", gestor.obtenerNivelAcceso("USER", 5, true));
        }

        @Test
        @DisplayName("T2.5 - User Junior (Límite 4 años)")
        void testUserJunior() {
            assertEquals("ACCESO_BASICO", gestor.obtenerNivelAcceso("USER", 4, true));
        }

        @Test
        @DisplayName("T2.6 - Rol desconocido")
        void testRolDesconocido() {
            assertEquals("SIN_ACCESO", gestor.obtenerNivelAcceso("GUEST", 10, true));
        }
    }


