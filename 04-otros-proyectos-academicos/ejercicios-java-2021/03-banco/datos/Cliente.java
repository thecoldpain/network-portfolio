package datos;

public class Cliente {
	
	private int idCliente;
	private String nombre;
	private String direccion;
	private long telefono;
	
	public Cliente() {
	}
	public Cliente(int idcliente, String nom, String dir, long tel){

	this.setIdCliente(idcliente);
	this.setNombre(nom);
	this.setDireccion(dir);
	this.setTelefono(tel);
	}	
	
	public int getIdCliente() {
	return idCliente;
	}
		public void setIdCliente(int IdCliente) {
			this.idCliente=IdCliente;
		}
	      public String getNombre() {
	    	  return nombre;
	         }
			 public void setNombre(String Nombre){
				this.nombre=Nombre;
		    	}
				public String getDireccion() {
					return direccion;
					}
					public void setDireccion(String Direccion) {
						this.direccion=Direccion;
						}	
						 public long getTelefono() {
							 return telefono;
						   }
						 	public void setTelefono(long Telefono) {
						 		this.telefono=Telefono;
						 	   }
						 	 public String toString() {
									return "ID de cliente: "+idCliente+"/n"+"nombre de cliente: "+nombre+"/n"+"Direccion de cliente: "+direccion+"/n"+"Telefono del cliente: "+telefono;
											}
						 	
						 	 
						 	 
						 	 

	}