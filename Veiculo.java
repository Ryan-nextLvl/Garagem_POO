public abstract class Veiculo {
    private String marca;
    private String modelo;
    private int velocidade; // km/h

    public Veiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidade = 0;
    }


    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(int velocidade) {
        if (velocidade >= 0) {
            this.velocidade = velocidade;
        } else {
            System.out.println("Velocidade não pode ser negativa.");
        }
    }

    // Métodos que serão sobrescritos / sobrecarregados nas filhas
    public void acelerar() {
        // será sobrescrito
    }

    public void frear() {
        // será sobrescrito
    }

    @Override
    public String toString() {
        return marca + " " + modelo + " - Velocidade: " + velocidade + " km/h";
    }
}