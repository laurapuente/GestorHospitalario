package hospital;

public class Paciente {
	
	//Los atributos de una clase se inicializan automáticamente con valores por defecto,
	//en cambio a las variables locales de un método hay que asignarles un valor antes de utilizarlas
	private String nombre;
	private int edad;
	private final int idPaciente; //impide reasignar el atributo una vez inicializado, ya que el id no cambia
	private boolean ingresado;
	private static int numTotalPacientes = 0; //La variable pertenece a la clase y es compartida por sus objetos
	
	public Paciente(String nombre,int edad,int idPaciente,boolean ingresado) {
		
		// this hace referencia al objeto (paciente) que estamos creando.
	    // Guardamos los valores recibidos como parámetros
	    // en los atributos de dicho objeto.
		this.nombre = nombre; 
		this.edad = edad;     
		this.idPaciente = idPaciente;
		this.ingresado = ingresado;
		
		numTotalPacientes ++;
	}
	
	//Como hemos declarado nuestros atributos como private, 
	//no podemos acceder directamente a ellos desde otra clase
	//necesitamos un método público que nos devuelva su valor: un getter
	//GETTERS
	public String getNombre() {
		return nombre;
	}
	public int getEdad() {
		return edad;
	}
	public int getIdPaciente() {
		return idPaciente;
	}
	public boolean isIngresado() {
		return ingresado;
	}
	public static int getNumeroTotalPacientes() { //para consultar el contador no necesitamos ningún objeto, si no llamar a la clase
	    return numTotalPacientes;
	}
	//SETTERS
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public void setIngresado(boolean ingresado) {
		this.ingresado = ingresado;
	}

}
