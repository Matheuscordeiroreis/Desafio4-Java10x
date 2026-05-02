public class NinjaAvancado extends Atributosninjas implements Ninjas{

    private Tipohabilidade habilidade;

    public NinjaAvancado(String nome, String missao, String niveldedificuldade, String statusdamissao, int idade, Tipohabilidade habilidade) {
        super(nome, missao, niveldedificuldade, statusdamissao, idade);
        this.habilidade = habilidade;
    }

    @Override
    public void mostrarinformacoes() {
        System.out.println(
                        "Nome: "                 + nome               + "\n" +
                        "Missão: "               + missao             + "\n" +
                        "Nível de Dificuldade: " + niveldedificuldade + "\n" +
                        "Status da Missão: "     + statusdamissao     + "\n" +
                        "Idade: "                + idade              + "\n"
        );
        Ativivarhabilidade();
    }


    @Override
    public void Ativivarhabilidade() {
        System.out.println("Minha habilidade e: " + habilidade);
    }
}
