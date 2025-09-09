//Donde se encuentran todas las interfaces para nuestro programa
public class Interfaces {
    interface Notificador {
        void enviar(String destinatario, String mensaje);
        boolean verificarConexion();
    }

    interface Configurador {
        void configurar(String[] parametros);
        String obtenerConfiguracion();
    }

    interface Plantilla {
        String aplicarPlantilla(String mensaje);
        void setEstilo(String estilo);
    }

    interface NotificacionFactory {
        Notificador crearNotificador();
        Configurador crearConfigurador();
        Plantilla crearPlantilla();
        NotificacionFactory obtenerAlternativa();
    }
}

