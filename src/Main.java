public class Main {
    public static void main(String[] args) {
        //Criando analista com salário negativo para testar a validação do set.salario...
        Analista analista = new Analista("Erick", -9000);
        //Criando gerente
        Gerente gerente = new Gerente("Ana", 13980.98);


        //Imprimindo funcionarios...
        System.out.println("FUNCIONARIOS: \n");

        System.out.printf("Analista: %s 👌 || Salário R$ %.2f 💰|| Bonus R$ %.2f 🤑\n", analista.getNome(), analista.getSalario(), analista.getBONUS_FIXO_ANALISTA());
        System.out.println("-----------------------------------------------------------------");
        System.out.printf("Gerente: %s 👌 || Salário R$ %.2f 💰|| Bonus R$ %.2f 🤑\n", gerente.getNome(), gerente.getSalario(), gerente.getBONUS_FIXO_GERENTE());

    }


}

