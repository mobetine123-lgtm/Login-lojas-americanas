import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Scanner loginDigitadoPeloUsuario = new Scanner(System.in);

        String lojasAmericanasCartaoDaLoja = "lojas americanas";
        String nome;
        int senha;
        System.out.print("Digite seu nome: ");
        nome = loginDigitadoPeloUsuario.nextLine();

        System.out.print("Digite sua senha: ");
        senha = loginDigitadoPeloUsuario.nextInt();

        System.out.println(lojasAmericanasCartaoDaLoja);

        System.out.println(nome);

        System.out.println(senha);




    }










}