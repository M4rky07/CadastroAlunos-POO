public class Principal {
    public static void main(String args[]){
        Aluno aluno1 = new Aluno("Paulo", "123",5.0 ,10.00 );
        Aluno aluno2 = new Aluno("joão", "198",10 ,10 );
        Aluno aluno3 = new Aluno("mateus", "532",7.0 ,6.9 );


        Turma turmaTsi = new Turma();
        turmaTsi.AdicionarAluno(aluno3);
        turmaTsi.AdicionarAluno(aluno2);
        turmaTsi.AdicionarAluno(aluno1);
        //aluno1.exibirInfo();
        turmaTsi.BuscarAlunos("532");

    }

}
