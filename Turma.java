public class Turma {
    private  Aluno[] alunos;
    private int qnt;

    public Turma(){
        this.qnt = 0;
        alunos = new Aluno[5];

    }

    public void AdicionarAluno(Aluno aluno){
        if(qnt < alunos.length ){
            alunos[qnt] = aluno;
            qnt ++;
        } else{
            System.out.println("Não é possivel adicionar.");
        }

    }

    public void ListarAlunos(){
        for(int i = 0; i < alunos.length; i++){
            alunos[i].exibirInfo();
        }

    }

    public Aluno BuscarAlunos(String matricula){
        for(int i = 0; i < qnt; i++){
            if(alunos[i].getmatricula() == matricula && alunos[i] != null){
               Aluno x = alunos[i];
               x.exibirInfo();


            }

        }
        return null;
    } 
}
