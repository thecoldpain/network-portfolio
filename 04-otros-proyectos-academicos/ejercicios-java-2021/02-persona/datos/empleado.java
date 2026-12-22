package datos;

public class empleado extends persona{
private float sueldo;

	public empleado(int id, String nombre, float sueldo) {
		super(id,nombre);
	}

	public void setSueldo(float SUELDO) {
this.sueldo=SUELDO;
	}
public float getSUELDO() {
	return sueldo;
}
	
public String toString() {
	return "sueldo empleado: " +sueldo;
}
	
}
