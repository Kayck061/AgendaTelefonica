package agenda;

/** Lançada quando um contato procurado não existe na agenda. */
public class ContatoNaoEncontradoException extends Exception {
    public ContatoNaoEncontradoException(String nome) {
        super("Contato não encontrado: " + nome);
    }
}
