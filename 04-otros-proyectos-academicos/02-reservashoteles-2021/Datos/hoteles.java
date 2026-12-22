package datos;
import java.util.ArrayList;
public class hoteles {

private ArrayList<hoteles> lista;
	
	public hoteles() {
		lista = new ArrayList<hoteles>();
			
	
		}
		
		public void agregar(hoteles i) {
			lista.add(i);
		}
		
		public void eliminar(hoteles i) {
			lista.remove(i);
		}
		public hoteles devolver(int indice) {
			return lista.get(indice);
		}
		public int contar() {
			return lista.size();
		}
		public boolean contiene(hoteles i) {
			return lista.contains(i);
		}
		public boolean estaVacia() {
			return lista.isEmpty();
		}
		public String toString() {
			String msg="";
			for(hoteles i : lista) {
				msg += i.toString();
				msg += "\n";
			}
			return msg;
		}
}
