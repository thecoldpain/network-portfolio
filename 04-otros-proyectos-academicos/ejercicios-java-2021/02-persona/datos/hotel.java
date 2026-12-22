package datos;

public class hotel {
private int id_HOTEL;
private String nombre;
private empleado Empleado;
	public hotel( String nombre , empleado Empleado, int id_HOTEL) {
		this.setEMPLEADO(Empleado);
this.setIDHOTEL(id_HOTEL);
	this.setName(nombre);
	}

	public empleado getEMPLEADO() {
		return Empleado;
	}

public void setEMPLEADO(empleado Empleado) {
this.Empleado=Empleado;
}

public int getIdHotel() {
	return id_HOTEL;
}
public void setIDHOTEL(int id) {
this.setIDHOTEL(id);
}

public String getName() {
return nombre;
}

public void setName(String Nombre) {
this.nombre=Nombre;
}

public String toString() {
	return "id:"+id_HOTEL+"nombre:"+nombre+"administrador:"+Empleado;
}

}