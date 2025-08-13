package View;

import Model.Viagem;

import java.util.ArrayList;

public class TelaDeViagens {
    public void mostrarViagens(ArrayList<Viagem> viagens) {
        if (viagens.isEmpty()) {
            System.out.println("Nenhuma viagem cadastrada.");
        } else {
            for (Viagem viagem : viagens) {
                System.out.println("ID: " + viagem.getId());
                System.out.println("Destino: " + viagem.getDestino());
                System.out.println("Data: " + viagem.getData());
                System.out.println("Preço: R$ " + viagem.getPreco());
                System.out.println("---------------------------");
            }
        }
    }
}
