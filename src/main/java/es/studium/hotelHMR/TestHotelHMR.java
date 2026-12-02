package es.studium.hotelHMR;

public class TestHotelHMR {

	public static void main(String[] args) {
		ClienteHMR c1 = new ClienteHMR("Hugo", "Mateos Romero", "hmr1@hotel.com", "11111111A", "clave123");
		ClienteHMR c2 = new ClienteHMR("Laura", "Gómez Ruiz", "laura.gomez@hotel.com", "22222222B", "clave456");
		ClienteHMR c3 = new ClienteHMR("Carlos", "Pérez López", "carlos.perez@hotel.com", "33333333C", "clave789");

		int id1 = ClientePersistenciaHMR.crearCliente(c1.getNombre(), c1.getApellidos(), c1.getEmail(), c1.getDni(), c1.getClave());
		int id2 = ClientePersistenciaHMR.crearCliente(c2.getNombre(), c2.getApellidos(), c2.getEmail(), c2.getDni(), c2.getClave());
		int id3 = ClientePersistenciaHMR.crearCliente(c3.getNombre(), c3.getApellidos(), c3.getEmail(), c3.getDni(), c3.getClave());

		c1.setIdCliente(id1);
		c2.setIdCliente(id2);
		c3.setIdCliente(id3);

		System.out.println("IDs creados: " + id1 + ", " + id2 + ", " + id3);
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);

		System.out.println("Email cliente 1: " + ClientePersistenciaHMR.leerCliente(id1, "email"));

		boolean actualizado = ClientePersistenciaHMR.actualizarCliente(id2, "email", "laura.nueva@hotel.com");
		System.out.println("Actualizado cliente 2: " + actualizado);
		System.out.println("Nuevo email cliente 2: " + ClientePersistenciaHMR.leerCliente(id2, "email"));

		boolean eliminado = ClientePersistenciaHMR.eliminarCliente(id3);
		System.out.println("Eliminado cliente 3: " + eliminado);
	}
}