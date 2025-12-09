package duoc.puertogames.model;

    public class Direccion {
        private String calle;
        private String numero;
        private String ciudad;
        private String region;
        private String codigoPostal;


        public Direccion(String calle, String numero, String ciudad, String region, String codigoPostal) {
            this.calle = calle;
            this.numero = numero;
            this.ciudad = ciudad;
            this.region = region;
            this.codigoPostal = codigoPostal;
        }


        public String getCalle() { return calle; }
        public void setCalle(String calle) { this.calle = calle; }

        public String getNumero() { return numero; }
        public void setNumero(String numero) { this.numero = numero; }

        public String getCiudad() { return ciudad; }
        public void setCiudad(String ciudad) { this.ciudad = ciudad; }

        public String getRegion() { return region; }
        public void setRegion(String region) { this.region = region; }

        public String getCodigoPostal() { return codigoPostal; }
        public void setCodigoPostal(String codigoPostal) { this.codigoPostal = codigoPostal; }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(calle);
            if (numero != null && !numero.isEmpty()) sb.append(" ").append(numero);
            if (ciudad != null && !ciudad.isEmpty()) sb.append(", ").append(ciudad);
            if (region != null && !region.isEmpty()) sb.append(" (" + region + ")");
            if (codigoPostal != null && !codigoPostal.isEmpty()) sb.append(" - CP: ").append(codigoPostal);
            return sb.toString();
        }
    }

