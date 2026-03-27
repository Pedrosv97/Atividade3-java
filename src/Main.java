import java.util.Scanner;

void main() {
    Scanner scan = new Scanner(System.in);

    //Verifica quantas horas o funcionario trabalhou e pergunta quanto ele recebe na hora
    System.out.print("Digite a hora que você entrou so com o número Ex(9) no caso nove da manha ou (21) para noite: ");
    int entrada_hora = scan.nextInt();

    System.out.print("Informe o minuto que você entrou: ");
    int entrada_minuto = scan.nextInt();

    System.out.print("Informe a hora que você saiu: ");
    int saida_hora = scan.nextInt();

    System.out.print("Informe o minuto que você saiu: ");
    int saida_minuto = scan.nextInt();

    System.out.print("Quanto você recebe por hora use apenas numeros: ");
    double valor_hora = scan.nextDouble();

    if (entrada_hora <= 24 && saida_hora <= 24 && entrada_minuto < 60 && saida_minuto < 60){
        //tranformar as horas em minutos e junta com os minutos
        int tranfor = entrada_hora * 60;
        tranfor += entrada_minuto;

        //Transforma o horario de saida em minutos
        int transfor_saida = saida_hora * 60;
        transfor_saida += saida_minuto;


        //Caso o trabalho seja de madrugada é preciso jogar o horario de saida pro outro dia ex: horario de entrada 22:00 e a saida foi de 02:00 nesse caso é nessesario que jogue pro outro dia
        if (tranfor > transfor_saida){
            transfor_saida += 24 * 60;
        }
        //Calcula o tempo que ele trabalhou
        int calcula_tempo = transfor_saida - tranfor;

        //Vai transformar o valor que ele recebe por hora como se ele recebesse por minuto
        double transfor_valor_minuto = valor_hora / 60;
        double valor_ganho = transfor_valor_minuto * calcula_tempo;

        //Retorna o tempo que ele trabalhou
        int volta = calcula_tempo / 60;
        int volta_minuto = calcula_tempo % 60;

        System.out.printf("Olá, você trabalhou por %d horas e %d minutos e ganhou %.2f R$%n", volta, volta_minuto, valor_ganho);

    } else {
        System.out.println("O dia tem apenas 24 Horas não coloque acima disso!");
    }
}
