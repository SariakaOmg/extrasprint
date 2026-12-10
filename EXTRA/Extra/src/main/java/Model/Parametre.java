package main.java.Model;

public class Parametre {
    private double Tension;
    private double Temperature;
    private double Pousse;

    public Parametre(double tension, double temperature, double pousse) {
        Tension = tension;
        Temperature = temperature;
        Pousse = pousse;
    }

    public Parametre() {
    }

    public double getTension() {
        return Tension;
    }

    public void setTension(double tension) {
        Tension = tension;
    }

    public double getTemperature() {
        return Temperature;
    }

    public void setTemperature(double temperature) {
        Temperature = temperature;
    }

    public double getPousse() {
        return Pousse;
    }

    public void setPousse(double pousse) {
        Pousse = pousse;
    }
    
}