public class Estudante extends Usuario implements Resumivel{
    private String matricula;
    private String curso;
    
    public Estudante (String nome, String email, String senha, String matricula, String curso){
        super(nome, email, senha);
        this.matricula = matricula;
        this.curso = curso;
    }

    public String getMatricula(){
        return this.matricula;
    }
    public String getCurso(){
        return this.curso;
    }
    
    @Override
    public String resumo() {
        return "Estudante " + getNome() + " (matricula " + this.matricula + ", curso " + this.curso + ")";
    }

    @Override 
    public String toString(){
        return "Estudante{" +
            "Matrícula: " + this.matricula + "\n"+
            "Curso: " + this.curso+
        "}";
    }
}