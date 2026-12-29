import java.util.ArrayList;

public abstract class Oportunidade implements Resumivel{
    private String titulo;
    private int vagas = 1;
    private int classificados = 0;
    private boolean aberta = true;
    private Professor responsavel;
    private ArrayList<Inscricao> inscricoes = new ArrayList<>();


    public Oportunidade(String titulo, int vagas, Professor responsavel) {
        if (vagas < 1) {
            throw new IllegalArgumentException("Uma oportunidade precisa de pelo menos 1 vaga.");
        }
        this.titulo = titulo;
        this.vagas = vagas;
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

    public boolean estudanteJaInscrito(Estudante user){
        for (Inscricao i : inscricoes) {
            boolean mesmoEstudante = i.getEstudante().getEmail().equalsIgnoreCase(user.getEmail());
            boolean mesmaOportunidade = i.getOportunidade().getTitulo().equalsIgnoreCase(this.getTitulo());

            if (mesmoEstudante && mesmaOportunidade){
                return true;
            }
        }
        return false;
    }

    public Inscricao inscrever(Estudante estudante) throws InscricaoDuplicadaException{
        if (estudanteJaInscrito(estudante)){
            throw new InscricaoDuplicadaException("Estudante já inscrito");
        }

        if (this.aberta){
            Inscricao i = new Inscricao(estudante, this);

            inscricoes.add(i);
            return i;
        }
        return null;
    }

    public boolean registrarClassificacao() throws VagasEsgotadasException{
        if (this.classificados >= this.vagas ){
            throw new VagasEsgotadasException("Vagas esgotadas em " + titulo);
        }
        this.classificados++;
        return true;
    }


    public void listarInscricoes() {
        System.out.println("\nInscrições da oportunidade: " + titulo);
        if (inscricoes.isEmpty()) {
            System.out.println("Nenhuma inscrição cadastrada.");
        return;
        }
        for (Inscricao itemInscricao : inscricoes) {
            System.out.println(itemInscricao);
        }
    }

    public abstract int cargaHorariaSemanal();

    @Override
    public String resumo() {
        return titulo + " | Vagas: " + this.vagas
            + " | Classificados: " + this.classificados
            + " | Carga horária: " + cargaHorariaSemanal() + " horas/semana";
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
