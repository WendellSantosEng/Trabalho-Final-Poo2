package util;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import java.io.File;
import java.util.Arrays;
import java.util.List;

public class CompiladorDeRelatorios {

    public static void main(String[] args) {
        
        // 1. Defina o caminho da pasta ONDE ESTÃO seus arquivos .jrxml
        String pastaDosRelatorios = "C:\\Users\\wende\\Downloads\\SistemaAcademia-Finalizado\\SistemaAcademiaFazido\\SistemaAcademiaRetorno1MarcoEnrico\\SistemaAcademia\\SistemaAcademia\\src\\relatorios\\";

        // 2. Crie uma lista com os nomes de TODOS os seus relatórios (sem a extensão)
        //    Adicione ou remova nomes conforme sua necessidade.
        List<String> nomesRelatorios = Arrays.asList(
            "Lista_Alunos",
            "Lista_Instrutores",
            "Lista_Exercicios",
            "Ficha"  // Adicione aqui os outros nomes
        );

        System.out.println("Iniciando compilação de " + nomesRelatorios.size() + " relatórios...");
        System.out.println("Pasta de origem: " + pastaDosRelatorios);
        System.out.println("--------------------------------------------------");

        // 3. Loop para compilar cada relatório da lista
        for (String nomeRelatorio : nomesRelatorios) {
            String caminhoJrxml = pastaDosRelatorios + nomeRelatorio + ".jrxml";
            String caminhoJasper = pastaDosRelatorios + nomeRelatorio + ".jasper"; // Salva o .jasper na mesma pasta

            try {
                System.out.print("Compilando '" + nomeRelatorio + ".jrxml'...");

                // Verifica se o arquivo de origem existe
                File arquivoJrxml = new File(caminhoJrxml);
                if (!arquivoJrxml.exists()) {
                    System.out.println(" [ERRO: Arquivo não encontrado!]");
                    continue; // Pula para o próximo da lista
                }

                // Compila o .jrxml e salva o .jasper no destino especificado
                JasperCompileManager.compileReportToFile(caminhoJrxml, caminhoJasper);

                System.out.println(" [SUCESSO!]");

            } catch (JRException e) {
                System.out.println(" [FALHA!]");
                System.err.println("    >> Erro ao compilar '" + nomeRelatorio + "': " + e.getMessage());
                // Descomente a linha abaixo para ver o erro completo
                // e.printStackTrace(); 
            }
        }
        
        System.out.println("--------------------------------------------------");
        System.out.println("Processo de compilação finalizado.");
    }
}