import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        System.out.print("Quanto você ganha por hora? ");
        double valorHora = en.nextDouble();

        System.out.print("Quantas horas você trabalhou no mês? ");
        double horasTrabalhadas = en.nextDouble();

        double salarioBruto = valorHora * horasTrabalhadas;

        double descontoIR = salarioBruto * 0.11;
        double descontoINSS = salarioBruto * 0.08;
        double descontoSindicato = salarioBruto * 0.05;

        double totalDescontos = descontoIR + descontoINSS + descontoSindicato;

        double salarioLiquido = salarioBruto - totalDescontos;

        System.out.println("Salário Bruto: R$ " + salarioBruto);
        System.out.println("- IR (11%): R$ " + descontoIR);
        System.out.println("- INSS (8%): R$ " + descontoINSS);
        System.out.println("- Sindicato (5%): R$ " + descontoSindicato);
        System.out.println("= Salário Líquido: R$ " + salarioLiquido);
    }
}
