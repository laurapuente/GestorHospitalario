package hospital;

public class Main {

	public static void main(String[] args) {
		Paciente p1 = new Paciente("Ana", 25, 1001, true);
		Paciente p2 = new Paciente("Carlos", 42, 1002, false);

		System.out.println(p1.getNombre());
		System.out.println(p1.getEdad());

		p1.setEdad(26);
		System.out.println(p1.getEdad());

		System.out.println(Paciente.getNumeroTotalPacientes());
	}

}
