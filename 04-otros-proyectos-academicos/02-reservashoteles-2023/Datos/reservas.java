package datos;

import java.util.ArrayList;

public class reservas {
	private ArrayList<reservas> lista;
	
	public reservas() {
		lista = new ArrayList<reservas>();
			
	
		}
		
		public void agregar(reservas r) {
			lista.add(r);
		}
		
		public void eliminar(reservas r) {
			lista.remove(r);
		}
		public reservas devolver(int indice) {
			return lista.get(indice);
		}
		public int contar() {
			return lista.size();
		}
		public boolean contiene(reservas r) {
			return lista.contains(r);
		}
		public boolean estaVacia() {
			return lista.isEmpty();
		}
		public String toString() {
			String msg="";
			for(reservas r : lista) {
				msg += r.toString();
				msg += "\n";
			}
			return msg;
		}
		
		
		
	}

