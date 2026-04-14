// Garagem.java
public class Garagem {
    private Carro[] vagas;
    private int contador;
    private static final int TAMANHO_MAXIMO = 5; // tamanho fixo

    public Garagem() {
        vagas = new Carro[TAMANHO_MAXIMO];
        contador = 0;
    }

    // Método para estacionar um carro
    public boolean estacionar(Carro carro) {
        if (contador < TAMANHO_MAXIMO) {
            vagas[contador] = carro;
            contador++;
            System.out.println("Carro estacionado: " + carro.getMarca() + " " + carro.getModelo());
            return true;
        } else {
            System.out.println("Garagem cheia! Não foi possível estacionar " + carro.getMarca() + " " + carro.getModelo());
            return false;
        }
    }

    // Listar todos os carros na garagem
    public void listarCarros() {
        if (contador == 0) {
            System.out.println("Garagem vazia.");
            return;
        }
        System.out.println("=== Carros na garagem ===");
        for (int i = 0; i < contador; i++) {
            System.out.println(vagas[i]);
        }
    }

    // Retorna a quantidade de carros estacionados
    public int getQuantidade() {
        return contador;
    }
}