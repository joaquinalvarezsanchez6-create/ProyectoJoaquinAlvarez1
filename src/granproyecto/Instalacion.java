package granproyecto;

public class Instalacion {

    private String nomInst;
    private String tipInst;
    private double precioH;
    private boolean disp;
    private int numInst;
    private boolean cambiarDisp;
    private int hora;
    private double precioTotal;
    private double iva = 0.21;
    private double precioIVA;

    public String getNomInst() {
        return this.nomInst;
    }

    public String getTipInst() {
        return this.tipInst;
    }

    public double getPrecioH() {
        return this.precioH;
    }

    public boolean getDisp() {
        return this.disp;
    }

    public void setNomInst(String nomInst2) {
        if (nomInst2 != null && !nomInst2.trim().isEmpty()) {
            this.nomInst = nomInst2;
            System.out.println("Nombre instalacion: " + this.nomInst);
        } else {
            System.out.println("Error");
        }
    }
    public void setTipInst(String tipInst2) {
        if (tipInst2 != null && !tipInst2.trim().isEmpty()) {
            this.tipInst = tipInst2;
            System.out.println("Tipo instalacion: " + this.tipInst);
        } else {
            System.out.println("Error");
        }
    }
    public void setPrecioH(String precioH2) {
        if (precioH != null && !precioH2.trim().isEmpty()) {
            this.precioH = precioH2;
            System.out.println("Precio por hora: " + this.precioH);
        } else {
            System.out.println("Error");
        }
    }
    public void setDisp(String disp2) {
        if (disp2 != null && !disp2.trim().isEmpty()) {
            this.disp = disp2;
            System.out.println("Tipo instalacion: " + this.disp);
        } else {
            System.out.println("Error");
        }
    }

    public Instalacion(String nomInst, String tipInst, double precioH, boolean disp) {

        this.nomInst = nomInst;
        this.tipInst = tipInst;

        if (precioH >= 0) {
            this.precioH = precioH;
        } else {
            System.out.println("No se puede pagar por horas negativas");
            this.precioH = 0;
        }

        if (disp = true) {
            this.disp = disp;
        } else {
            System.out.println("Ya estás tardando en hacerlo");
            this.disp = disp;
        }

        numInst++;

        System.out.println("Precio final:\nPrecio por hora = " + precioH);
        precioTotal = precioH * hora;
        System.out.println("El precio sin IVA es " + precioTotal + " €");
        double ivaEnt = iva * 10;
        System.out.println("La constante del IVA es del " + ivaEnt + "%");
        precioIVA = precioTotal + (precioTotal * iva);
        System.out.println("El precio con IVA es " + precioTotal + " €");

    }

}
