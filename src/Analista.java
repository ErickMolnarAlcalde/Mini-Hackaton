public class Analista extends Funcionario{

    //O bonus é uma constante então por isso está escrito em caixa alta
    private double BONUS_FIXO_ANALISTA = 1000;

    public Analista(String nome, double salario) {
        super(nome, salario);
    }

    public double getBONUS_FIXO_ANALISTA() {
        return BONUS_FIXO_ANALISTA;
    }

    /*
    O SET_BONUS está comentado pois o valor de bonus é fixo e já foi inicializado
    na declaração do atributo... retirando o setBonus, limita o usuario a declarar
    outro valor...
    public void setBONUS_FIXO_ANALISTA(double BONUS_FIXO_ANALISTA) {
        this.BONUS_FIXO_ANALISTA = BONUS_FIXO_ANALISTA;
    }
     */


}
