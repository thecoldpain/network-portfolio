package datos;

public class Cuenta extends Cliente{
  private int idCuenta;
  private Cliente titular;
  private String tipo;
	private String moneda;
	private float saldo;
    
	public Cuenta() {
	super();
}
	public Cuenta(int idcuenta, Cliente cte, String Tipo, String mon, float sdo,int idcliente, String nom, String dir, long tel) {
		super(idcliente,nom,dir,tel );
		this.setIdCuenta(idcuenta);
		this.setTitular(cte);
		this.setTipo(Tipo);
		this.setmoneda(mon);
		this.saldo=sdo;
	}
	
	 public int getIdCuenta() {
	return idCuenta;
	 }
	 public void setIdCuenta(int IdCuenta) {
		 this.idCuenta=IdCuenta;
	 	}
	 		public Cliente getTitular() {
	 			return titular;		
	 		}
	 			public void setTitular(Cliente titular) {
	 				this.titular=titular;
	 			}
	 				public String getTipo() {
	 					return tipo;
	 				}
	 					public void setTipo(String Tipo) {
	 			        this.tipo=Tipo; 
	 					}
	 						public String getmoneda() {
	 							return moneda;
	 						}
	 						public void setmoneda(String moneda) {
	 						this.moneda=moneda;
	 						}
	 							public float getSaldo() {
	 								return saldo;
	 							}
	 								public void setSaldo(float Saldo) {
	 									this.saldo=Saldo;
	 								}
                                    public String toString() {
                                    	return "ID de cuenta: "+idCuenta+"/n"+"Titular de la cuenta: "+titular+"/n"+"Tipo de cuenta: "+tipo+"/n"+"Moneda: "+moneda+"Saldo de la cuenta: "+saldo+"/n";
                                    }
}