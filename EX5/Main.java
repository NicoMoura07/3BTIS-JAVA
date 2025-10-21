package EX5;

public class Main {
    public void modoAcelerar(){
        System.out.println("O veículo está a acelerar");
    }
    public static void main(String[] args) {

        V veiculo = new V();

        C carro = new C();
        carro.setMarca("BMW");
        carro.setModelo("X1");
        carro.setCilindro(2.4);
        carro.setPortas(4);
        carro.setDescapotavel(false);


        M moto = new M();
        moto.setMarca("Yamaha");
        moto.setModelo("MT-07");
        moto.setCilindro(2.5);

        System.out.println("Carro:");
        veiculo.mover();
        carro.modoAcelerar();
        veiculo.parado();
        System.out.println("Marca: " + carro.getMarca());
        System.out.println("Modelo: " + carro.getModelo());
        System.out.println("Cilindrada: " + carro.getCilindro());
        System.out.println("Descapotável: " + carro.isDescapotavel());

        System.out.println("\nMoto:");
        veiculo.mover();
        moto.modoAcelerar();
        veiculo.parado();
        System.out.println("Marca: " + moto.getMarca());
        System.out.println("Modelo: " + moto.getModelo());
        System.out.println("Cilindrada: " + moto.getCilindro());

    }
}