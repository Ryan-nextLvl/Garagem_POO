// Carro.java
public class Carro extends Veiculo {

    // Construtor sobrecarregado: apenas marca e modelo (velocidade = 0)
    public Carro(String marca, String modelo) {
        super(marca, modelo);
    }

    // Construtor sobrecarregado: marca, modelo e velocidade inicial
    public Carro(String marca, String modelo, int velocidadeInicial) {
        super(marca, modelo);
        setVelocidade(velocidadeInicial);
    }

    // Sobrecarga do método acelerar (sem parâmetros: +10 km/h)
    @Override
    public void acelerar() {
        int novaVel = getVelocidade() + 10;
        setVelocidade(novaVel);
        System.out.println(getMarca() + " " + getModelo() + " acelerou +10 km/h. Velocidade atual: " + getVelocidade());
    }

    // Sobrecarga: acelerar com incremento específico
    public void acelerar(int incremento) {
        int novaVel = getVelocidade() + incremento;
        setVelocidade(novaVel);
        System.out.println(getMarca() + " " + getModelo() + " acelerou +" + incremento + " km/h. Velocidade atual: " + getVelocidade());
    }

    // Sobrecarga do método frear (sem parâmetros: -10 km/h)
    @Override
    public void frear() {
        int novaVel = getVelocidade() - 10;
        if (novaVel < 0) novaVel = 0;
        setVelocidade(novaVel);
        System.out.println(getMarca() + " " + getModelo() + " freou -10 km/h. Velocidade atual: " + getVelocidade());
    }

    // Sobrecarga: frear com decremento específico
    public void frear(int decremento) {
        int novaVel = getVelocidade() - decremento;
        if (novaVel < 0) novaVel = 0;
        setVelocidade(novaVel);
        System.out.println(getMarca() + " " + getModelo() + " freou -" + decremento + " km/h. Velocidade atual: " + getVelocidade());
    }

    // Sobrescrita do toString (exigido no enunciado)
    @Override
    public String toString() {
        return "Carro: " + getMarca() + " " + getModelo() + " - Velocidade: " + getVelocidade() + " km/h";
    }
}