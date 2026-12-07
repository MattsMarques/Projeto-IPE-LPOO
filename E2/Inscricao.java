package E2;
public class Inscricao{
    private Estudante estudante;
    private Oportunidade oportunidade;
    private String situacao = "pendente";

    public Inscricao(Estudante estudante, Oportunidade oportunidade){
        this.estudante = estudante;
        this.oportunidade = oportunidade;
    }

    public Estudante getEstudante(){
        return this.estudante;
    }

    public Oportunidade getOportunidade(){
        return this.oportunidade;
    }

    public String getSituacao(){
        return this.situacao;
    }

    public boolean classificar() throws VagasEsgotadasException{
        if (this.oportunidade.registrarClassificacao()){
           throw new VagasEsgotadasException("vagas esgotadas");
        }
        this.situacao = "classificado";
        return true;
    }

    public void desclassificar(){
        this.situacao = "desclassificado";
    }

    @Override
    public String toString(){
        return "Inscricao{" + 
            "\n" + "Estudante: " + this.estudante.getNome() +
            "\n" + "Oportunidade: " + this.oportunidade.getTitulo() +
            "\n" + "Situação: " + this.situacao+
        "\n" + "}";
    }
}