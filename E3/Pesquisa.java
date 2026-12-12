public class Pesquisa extends Oportunidade{
    private int valorBolsa;

    public Pesquisa(String titulo, int vagas, Professor responsavel, int valorBolsa){
        super(titulo, vagas, responsavel);
        this.valorBolsa = valorBolsa;
    }

    public int getValorBolsa(){
        return this.valorBolsa;
    }

    @Override
    public int cargaHorariaSemanal(){
        return 20;
    }

    @Override
    public String resumo() {
        return super.resumo() + " | Valor da bolsa: R$ " + valorBolsa;
    }
    @Override
    public String toString() {
        return "Pesquisa: " + super.toString();
    }

}