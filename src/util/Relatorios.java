package util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Map;
import java.util.HashMap;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;

public class Relatorios {

    /**
     * Gera e exibe um relatório na tela.
     * @param nomeRelatorio O nome do arquivo .jasper (sem a extensão). Ex: "Lista_Alunos".
     * @param parametros Um mapa com os parâmetros para o relatório. Use null se não houver.
     */
    public static void gerarRelatorio(String nomeRelatorio, Map<String, Object> parametros) {
        
        // O bloco 'try-with-resources' garante que a conexão será fechada automaticamente.
        try (Connection conn = Conexao.conectar()) {

            // Define o caminho para o relatório dentro dos pacotes do projeto.
            String caminhoRelatorio = "/relatorios/" + nomeRelatorio + ".jasper";
            InputStream relatorioStream = Relatorios.class.getResourceAsStream(caminhoRelatorio);

            if (relatorioStream == null) {
                throw new JRException("Relatório não encontrado em: " + caminhoRelatorio);
            }

            // Se nenhum parâmetro for passado, cria um mapa vazio.
            if (parametros == null) {
                parametros = new HashMap<>();
            }

            // Preenche o relatório com a conexão e os parâmetros.
            JasperPrint print = JasperFillManager.fillReport(relatorioStream, parametros, conn);

            // Exibe o relatório em um visualizador.
            // O 'false' no final impede que a aplicação inteira feche ao fechar o relatório.
            JasperViewer viewer = new JasperViewer(print, false);
            viewer.setVisible(true);

        } catch (SQLException e) {
            // Trata erros de conexão com o banco de dados.
            System.err.println("Erro de banco de dados ao gerar relatório: " + e.getMessage());
            throw new RuntimeException("Falha na conexão com o banco de dados.", e);
        } catch (JRException e) {
            // Trata erros específicos do JasperReports.
            System.err.println("Erro no JasperReports: " + e.getMessage());
            throw new RuntimeException("Impossível abrir o relatório!", e);
        }
    }

    /**
     * Método principal apenas para fins de teste.
     */
    public static void main(String[] args) {
        // Exemplo de como chamar o método para um relatório sem parâmetros.
        // Substitua "Lista_Alunos" pelo nome real de um dos seus relatórios.
        try {
            System.out.println("Gerando relatório 'Lista_Alunos'...");
            gerarRelatorio("Lista_Alunos", null);
        } catch (Exception e) {
            System.err.println("Ocorreu um erro geral: " + e.getMessage());
            e.printStackTrace();
        }
    }
}