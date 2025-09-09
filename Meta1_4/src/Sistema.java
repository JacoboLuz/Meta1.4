class SistemaNotificaciones {
    private Interfaces.NotificacionFactory factory;
    private Interfaces.Notificador notificador;
    private Interfaces.Configurador configurador;
    private Interfaces.Plantilla plantilla;
    public SistemaNotificaciones(Interfaces.NotificacionFactory factory) {
        this.factory = factory;
    }
    public void inicializar() {
        this.notificador = factory.crearNotificador();
        this.configurador = factory.crearConfigurador();
        this.plantilla = factory.crearPlantilla();
    }
    public void configurarSistema(String[] parametros) {
        configurador.configurar(parametros);
        System.out.println("Configuración: " +
                configurador.obtenerConfiguracion());
    }
    public void enviarNotificacion(String destinatario, String mensaje) {
        try {
            if (notificador.verificarConexion()) {
                String mensajeFormateado = plantilla.aplicarPlantilla(mensaje);
                notificador.enviar(destinatario, mensajeFormateado);
            } else {
                System.out.println("Error: No hay conexión con el proveedor");
                cambiarProveedor(destinatario,mensaje);
            }
        }catch(Exception e) {
            System.out.println("Existió un error enviando la notificación.");
            cambiarProveedor(destinatario,mensaje);
        }
    }
    private void cambiarProveedor(String destinatario, String mensaje) {
        Interfaces.NotificacionFactory notificacionFactory = factory.obtenerAlternativa();
        if(notificacionFactory !=null){
            System.out.println("Cambiando proveedor...");
            this.factory=notificacionFactory;
            this.inicializar();
            this.enviarNotificacion(destinatario, mensaje);
        }else{
            System.out.println("No existen proveedores disponibles en este momento.");
        }
    }
    public void probarPlantilla(String mensaje) {
        plantilla.setEstilo("urgente");
        String resultado = plantilla.aplicarPlantilla(mensaje);
        System.out.println("Plantilla aplicada: " + resultado);
    }
    
}

