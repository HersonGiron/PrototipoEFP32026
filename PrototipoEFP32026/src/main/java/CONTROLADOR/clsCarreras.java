package CONTROLADOR;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author giron
 */
public class clsCarreras {
    int idCarrera;
    String nombreCarrera;
    String idFacultad;
    String estatus;

    public clsCarreras(int idCarrera, String nombreCarrera, String idFacultad, String estatus) {
        this.idCarrera = idCarrera;
        this.nombreCarrera = nombreCarrera;
        this.idFacultad = idFacultad;
        this.estatus = estatus;
    }

    public clsCarreras(){
        
    }
    public int getIdCarrera() {
        return idCarrera;
    }

    public void setIdCarrera(int idCarrera) {
        this.idCarrera = idCarrera;
    }

    public String getNombreCarrera() {
        return nombreCarrera;
    }

    public void setNombreCarrera(String nombreCarrera) {
        this.nombreCarrera = nombreCarrera;
    }

    public String getIdFacultad() {
        return idFacultad;
    }

    public void setIdFacultad(String idFacultad) {
        this.idFacultad = idFacultad;
    }

    public String getEstatus() {
        return estatus;
    }

    public void setEstatus(String estatus) {
        this.estatus = estatus;
    }

    @Override
    public String toString() {
        return "clsCarreras{" + "idCarrera=" + idCarrera + ", nombreCarrera=" + nombreCarrera + ", idFacultad=" + idFacultad + ", estatus=" + estatus + '}';
    }
    
}
