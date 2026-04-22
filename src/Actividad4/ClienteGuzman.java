package Actividad4;

public class ClienteGuzman {

	public ClienteGuzman() {

	}

	String Nombre;
	int dni;
	String Apellido;

	int telefono;
	String mail;
	String direccion;
	int localidad;
	String codigoPostal;

	int claveSeguridad;

	char categoria;

	String tipoTarjeta;
	int numeroTarjeta;

	String Billetera;

	double saldoEnCuenta;
	double deudaTarjeta;
    int mostrarDatos;
	public ClienteGuzman(String nombre, int dni, String apellido, int telefono, String mail, String direccion,
			int localidad, String codigoPostal, int claveSeguridad, char categoria, String tipoTarjeta,
			int numeroTarjeta, String billetera, double saldoEnCuenta, double deudaTarjeta) {
		super();
		this.Nombre = nombre;
		this.dni = dni;
		this.Apellido = apellido;
		this.telefono = telefono;
		this.mail = mail;
		this.direccion = direccion;
		this.localidad = localidad;
		this.codigoPostal = codigoPostal;
		this.claveSeguridad = claveSeguridad;
		this.categoria = categoria;
		this.tipoTarjeta = tipoTarjeta;
		this.numeroTarjeta = numeroTarjeta;
		this.Billetera = billetera;
		this.saldoEnCuenta = saldoEnCuenta;
		this.deudaTarjeta = deudaTarjeta;
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String Nombre) {
		this.Nombre = Nombre;
	}
  
	public int getdni() {
		return dni;
	}

	public void setdni(int dni) {
		this.dni = dni;
	}

	public String getApellido() {
		return Apellido;
	}

	public void setApellido(String Apellido) {
		this.Apellido = Apellido;
	}

	public int gettelefono() {
		return telefono;
	}

	public void settelefono(int telefono) {
		this.telefono = telefono;
	}

	public String getmail() {
		return mail;
	}

	public void setmail(String mail) {
		this.mail = mail;
	}

	public String getdireccion() {
		return direccion;
	}

	public void setdireccion(String direccion) {
		this.direccion = direccion;
	}

	public int getlocalidad() {
		return localidad;
	}

	public void setlocalidad(int localidad) {
		this.localidad = localidad;
	}

	public String getcodigoPostal() {
		return codigoPostal;
	}

	public void setcodigoPostal(String codigoPostal) {
		this.codigoPostal = codigoPostal;
	}

	public int getclaveSeguridad() {
		return claveSeguridad;
	}

	public void setclaveSeguridad(int claveSeguridad) {
		this.claveSeguridad = claveSeguridad;
	}

	public char getcategoria() {
		return categoria;
	}

	public void setcategoria(char categoria) {
		this.categoria = categoria;
	}

	public String gettipoTarjeta() {
		return tipoTarjeta;
	}

	public void settipoTarjeta(String tipoTarjeta) {
		this.tipoTarjeta = tipoTarjeta;
	}

	public String getBilletera() {
		return Billetera;
	}

	public void setBilletera(String Billetera) {
		this.Billetera = Billetera;
	}

	public double getsaldoEnCuenta() {
		return saldoEnCuenta;
	}

	public void setsaldoEnCuenta(Double saldoEnCuenta) {
		this.saldoEnCuenta = saldoEnCuenta;
	}

	public double getdeudaTarjeta() {
		return deudaTarjeta;

	}

	public void setdeudaTarjeta(Double deudaTarjeta) {
		this.deudaTarjeta = deudaTarjeta;

	}

	



	public String toString() {
		return "ClienteGuzman [Nombre=" + Nombre + ", dni=" + dni + ", Apellido=" + Apellido + ", telefono=" + telefono
				+ ", mail=" + mail + ", direccion=" + direccion + ", localidad=" + localidad + ", codigoPostal="
				+ codigoPostal + ", claveSeguridad=" + claveSeguridad + ", categoria=" + categoria + ", tipoTarjeta="
				+ tipoTarjeta + ", numeroTarjeta=" + numeroTarjeta + ", Billetera=" + Billetera + ", saldoEnCuenta="
				+ saldoEnCuenta + ", deudaTarjeta=" + deudaTarjeta + ", mostrarDatos=" + mostrarDatos + "]";
	}

	public void MostrarDatos() {
		System.out.println(toString());
	}
	
	
}
