public class ResumoTrilha {

    // Exibe o resumo do aluno na trilha
    public static void exibirResumo(String aluno, int concluidas, int total, int minutosEstudados) {
        int progresso = Trilha.calcularProgresso(concluidas, total);

        System.out.println("----- Resumo da Trilha -----");
        System.out.println("Aluno: " + aluno);
        System.out.println("Atividades concluídas: " + concluidas + " de " + total);
        System.out.println("Tempo estudado: " + minutosEstudados + " minutos");
        System.out.println("Progresso: " + progresso + "%");

        if (progresso == 100) {
            System.out.println("Status: Trilha concluída!");
        } else if (progresso >= 50) {
            System.out.println("Status: Mais da metade concluída");
        } else {
            System.out.println("Status: Em andamento");
        }
    }
}