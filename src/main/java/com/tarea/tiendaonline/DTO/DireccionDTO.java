package com.tarea.tiendaonline.DTO;

public class DireccionDTO {

    private Long id;
    private String calle;
    private String ciudad;
    private String pais;
    private String zip;

    public DireccionDTO() {}

    public DireccionDTO(Long id, String calle, String ciudad, String pais, String zip) {
        this.id = id;
        this.calle = calle;
        this.ciudad = ciudad;
        this.pais = pais;
        this.zip = zip;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getZip() {
        return zip;
    }

    public void setZip(String zip) {
        this.zip = zip;
    }
}