package Actividad4;

public class Main {
	public static void main(String[] args) {
	
	ClienteGuzman cliente1 = new ClienteGuzman("Julian", 48459397, "Guzman", 1123436798, "juligu82@gmail.com",
			"Lugano", 8, "pepe", 1234, 'M', "VISA", 61272633, "black", 35.000, 15.000);
	
	System.out.println("-----------------------");

	cliente1.setNombre("Julian");
	cliente1.setdeudaTarjeta(cliente1.getdeudaTarjeta() + 5000);
	cliente1.setsaldoEnCuenta(cliente1.getsaldoEnCuenta() * 1.10);
	cliente1.setsaldoEnCuenta(cliente1.getsaldoEnCuenta() - cliente1.getdeudaTarjeta());

cliente1.MostrarDatos();

}
	
}
