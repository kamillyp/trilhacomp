public class Trilha {

    // Soma a duração (em minutos) de duas atividades da trilha
  
    public static int somarDuracao(int atividade1, int atividade2) {
        return atividade1 + atividade2;
    }

    public static void main(String[] args) {
        System.out.println("TrilhaComp - Trilha: Pensamento Computacional");
        System.out.println("Duração total: " + somarDuracao(30, 45) + " minutos");
    }
}
