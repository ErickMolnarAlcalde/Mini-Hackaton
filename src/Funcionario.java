import java.util.Scanner;

public class Funcionario {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }



    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalario() {
        return salario;
    }


    public void setSalario(double salario) {
        while(salario<=0){
            System.out.println("Salário inválido para o funcionário(a):"+getNome()+"😣");
            System.out.print("Digite um salário válido: ");
            salario = scanf.nextDouble();
        }
        this.salario = salario;
    }

    //Scanner criado para ler um salário valido...
    public Scanner scanf = new Scanner(System.in);
}


