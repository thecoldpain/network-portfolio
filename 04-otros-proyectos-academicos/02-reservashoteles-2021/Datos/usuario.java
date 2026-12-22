package datos;
import java.util.Date;
public class usuario {
private int idusuario;
private String login;
private String password;
private String email;
private Date fechaAlta;
private Date ultimoAcceso;
private String nombre;
private String apellido;

public usuario() {
	super();
}

public usuario(int idusuario,String login ,String password,String email,Date fechaAlta,Date ultimoAcceso,String nombre,String apellido) {
this.setIdusuario(idusuario);
this.setLogin(login);
this.setPassword(password);
this.setEmail(email);
this.setFechaAlta(fechaAlta);
this.setUltimoAcceso(ultimoAcceso);
this.setNombre(nombre);
this.setApellido(apellido);
}

public int getIdusuario() {
	return idusuario;
}

public void setIdusuario(int idusuario) {
	this.idusuario = idusuario;
}

public String getLogin() {
	return login;
}

public void setLogin(String login) {
	this.login = login;
}

public String getPassword() {
	return password;
}

public void setPassword(String password) {
	this.password = password;
}

public String getEmail() {
	return email;
}

public void setEmail(String email) {
	this.email = email;
}

public Date getFechaAlta() {
	return fechaAlta;
}

public void setFechaAlta(Date fechaAlta) {
	this.fechaAlta = fechaAlta;
}

public Date getUltimoAcceso() {
	return ultimoAcceso;
}

public void setUltimoAcceso(Date ultimoAcceso) {
	this.ultimoAcceso = ultimoAcceso;
}

public String getNombre() {
	return nombre;
}

public void setNombre(String nombre) {
	this.nombre = nombre;
}

public String getApellido() {
	return apellido;
}

public void setApellido(String apellido) {
	this.apellido = apellido;
}
public String tostring() {
return "ID usuarios: "+idusuario+"/n"+"Login de usuario: "+login+"/n"+"Password de usuario: "+password+"/n"+"Email de usuario: "+email+"/n"+"Fecha de alta: "+fechaAlta+"/n"+"Ultimo acceso"+ultimoAcceso+"/n"+"Nombre de usuario: "+nombre+"/n"+"Apellido de usuario: "+apellido;
}
}