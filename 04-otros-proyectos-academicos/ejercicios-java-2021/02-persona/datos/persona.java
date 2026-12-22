package datos;

public class persona {
 public  int id;
public String nombre;	
 public persona(int id, String nombre) {
 this.setID(id);
 this.setNombre(nombre);
 }
	 public int getID() {
		 return id;
	 }
	 public void setID(int ID) {
	this.id=ID;
	 }
public String getNombre() {
return nombre;
 }

public void setNombre(String NOMBRE) {
this.nombre=NOMBRE;
}
public String toString () {
	return "id de persona:" + id + "nombre de persona:" + nombre;
}
}