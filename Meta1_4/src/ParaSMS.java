//Todas las clases dedicadas para SMS

//Para Twilio
class TwilioNotificador implements Interfaces.Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[Twilio] Enviando SMS a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("SMS enviado exitosamente via Twilio");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[Twilio] Verificando conexión API...");
        return true;
    }
}
class TwilioConfigurador implements Interfaces.Configurador {
    private String apiKey;
    private String numero;
    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros[0];
        this.numero = parametros[1];
    }
    @Override
    public String obtenerConfiguracion() {
        return "Twilio - API Key: " + apiKey + ", Numero: " + numero;
    }
}
class TwilioPlantilla implements Interfaces.Plantilla {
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
class TwilioFactory extends ManejoErrores {
    @Override
    public Interfaces.Notificador crearNotificador() {
        return new TwilioNotificador();
    }

    @Override
    public Interfaces.Configurador crearConfigurador() {
        return new TwilioConfigurador();
    }

    @Override
    public Interfaces.Plantilla crearPlantilla() {
        return new TwilioPlantilla();
    }

    @Override
    public Interfaces.NotificacionFactory obtenerAlternativa() {
        return new NexmoFactory();
    }
}

//Para Nexmo
class NexmoNotificador implements Interfaces.Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[Nexmo] Enviando SMS a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("SMS enviado exitosamente via Nexmo");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[Nexmo] Verificando conexión API...");
        return true;
    }
}
class NexmoConfigurador implements Interfaces.Configurador {
    private String apiKey;
    private String numero;
    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros[0];
        this.numero = parametros[1];
    }
    @Override
    public String obtenerConfiguracion() {
        return "Nexmo - API Key: " + apiKey + ", Numero: " + numero;
    }
}
class NexmoPlantilla implements Interfaces.Plantilla {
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
class NexmoFactory extends ManejoErrores {
    @Override
    public Interfaces.Notificador crearNotificador() {
        return new NexmoNotificador();
    }

    @Override
    public Interfaces.Configurador crearConfigurador() {
        return new NexmoConfigurador();
    }

    @Override
    public Interfaces.Plantilla crearPlantilla() {
        return new NexmoPlantilla();
    }

    @Override
    public Interfaces.NotificacionFactory obtenerAlternativa() {
        return new TwilioFactory();
    }
}
