package granproyecto;

public class Instalacion {

    public String nomInst;
    public String tipInst;
    public double precioH;
    public boolean disp;
    private int numInst;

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

    }
    
    public String NomInst(String nomInst) {
        return this.nomInst;
    }

    public String TipInst(String tipInst) {
        return this.tipInst;
    }

    public double PrecioH(double precioH) {
        return this.precioH;
    }

    public boolean Disp(boolean disp) {
        return this.disp;
    }

}
