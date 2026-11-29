package es.studium;


/** Clase principal: prueba las operaciones CRUD y muestra los resultados */
public class TestHotelGMR {

    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println(" PRUEBA DE PERSISTENCIA - HOTEL GMR");
        System.out.println("============================================\n");

        // El sufijo evita que los datos de prueba choquen al ejecutar varias veces
        String sufijo = String.valueOf(System.currentTimeMillis());

        // Uno de los tres clientes utiliza el nombre y apellidos de la alumna.
        ClienteGMR[] clientes = {
                new ClienteGMR(0, "Gabriela", "Mejías Ruiz", "gabriela." + sufijo + "@example.com",
                        "00000000T", "claveDemo01"),
                new ClienteGMR(0, "Lucia", "Martin", "lucia." + sufijo + "@example.com",
                        "00000001R", "claveDemo02"),
                new ClienteGMR(0, "Daniel", "Torres", "daniel." + sufijo + "@example.com",
                        "00000002W", "claveDemo03")
        };

        // CREATE: inserta los tres clientes y guarda los ID autogenerados en los POJO
        System.out.println("1) CREAR TRES CLIENTES");
        for (ClienteGMR cliente : clientes) {
            int id = ClientePersistenciaGMR.crearCliente(
                    cliente.getNombre(), cliente.getApellidos(), cliente.getEmail(),
                    cliente.getDni(), cliente.getClave());
            cliente.setIdCliente(id);
            if (id > 0) {
                System.out.println("Cliente creado con ID " + id + ": " + cliente);
            } else {
                System.out.println("No se pudo crear el cliente " + cliente.getNombre() + ".");
                System.out.println("Comprueba que MySQL está iniciado y que has importado hotelGMR.sql.");
                return;
            }
        }

        // READ: consulta los datos guardados, usando leerCliente para cada campo
        System.out.println("\n2) LEER LOS TRES CLIENTES DESDE MYSQL");
        for (ClienteGMR cliente : clientes) {
            mostrarCliente(cliente.getIdCliente());
        }

        // UPDATE: cambia el email del segundo cliente y vuelve a leerlo.
        System.out.println("\n3) ACTUALIZAR EL EMAIL DEL SEGUNDO CLIENTE");
        String emailNuevo = "lucia.actualizada." + sufijo + "@example.com";
        boolean actualizado = ClientePersistenciaGMR.actualizarCliente(
                clientes[1].getIdCliente(), "email", emailNuevo);
        System.out.println("Actualización realizada: " + actualizado);
        System.out.println("Email recuperado de MySQL: "
                + ClientePersistenciaGMR.leerCliente(clientes[1].getIdCliente(), "email"));

        // DELETE: se crea un registro temporal y se elimina para probar el método,
        // manteniendo los tres clientes principales guardados en la base de datos
        System.out.println("\n4) PROBAR ELIMINAR CLIENTE");
        int idTemporal = ClientePersistenciaGMR.crearCliente(
                "Cliente", "Temporal", "temporal." + sufijo + "@example.com",
                "00000003A", "claveTemporal");

        if (idTemporal > 0) {
            boolean eliminado = ClientePersistenciaGMR.eliminarCliente(idTemporal);
            System.out.println("Cliente temporal eliminado: " + eliminado);
            System.out.println("Comprobación (debe ser null): "
                    + ClientePersistenciaGMR.leerCliente(idTemporal, "nombre"));
        } else {
            System.out.println("No se pudo crear el cliente temporal para probar el borrado.");
        }

        System.out.println("\n5) ESTADO FINAL: LOS TRES CLIENTES PRINCIPALES SIGUEN GUARDADOS");
        for (ClienteGMR cliente : clientes) {
            mostrarCliente(cliente.getIdCliente());
        }

        System.out.println("\nPrueba CRUD finalizada.");
    }

    /** Imprime los datos recuperados mediante leerCliente */
    private static void mostrarCliente(int idCliente) {
        String nombre = ClientePersistenciaGMR.leerCliente(idCliente, "nombre");
        String apellidos = ClientePersistenciaGMR.leerCliente(idCliente, "apellidos");
        String email = ClientePersistenciaGMR.leerCliente(idCliente, "email");
        String dni = ClientePersistenciaGMR.leerCliente(idCliente, "dni");

        if (nombre == null) {
            System.out.println("No existe el cliente con ID " + idCliente);
            return;
        }

        System.out.println("ID: " + idCliente
                + " | Nombre: " + nombre
                + " | Apellidos: " + apellidos
                + " | Email: " + email
                + " | DNI: " + dni);
    }
}
