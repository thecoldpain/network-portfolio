package datos;
import java.util.Date;
public class cliente extends usuario {
private int idCliente;
private long cedula;
private String direccion;
private String telefono;

public cliente(){
	super();
}

public cliente(int idCliente, long cedula, String direccion, String telefono, int idusuario,String login ,String password,String email,Date fechaAlta,Date ultimoingreso,String nombre,String apellido) {
	super(idusuario, login, password, email, fechaAlta, ultimoingreso, nombre, apellido);
	this.setIdCliente(idCliente);
	this.setCedula(cedula);
	this.setDireccion(direccion);
	this.setTelefono(telefono);
}


public int getIdCliente() {
	return idCliente;
}

public void setIdCliente(int idCliente) {
	this.idCliente = idCliente;
}

public long getCedula() {
	return cedula;
}

public void setCedula(long cedula) {
	this.cedula = cedula;
}

public String getDireccion() {
	return direccion;
}

public void setDireccion(String direccion) {
	this.direccion = direccion;
}

public String getTelefono() {
	return telefono;
}

public void setTelefono(String telefono) {
	this.telefono = telefono;
}

public String toString() {
	return super.toString()+"ID de cliente : "+idCliente+"/n"+"Cedula de cliente: "+cedula+"/n"+"Direccion de cliente: "+direccion+"/n"+"Telefono de cliente: "+telefono;  
}
}
