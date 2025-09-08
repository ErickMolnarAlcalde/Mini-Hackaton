public class Gerente extends Funcionario{

    //O bonus é uma constante então por isso está escrito em caixa alta
    private double BONUS_FIXO_GERENTE = 2000;

    public Gerente(String nome, double salario) {
        super(nome, salario);
    }

    public double getBONUS_FIXO_GERENTE() {
        return BONUS_FIXO_GERENTE;
    }


    /*
    O SET_BONUS está comentado pois o valor de bonus é fixo e já foi inicializado
    na declaração do atributo... retirando o setBonus, limita o usuario a declarar
    outro valor...
    public void setBONUS_FIXO(double BONUS_FIXO) {

        this.BONUS_FIXO = BONUS_FIXO;
    }
    */
}
