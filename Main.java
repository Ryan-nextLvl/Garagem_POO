public class Main {
    public static void main(String[] args) {
        Garagem garagem = new Garagem();
        Carro carro1 = new Carro("Fiat", "Uno"); // velocidade 0
        Carro carro2 = new Carro("Volkswagen", "Gol", 20);
        Carro carro3 = new Carro("Chevrolet", "Onix", 30);

        garagem.estacionar(carro1);
        garagem.estacionar(carro2);
        garagem.estacionar(carro3);

        System.out.println("\n--- Testando aceleração e frenagem ---");
        carro1.acelerar();          // +10
        carro1.acelerar(25);        // +25
        carro1.frear();             // -10
        carro1.frear(15);           // -15

        System.out.println("\n--- Estado atual dos carros ---");
        garagem.listarCarros();

        System.out.println("\n--- Teste direto do toString ---");
        System.out.println(carro1);
        System.out.println(carro2);
        System.out.println(carro3);
    }
}