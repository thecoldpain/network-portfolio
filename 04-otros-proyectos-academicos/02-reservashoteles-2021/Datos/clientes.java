package datos;
import java.util.ArrayList;
public class clientes {
private ArrayList<clientes> lista;
	
	public clientes() {
		lista = new ArrayList<clientes>();
			
	
		}
		
		public void agregar(clientes f) {
			lista.add(f);
		}
		
		public void eliminar(clientes f) {
			lista.remove(f);
		}
		public clientes devolver(int indice) {
			return lista.get(indice);
		}
		public int contar() {
			return lista.size();
		}
		public boolean contiene(clientes f) {
			return lista.contains(f);
		}
		public boolean estaVacia() {
			return lista.isEmpty();
		}
		public String toString() {
			String msg="";
			for(clientes f : lista) {
				msg += f.toString();
				msg += "\n";
			}
			return msg;
		}
		
		
		
	}