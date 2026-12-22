package datos;
import java.util.ArrayList;
public class empleados {
private ArrayList<empleados> lista;
	
	public empleados() {
		lista = new ArrayList<empleados>();
			
	
		}
		
		public void agregar(empleados s) {
			lista.add(s);
		}
		
		public void eliminar(empleados s) {
			lista.remove(s);
		}
		public empleados devolver(int indice) {
			return lista.get(indice);
		}
		public int contar() {
			return lista.size();
		}
		public boolean contiene(empleados s) {
			return lista.contains(s);
		}
		public boolean estaVacia() {
			return lista.isEmpty();
		}
		public String toString() {
			String msg="";
			for(empleados s : lista) {
				msg += s.toString();
				msg += "\n";
			}
			return msg;
		}
		
		
		
	}

