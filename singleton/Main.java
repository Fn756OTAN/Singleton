public class Main {
    public static void main(String[] args){
        Version version = Version.getInstance();
        UsuarioServivio usuarioServicio = new UsuarioServivio(version);
        CarritoDeComprasServicio  carritoDeComprasServicio = new CarritoDeComprasServicio(version);
    }
}
 