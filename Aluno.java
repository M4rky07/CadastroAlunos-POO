public class Aluno {
    private String nome;
    private String matricula;
    private double nota1;
    private double nota2;

    public Aluno ( String nome, String matricula, double nota1, double nota2){
        this.nome = nome;
        this.matricula = matricula;
        this.nota1 = nota1;
        this.nota2 = nota2;

    }
    public String getmatricula(){
        return matricula;

    }

    public double CalcularMedia(){
        return (nota1 + nota2) / 2;
    }

    public String Situacao(){
        if(this.CalcularMedia() >= 7){
            return "Aprovado";
            
        } else {
            return "reprovado";
        }
        
    }

    public void exibirInfo(){
        System.out.println(" Nome do aluno: " + nome + 
        " \n Matricula: " + matricula + 
        " \n Sua nota 1: " + nota1 + 
        " \n Sua nota 2: " + nota2 + 
        " \n Sua media: " + this.CalcularMedia() + 
        " \n Sua situação: " + this.Situacao());
    }


}