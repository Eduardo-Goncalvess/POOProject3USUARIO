package TrabalhoAeD.controle;

import TrabalhoAeD.dados.RepositorioUsuario;
import java.util.ArrayList;
import java.util.List;

public class ControleUsuario {
    private RepositorioUsuario repoUsuario;

    public ControleUsuario() {
        this.repoUsuario = RepositorioUsuario.getInstance();
    }

    public Usuario getInstance(int codigo, String nome, int telefone, String cidade) {
        return Usuario.getInstance(codigo, nome, telefone, cidade);
    }

    public boolean add(Usuario a) {
        if (repoUsuario.buscarPorNome(a)) {
            return false;
        }
        return repoUsuario.add(a);
    }

    public boolean remove(int codigo) {
        return repoUsuario.remove(codigo);
    }

    public Usuario getUsuario(int codigo) {
        return repoUsuario.getUsuario(codigo);
    }

    public boolean excluirUsuario(int codigo) {
        return repoUsuario.remover(codigo);
    }

    public List<Usuario> listarUsuarios() {
        List<Usuario> original = repoUsuario.listarUsuarios();
        List<Usuario> copia = new ArrayList<>();
        for (Usuario usuario : original) {
            copia.add(new Usuario(usuario));
        }
        return copia;
    }

    public boolean verificarNome(String nome) {
        return repoUsuario.verificarNome(nome);
    }

    public boolean atualizarNome(int codigo, String novoNome) {
        return repoUsuario.atualizarNome(codigo, novoNome);
    }

    public boolean atualizarTelefone(int codigo, int novoTelefone) {
        return repoUsuario.atualizarTelefone(codigo, novoTelefone);
    }

    public boolean atualizarCidade(int codigo, String novaCidade) {
        return repoUsuario.atualizarCidade(codigo, novaCidade);
    }

    public int getProxCodigo() {
        return repoUsuario.getProxCodigo();
    }
}
