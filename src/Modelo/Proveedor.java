package Modelo;

public class Proveedor {
    private Long id;
    private String cuit;
    private String nombre;
    private String telefono;
    private String direccion;
    private String RazonSocial;
    public Proveedor() {
   
    }
    public Proveedor(Long id, String nombre) {
    this.id = id;
    this.nombre = nombre;
}


    // Getters y setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCuit() {
        return cuit;
    }

    public void setCuit(String cuit) {
        this.cuit = cuit;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getRazonSocial() {
        return RazonSocial;
    }

    public void setRazonSocial(String razon) {
        this.RazonSocial = razon;
    }
    @Override
    public String toString() {
    return this.getNombre();
}
}

