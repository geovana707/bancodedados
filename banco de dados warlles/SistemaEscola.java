import java.io.*;
import java.util.Scanner;

public class SistemaEscola {
    private static final String BANCO_DADOS = "banco_escola.txt";

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 4) {
            System.out.println("\n--- MENU DO SISTEMA ---");
            System.out.println("1. Cadastrar Aluno");
            System.out.println("2. Ver Todos os Alunos");
            System.out.println("3. Excluir Aluno por Nome");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opcao: ");
            
            opcao = leitor.nextInt();
            leitor.nextLine(); // Limpa o teclado

            if (opcao == 1) {
                System.out.print("Nome: ");
                String nome = leitor.nextLine();
                System.out.print("Endereco: ");
                String end = leitor.nextLine();
                System.out.print("ID: ");
                String ip = leitor.nextLine();
                salvarDados(nome, end, ip);

            } else if (opcao == 2) {
                System.out.println("\n--- LISTA DE ALUNOS ---");
                lerBanco();

            } else if (opcao == 3) {
                System.out.print("Digite o nome exato para excluir: ");
                String nomeExcluir = leitor.nextLine();
                excluirAluno(nomeExcluir);
            }
        }
        leitor.close();
        System.out.println("Sistema encerrado.");
    }

    // MÉTODO PARA SALVAR
    public static void salvarDados(String nome, String endereco, String ip) {
        try {
            FileWriter escritor = new FileWriter(BANCO_DADOS, true);
            PrintWriter formatador = new PrintWriter(escritor);
            formatador.println("Nome: " + nome + " | End: " + endereco + " | ID: " + ip);
            formatador.close();
            System.out.println("Salvo com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }

    // MÉTODO PARA LER
    public static void lerBanco() {
        try {
            BufferedReader buffer = new BufferedReader(new FileReader(BANCO_DADOS));
            String linha;
            while ((linha = buffer.readLine()) != null) {
                System.out.println(linha);
            }
            buffer.close();
        } catch (IOException e) {
            System.out.println("Banco vazio ou erro na leitura.");
        }
    }

    // MÉTODO PARA EXCLUIR (A novidade que a sua sala comentou!)
    public static void excluirAluno(String nomeParaExcluir) {
        File arquivoOriginal = new File(BANCO_DADOS);
        File arquivoTemporario = new File("temp.txt");

        try {
            BufferedReader reader = new BufferedReader(new FileReader(arquivoOriginal));
            BufferedWriter writer = new BufferedWriter(new FileWriter(arquivoTemporario));

            String linha;
            boolean achou = false;

            while ((linha = reader.readLine()) != null) {
                // Se a linha NÃO contém o nome, a gente mantém ela no arquivo
                if (!linha.contains("Nome: " + nomeParaExcluir)) {
                    writer.write(linha);
                    writer.newLine();
                } else {
                    achou = true;
                }
            }
            reader.close();
            writer.close();

            // Troca o arquivo velho pelo novo atualizado
            if (arquivoOriginal.delete()) {
                arquivoTemporario.renameTo(arquivoOriginal);
            }

            if (achou) System.out.println("Aluno excluido!");
            else System.out.println("Aluno nao encontrado.");

        } catch (IOException e) {
            System.out.println("Erro ao excluir: " + e.getMessage());
        }
    }
}