import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Digite seu nome(único) e idade");
        String dados = br.readLine();
        //separar os elementos e limitar a quantidade de dados a 2.
        String[] separar = dados.split(" ", 2);

        //garantir que somente o formato("nome" + " " + "idade") seja aceito.
        if (separar.length != 2) {
            System.out.println("Formato inválido, digite nome, espaço, idade");
            return;
        }
        //o "nome" vai ocupar a posição [0] no array, que é o primeiro elemento.
        String nome = separar[0];

        //validar que olgum nome seja digitado.
        if (nome.isEmpty() || nome.isBlank()) {
            System.out.println("Nenhum nome digitado, por favor digite o nome");
            return;
        }

        //validação da "idade" para evitar erro no programa caso o segundo elemento digitado não seja um "int".
        int idade;
        try {
            //"idade" ocupa a posição [1] no array, que é o segundo elemento.
            idade = Integer.parseInt(separar[1]);
        } catch (NumberFormatException exception) {
            System.out.println("Idade inválida, digite um número inteiro válido");
            return;
        }

        if (idade < 0 || idade > 120) {
            System.out.println("Idade inválida, por favor digite uma idade entre 0 e 120");
            return;
        }

        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);

        if (idade >= 18) {
            System.out.println("Cadastro aprovado!");
        } else {
            System.out.println("Cadastro reprovado, menor de 18 anos");
        }
        br.close();
    }
}
