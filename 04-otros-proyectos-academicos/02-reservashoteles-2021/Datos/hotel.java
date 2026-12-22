package datos;

public class hotel {
private int idHotel;
private String nombre;
private String direccion;
private String ciudad;
private String pais;
private int telefono;

public hotel (int idHotel, String nombre, String direccion, String ciudad, String pais,int telefono) {
this.setIDHotel(idHotel);
this.setNombre(nombre);
this.setDireccion(direccion);
this.setCiudad(ciudad);
this.setPais(pais);
this.setTelefono(telefono);
}
public int getIdHotel() {
	return idHotel;
}
public void setIDHotel(int IDHotel) {
	this.idHotel=IDHotel;
}
	public void setNombre(String Nombre) {	
	this.nombre=Nombre;
	}
	public void setDireccion(String Direccion) {
	this.direccion=Direccion;
	}
	public void setCiudad(String Ciudad) {
	this.ciudad=Ciudad;
	}
	public void setPais(String Pais){
	this.pais=Pais;
	}
	public void setTelefono(int Telefono){
	this.telefono=Telefono;
	}
public String toString() {
	return super.toString()+"ID de hotel: "+idHotel+"/n"+"Nombre de hotel: "+nombre+"/n"+"Direccion del hotel"+direccion+"/n"+"Ciudad del hotel: "+ciudad+"/n"+"Pais del hotel: "+pais+"/n"+"Telefono del hotel: "+telefono;	
}




}
