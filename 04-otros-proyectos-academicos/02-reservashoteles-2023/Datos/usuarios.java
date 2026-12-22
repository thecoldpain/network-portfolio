package datos;
import java.util.ArrayList;
public class usuarios{
	private ArrayList<usuarios> lista;
	
	public usuarios() {
		lista = new ArrayList<usuarios>();
			
	
		}
		
		public void agregar(usuarios u) {
			lista.add(u);
		}
		
		public void eliminar(usuarios u) {
			lista.remove(u);
		}
		public usuarios devolver(int indice) {
			return lista.get(indice);
		}
		public int contar() {
			return lista.size();
		}
		public boolean contiene(usuarios u) {
			return lista.contains(u);
		}
		public boolean estaVacia() {
			return lista.isEmpty();
		}
		public String toString() {
			String msg="";
			for(usuarios p : lista) {
				msg += p.toString();
				msg += "\n";
			}
			return msg;
		}
		
		
		
	}