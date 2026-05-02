public class BancodeNinjas {

    public static Ninjas[] lista = new Ninjas[4];

    static {
        lista[0] = new NinjaAvancado(
                "Naruto",
                "Resgatar Sasuke",
                "Alta",
                "Em andamento",
                17,
                Tipohabilidade.NINJUTSU);

        lista[1] = new NinjaAvancado(
                "Sasuke",
                "Vingar o clã Uchiha",
                "Alta",
                "Em andamento",
                17,
                Tipohabilidade.GENJUTSU);

        lista[2] = new NinjaBasico(
                "Sakura",
                "Missão de patrulha",
                "Média",
                "Concluída",
                17);

        lista[3] = new NinjaBasico(   // ← parêntese após o nome da classe
                "Rock Lee",
                "Proteger a aldeia",
                "Média",
                "Em andamento",
                17);                  // ← parêntese fechando antes do ;
    }
}