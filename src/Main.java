import Controller.GerenciadorDeViagens;
import Model.ListaDeViagens;
import Model.RepositorioDeViagens;
import View.TelaDeViagens;

public class Main {
    public static void main(String[] args) {
                RepositorioDeViagens repositorio = new ListaDeViagens();
                GerenciadorDeViagens gerenciador = new GerenciadorDeViagens(repositorio);
                gerenciador.iniciar();
            }
        }

