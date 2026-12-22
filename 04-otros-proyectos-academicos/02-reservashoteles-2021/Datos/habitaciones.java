package datos;
import java.util.ArrayList;
public class habitaciones {
private ArrayList<habitaciones> lista;
	
	public habitaciones() {
		lista = new ArrayList<habitaciones>();
			
	
		}
		
		public void agregar(habitaciones t) {
			lista.add(t);
		}
		
		public void eliminar(habitaciones t) {
			lista.remove(t);
		}
		public habitaciones devolver(int indice) {
			return lista.get(indice);
		}
		public int contar() {
			return lista.size();
		}
		public boolean contiene(habitaciones t) {
			return lista.contains(t);
		}
		public boolean estaVacia() {
			return lista.isEmpty();
		}
		public String toString() {
			String msg="";
			for(habitaciones t : lista) {
				msg += t.toString();
				msg += "\n";
			}
			return msg;
		}
}
