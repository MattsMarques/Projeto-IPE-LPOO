import java.util.ArrayList;

public class Inscricao{
    private Estudante estudante;
    //private Oportunidade oportunidade;
    private ArrayList<Oportunidade> oportunidades = new ArrayList();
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
        this.oportunidade.registrarClassificacao();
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
