package E2;
import java.util.ArrayList;

public abstract class Oportunidade implements Resumivel{
    private String titulo;
    private int vagas = 1;
    private int classificados = 0;
    private boolean aberta = true;
    private Professor responsavel;
    private ArrayList<Inscricao> listaInscricoes = new ArrayList<Inscricao>();


    public Oportunidade(String titulo, int vagas, Professor responsavel) {
        this.titulo = titulo;
        this.vagas = (vagas < 1) ? 1 : vagas;
        this.responsavel = responsavel;
    }

    public String getTitulo(){
        return this.titulo;
    }

    public int getVagas(){
        return this.vagas;
    }

    public int getClassificados(){
        return this.classificados;
    }

    public boolean  getAberta(){
        return this.aberta;
    }

    public Professor getResponsavel(){
        return this.responsavel;
    }

    public void encerrar(){
        this.aberta = false;
    }

    public Inscricao inscrever(Estudante estudante){
        if (this.aberta){
            Inscricao i = new Inscricao(estudante, this);
            listaInscricoes.add(i);
            return i;
        }
        return null;
    }

    public void listaInscricoes(){
        for (Inscricao i : listaInscricoes) {
            System.out.println(i);
        }
    }
    
    public boolean registrarClassificacao(){
        try{
            if (this.classificados < this.vagas ){
                this.classificados++;
                return true;
            }
            return false;
        }catch (VagasEsgotadasException e){
            
        }
    }

    public abstract int cargaHorariaSemanal();

    @Override
    public String resumo() {
        return this.toString();
    }

    @Override 
    public String toString() {
        return "Oportunidade{" +
                "titulo='" + this.titulo + '\'' +
                ", vagas='" + this.vagas + '\'' +
                ", classificados='" + this.classificados + '\'' +
                ", aberta='" + this.aberta + '\'' +
                ", responsavel='" + this.responsavel.getNome() + '\'' +
                '}';
    }
}
