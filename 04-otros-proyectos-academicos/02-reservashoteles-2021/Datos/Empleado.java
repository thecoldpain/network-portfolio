package datos;
import java.util.Date;
public class empleado extends usuario {
private int idEmpleado;
private int sueldoBase;
private int comision;
public empleado() {
super();
}
public empleado (int idEmpleado, int sueldoBase, int comision,int idusuario,String login ,String password,String email,Date fechaAlta,Date ultimoAcceso,String nombre,String apellido) {
	super(idusuario, login, password, email, fechaAlta, ultimoAcceso, nombre, apellido);
this.setidEmpleado(idEmpleado);
this.setsueldoBase(sueldoBase);
this.setcomision(comision);
}
public int getIDEmpleado() {
return idEmpleado;
}
public void setidEmpleado(int IDEmpleado) {
	this.idEmpleado=IDEmpleado;
}
public int getSueldoBase() {
	return sueldoBase;
}
public void setsueldoBase(int SueldoBase) {
this.sueldoBase=SueldoBase;
}
public int getcomision() {
	return comision;
}
public void setcomision(int Comision) {
	this.comision=Comision;
}
public String toString() {
return super.toString()+"ID de Empleado: "+idEmpleado+"/n"+"Sueldo Base :"+sueldoBase+"/n"+"Comision de empleado: "+comision;
}
}