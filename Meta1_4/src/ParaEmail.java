//Todas las clases dedicadas para Email

//Para SendGrid
class SendGridNotificador implements Interfaces.Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[SendGrid] Enviando email a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Email enviado exitosamente via SendGrid");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[SendGrid] Verificando conexión API...");
        return true;
    }
}
class SendGridConfigurador implements Interfaces.Configurador {
    private String apiKey;
    private String dominio;
    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros[0];
        this.dominio = parametros[1];
    }
    @Override
    public String obtenerConfiguracion() {
        return "SendGrid - API Key: " + apiKey + ", Dominio: " + dominio;
    }
}
class SendGridPlantilla implements Interfaces.Plantilla {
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
class SendGridFactory extends ManejoErrores {
    @Override
    public Interfaces.Notificador crearNotificador() {
        return new SendGridNotificador();
    }

    @Override
    public Interfaces.Configurador crearConfigurador() {
        return new SendGridConfigurador();
    }

    @Override
    public Interfaces.Plantilla crearPlantilla() {
        return new SendGridPlantilla();
    }

    @Override
    public Interfaces.NotificacionFactory obtenerAlternativa() {
        return new MailChimpFactory();
    }
}

//Para MailChimp
class MailChimpNotificador implements Interfaces.Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[MailChimp] Enviando email a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Email enviado exitosamente via MailChimp");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[MailChimp] Verificando conexión API...");
        return true;
    }
}
class MailChimpConfigurador implements Interfaces.Configurador {
    private String apiKey;
    private String dominio;
    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros[0];
        this.dominio = parametros[1];
    }
    @Override
    public String obtenerConfiguracion() {
        return "MailChimp - API Key: " + apiKey + ", Dominio: " + dominio;
    }
}
class MailChimpPlantilla implements Interfaces.Plantilla {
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
class MailChimpFactory extends ManejoErrores {
    @Override
    public Interfaces.Notificador crearNotificador() {
        return new MailChimpNotificador();
    }

    @Override
    public Interfaces.Configurador crearConfigurador() {
        return new MailChimpConfigurador();
    }

    @Override
    public Interfaces.Plantilla crearPlantilla() {
        return new MailChimpPlantilla();
    }

    @Override
    public Interfaces.NotificacionFactory obtenerAlternativa() {
        return new SendGridFactory();
    }
}



