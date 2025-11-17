/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examen;

import java.util.Calendar;
import java.util.Date;

/**
 *
 * @author elanz
 */
public class Ciudad {
    
    String ciudad;
    Date fecha;
    String estacion;
    double temMIN;
    double temMAX;
    double TemMedia;

    public Ciudad(String ciudad, Date fecha, String estacion) {
        this.ciudad = ciudad;
        this.fecha = fecha;
        this.estacion = estacion;
        this.temMIN = 0;
        this.temMAX = 0;
        this.TemMedia = 0;
    }

    public void setTemMIN(double temMIN) {
        this.temMIN = temMIN;
    }

    public void setTemMAX(double temMAX) {
        this.temMAX = temMAX;
    }
    

    public String getCiudad() {
        return ciudad;
    }

    public Date getFecha() {
        return fecha;
    }

    public String getEstacion() {
        return estacion;
    }

    public double getTemMIN() {
        return temMIN;
    }

    public double getTemMAX() {
        return temMAX;
    }

    public double getTemMedia() {
        return TemMedia;
    }

    public void setTemMedia(double min, double mas) {
        this.TemMedia = (min + mas)/2;
    }
    
    
    
    
    
    
    
    
}
