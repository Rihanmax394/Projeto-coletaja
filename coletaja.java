// Superclasse base para cadastros de objetos do sistema.
// Permite reaproveitar o campo 'nome' em várias entidades.
class Cadastro {
    protected String nome;

    // Construtor da classe base. Recebe o nome comum a qualquer cadastro.
    Cadastro(String nome) {
        this.nome = nome;
    }

    String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return nome;
    }
}
