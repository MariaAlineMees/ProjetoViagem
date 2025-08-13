package Model;

import java.util.ArrayList;

public class ListaDeViagens implements RepositorioDeViagens {
    private ArrayList<Viagem> listaDeViagens = new ArrayList<>();

    public void adicionar(Viagem viagem) {
        listaDeViagens.add(viagem);
    }

    public ArrayList<Viagem> listar() {
        return listaDeViagens;
    }

    public Viagem buscarPorId(int id) {
        for (Viagem viagem : listaDeViagens) {
            if (viagem.getId() == id) {
                return viagem;
            }
        }
        return null;
    }

    public void atualizar(Viagem viagemAtualizada) {
        Viagem viagemExistente = buscarPorId(viagemAtualizada.getId());
        if (viagemExistente != null) {
            viagemExistente.setDestino(viagemAtualizada.getDestino());
            viagemExistente.setData(viagemAtualizada.getData());
            viagemExistente.setPreco(viagemAtualizada.getPreco());
        }
    }

    public void remover(int id) {
        Viagem viagemParaRemover = buscarPorId(id);
        if (viagemParaRemover != null) {
            listaDeViagens.remove(viagemParaRemover);
        }
    }
}