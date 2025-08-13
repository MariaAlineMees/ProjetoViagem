package Model;

import java.util.ArrayList;

public interface RepositorioDeViagens {
    void adicionar(Viagem viagem);
    ArrayList<Viagem> listar();
    Viagem buscarPorId(int id);
    void atualizar(Viagem viagem);
    void remover(int id);
}
