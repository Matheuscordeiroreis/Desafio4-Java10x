import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int option = 0;

        Ninjas[] lista =BancodeNinjas.lista;

        while (option != 3){
            System.out.println("\n --- MENU --- ");
            System.out.println("1. Vejas todos os ninjas avançandos");
            System.out.println("2. Vejas todos os ninjas basicos");
            System.out.println("3. Sair");
            System.out.println("Digite a opção desejada:");
            option = input.nextInt();

            switch (option){
                case 1:
                    for (int i = 0; i < lista.length; i++) {
                        if (lista[i] instanceof NinjaAvancado) {
                            lista[i].mostrarinformacoes();
                        }
                    }
                    break;

                case 2:
                   for (int i = 0; i < lista.length; i++){
                    if (lista[i] instanceof NinjaBasico) {
                        lista[i].mostrarinformacoes();
                    }
                }
                   break;

                case 3:
                    break;

                default:
                    System.out.println("Digite uma opção valida!");

            }


        }

    }
}
