package duoc.puertogames.model;

    public class Cliente {
        private String nombre;
        private String correo;
        private String telefono;
        private String direccion;


        public Cliente(String nombre, String correo, String telefono, String direccion) {
            this.nombre = nombre;
            this.correo = correo;
            this.telefono = telefono;
            this.direccion = direccion;
        }


        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }

        public String getCorreo() { return correo; }
        public void setCorreo(String correo) { this.correo = correo; }

        public String getTelefono() { return telefono; }
        public void setTelefono(String telefono) { this.telefono = telefono; }

        public String getDireccion() { return direccion; }
        public void setDireccion(String direccion) { this.direccion = direccion; }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("Cliente: ").append(nombre).append(System.lineSeparator());
            sb.append("Correo: ").append(correo).append(System.lineSeparator());
            sb.append("Teléfono: ").append(telefono).append(System.lineSeparator());
            sb.append("Dirección: ").append(direccion != null ? direccion.toString() : "No registrada");
            return sb.toString();
        }
    }

