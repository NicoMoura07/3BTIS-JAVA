package EX5;

public class V extends Estado{
    private String marca;
    private String modelo;
    private double clindro;

    public String getMarca() {
        return marca;
    }
    public String getModelo() {
        return modelo;
    }
    public double getCilindro() {
        return clindro;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public void setCilindro(double cilindro) {
        this.clindro = cilindro;
    }

    public void modoAcelerar(){
        System.out.println("O veículo está a acelerar");
    }

    @Override
    public void mover(){
        System.out.println("Veículo a andar.");
    }
    @Override
    public void parado(){
        System.out.println("Veículo parado.");
    }
}
