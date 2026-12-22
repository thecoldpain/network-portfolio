package datos;
public class habitacion extends hotel {
private int numero;
private int capacidad;
private	int precio;

public 	habitacion (int idHotel, String nombre, String direccion, String ciudad, String pais,int telefono, int numero,int capacidad,int precio) {
super(idHotel,nombre,direccion,ciudad,pais,telefono);
this.setCapacidad(capacidad);
this.setNumero(numero);
this.setPrecio(precio);
}


public int getNumero() {
	return numero;
}
public void setNumero(int Numero) {
	this.numero=Numero;
}
public int getCapacidad() {
	return capacidad;
}
public void setCapacidad(int Capacidad) {
	this.capacidad=Capacidad;
}
public int getPrecio() {
	return precio;
}
public void setPrecio(int Precio){
	this.precio=Precio;
}
public String toString() {
return super.toString()+"Numero de habitación: "+numero+"/n"+"Capacidad: "+capacidad+"/n"+"Precio: "+precio;
}

}