package EX5;

public class C extends V {
    private int portas;
    private boolean descapotavel;

    public int getPortas() {
        return portas;
    }
    public boolean isDescapotavel() {
        return descapotavel;
    }

    public void setPortas(int portas) {
        this.portas = portas;
    }
    public void setDescapotavel(boolean descapotavel) {
        this.descapotavel = descapotavel;
    }

    @Override
    public void modoAcelerar(){
        System.out.println("O carro acelera suavemente com o pedal.");
    }
}
