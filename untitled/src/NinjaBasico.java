public class NinjaBasico extends Atributosninjas implements Ninjas {

    public NinjaBasico(String nome, String missao, String niveldedificuldade, String statusdamissao, int idade) {
        super(nome, missao, niveldedificuldade, statusdamissao, idade);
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
    }

    @Override
    public void Ativivarhabilidade() {}


}
