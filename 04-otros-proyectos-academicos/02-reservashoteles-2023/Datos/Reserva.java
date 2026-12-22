package datos;

public class reserva {
private int numero;
	private int fechaInicio;
	private int fechaFin;
	private int precio;
	
	public reserva (int numero, int fechaInicio, int fechaFin, int precio) {
	this.setnumero(numero);
		this.setfechaInicio(fechaInicio);
	this.setfechaFin(fechaFin);;
	this.setprecio(precio);
	}
public int getnumero() {
	return numero;
}
public void setnumero(int Numero) {
	this.numero=Numero;
}
	public int getfechaInicio() {
		return fechaInicio;
	}
	public void setfechaInicio(int FechaInicio) {
		this.fechaInicio=FechaInicio;
	}
	public int getfechaFin() {
	return fechaFin;
	}
public void setfechaFin(int FechaFin) {
	this.fechaFin=FechaFin;
}
public int getprecio() {
	return precio;
}
public void setprecio(int Precio) {
this.precio=Precio;
}
public String toString () {
return super.toString()+"Numero de reserva: "+numero+"/n"+"Fecha de inicio: "+fechaInicio+"/n"+"Fecha de fin :"+fechaFin+"/n"+"Precio: "+precio+"/n"; 
}
}