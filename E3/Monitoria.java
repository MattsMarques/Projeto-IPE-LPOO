package E2;
public class Monitoria extends Oportunidade{
    private String disciplina;


    public Monitoria(String titulo, int vagas, Professor responsavel, String disciplina){
        super(titulo, vagas, responsavel);
        this.disciplina = disciplina;
    }

    public Monitoria(String titulo, Professor responsavel, String disciplina){
        this(titulo, 1, responsavel, disciplina);
    }

    public String getDisciplina(){
        return this.disciplina;
    }

    @Override
    public int cargaHorariaSemanal(){
        return 12;
    }

    @Override
    public String toString(){
        return "Monitoria{" + super.toString() + ", disciplina = '" + this.disciplina + "'}";
    }
}
