public class Version {
    private final int major;

    private final int minor;

    private final int revision;

    private static final Version instance = new Version();

    private Version(){
        this.major = 1;
        this.minor = 0;
        this.revision = 0;
    }


    public synchronized  static Version getInstance() {
        return instance;
    }
    @Override
    public String toString() { return major + "." + minor + "." + revision;}
}
/*Esta es la clase singleton que esta siendo instaciada una vez y la 
puedo seguir usando sin necesisdad de volverla a instaciar tambien usando un if de la siguiente puedo comprobar si la instacia y solo creearla si no existe

if(Instance == null) {
instance = new Version()}
es bastante reconmendable utilizar la parlabra clave synchronized para que no halla ningun tipo de problema a la hora crear nuestra clase si utilizamos multiples hilos
acabe aclarar que otra que interesante que tiene es que al momento de cambiar de version esta se actualizara para las "instancias es la que este"*/  