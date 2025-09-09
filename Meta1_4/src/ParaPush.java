//Todas las clases dedicadas para Push

//Para Firebase
class FirebaseNotificador implements Interfaces.Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[Firebase] Enviando push a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Push enviado exitosamente via Firebase");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[Firebase] Verificando conexión API...");
        return true;
    }
}
class FirebaseConfigurador implements Interfaces.Configurador {
    private String apiKey;
    private String dominio;
    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros[0];
        this.dominio = parametros[1];
    }
    @Override
    public String obtenerConfiguracion() {
        return "Firebase - API Key: " + apiKey + ", Dominio: " + dominio;
    }
}
class FirebasePlantilla implements Interfaces.Plantilla {
    private String estilo;

    @Override
    public String aplicarPlantilla(String mensaje) {
        switch (estilo) {
            case "urgente":
                return "-URGENTE: " + mensaje;
            case "aviso":
                return "-AVISO:  " + mensaje;
            default:
                return mensaje;
        }
    }

    @Override
    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}
class FirebaseFactory extends ManejoErrores {
    @Override
    public Interfaces.Notificador crearNotificador() {
        return new FirebaseNotificador();
    }

    @Override
    public Interfaces.Configurador crearConfigurador() {
        return new FirebaseConfigurador();
    }

    @Override
    public Interfaces.Plantilla crearPlantilla() {
        return new FirebasePlantilla();
    }

    @Override
    public Interfaces.NotificacionFactory obtenerAlternativa() {
        return new OneSignalFactory();
    }
}

//Para OneSignal
class OneSignalNotificador implements Interfaces.Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[OneSignal] Enviando push a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Push enviado exitosamente via OneSignal");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[OneSignal] Verificando conexión API...");
        return true;
    }
}
class OneSignalConfigurador implements Interfaces.Configurador {
    private String apiKey;
    private String dominio;
    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros[0];
        this.dominio = parametros[1];
    }
    @Override
    public String obtenerConfiguracion() {
        return "OneSignal - API Key: " + apiKey + ", Dominio: " + dominio;
    }
}
class OneSignalPlantilla implements Interfaces.Plantilla {
    private String estilo;

    @Override
    public String aplicarPlantilla(String mensaje) {
        switch (estilo) {
            case "urgente":
                return "-URGENTE: " + mensaje;
            case "aviso":
                return "-AVISO:  " + mensaje;
            default:
                return mensaje;
        }
    }

    @Override
    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}
class OneSignalFactory extends ManejoErrores {
    @Override
    public Interfaces.Notificador crearNotificador() {
        return new OneSignalNotificador();
    }

    @Override
    public Interfaces.Configurador crearConfigurador() {
        return new OneSignalConfigurador();
    }

    @Override
    public Interfaces.Plantilla crearPlantilla() {
        return new OneSignalPlantilla();
    }

    @Override
    public Interfaces.NotificacionFactory obtenerAlternativa() {
        return new FirebaseFactory();
    }
}