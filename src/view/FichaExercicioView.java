package view;

import controller.FichaExercicioController;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import model.Ficha;
import util.Relatorios;

/**
 * View para exibir e gerenciar os exercícios de uma ficha de treino.
 * @author P3nido
 * Refatorado por Parceiro de Programacao
 */
public class FichaExercicioView extends javax.swing.JInternalFrame {

    private final FichaExercicioController controller;

    /**
     * Creates new form FichaExercicioView
     */
    public FichaExercicioView() {
        initComponents();
        // Instancia o controller, passando a própria view como referência
        this.controller = new FichaExercicioController(this);
        // Limpa os itens de exemplo do ComboBox que o NetBeans pode ter adicionado
        jCBFichas.removeAllItems();
    }

    // --- Getters para o Controller ---
    public JTextField getTxIdAlunoBusca() {
        return jTxIdAlunoBusca;
    }

    public JComboBox<Object> getCbFichas() {
        return jCBFichas;
    }

    public JTable getTabelaExercicios() {
        return jTabelaExercicios;
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        // --- 1. Instanciação dos Componentes ---
        jPanelBusca = new JPanel();
        lblIdAluno = new JLabel();
        jTxIdAlunoBusca = new JTextField();
        jBBuscar = new JButton();
        jPanelSelecao = new JPanel();
        lblSelecionarFicha = new JLabel();
        jCBFichas = new JComboBox<>();
        jScrollPaneTabela = new JScrollPane();
        jTabelaExercicios = new JTable();
        jPanelBotoes = new JPanel();
        jBExportarPDF = new JButton();
        jBFechar = new JButton();

        // --- 2. Configuração das Propriedades ---
        setClosable(false);
        setIconifiable(false);
        setMaximizable(false);
        setResizable(false);
        setTitle("Visualização de Ficha de Treino");

        lblIdAluno.setText("Digite o ID do aluno:");
        jBBuscar.setText("Buscar");
        
        lblSelecionarFicha.setText("Selecione a Ficha do aluno:");

        // ================== AQUI ESTÁ A MUDANÇA PRINCIPAL ==================
        // A tabela agora tem as 4 colunas que você pediu.
        jTabelaExercicios.setModel(new DefaultTableModel(
    new Object [][] {},
    new String [] {
        // Adicionamos a nova coluna no final
        "Nome do Exercício", "Grupo Muscular", "Descrição", "Observações do Exercício", "Dias Restantes"
    }
) {
    // Adicionamos mais um 'false' para a nova coluna
    boolean[] canEdit = new boolean [] { false, false, false, false, false };
    
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return canEdit [columnIndex];
    }
});
        // ====================================================================
        
        jScrollPaneTabela.setViewportView(jTabelaExercicios);

        jBExportarPDF.setText("Exportar PDF");
        jBFechar.setText("Fechar");

        // --- 3. Adicionar os ActionListeners ---
        jBBuscar.addActionListener(this::jBBuscarActionPerformed);
        jCBFichas.addItemListener(this::jCBFichasItemStateChanged);
        jBExportarPDF.addActionListener(this::jBExportarPDFActionPerformed);
        jBFechar.addActionListener(this::jBFecharActionPerformed);
        
        // --- 4. Definição do Layout (Escrito Manualmente) ---
        javax.swing.GroupLayout jPanelBuscaLayout = new javax.swing.GroupLayout(jPanelBusca);
        jPanelBusca.setLayout(jPanelBuscaLayout);
        jPanelBuscaLayout.setHorizontalGroup(
            jPanelBuscaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelBuscaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblIdAluno)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jTxIdAlunoBusca, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jBBuscar)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanelBuscaLayout.setVerticalGroup(
            jPanelBuscaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelBuscaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelBuscaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblIdAluno)
                    .addComponent(jTxIdAlunoBusca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBBuscar))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanelSelecaoLayout = new javax.swing.GroupLayout(jPanelSelecao);
        jPanelSelecao.setLayout(jPanelSelecaoLayout);
        jPanelSelecaoLayout.setHorizontalGroup(
            jPanelSelecaoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelSelecaoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblSelecionarFicha)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jCBFichas, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanelSelecaoLayout.setVerticalGroup(
            jPanelSelecaoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelSelecaoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelSelecaoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSelecionarFicha)
                    .addComponent(jCBFichas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanelBotoesLayout = new javax.swing.GroupLayout(jPanelBotoes);
        jPanelBotoes.setLayout(jPanelBotoesLayout);
        jPanelBotoesLayout.setHorizontalGroup(
            jPanelBotoesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelBotoesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jBExportarPDF)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jBFechar)
                .addContainerGap())
        );
        jPanelBotoesLayout.setVerticalGroup(
            jPanelBotoesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelBotoesLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanelBotoesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jBExportarPDF)
                    .addComponent(jBFechar))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanelBusca, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanelSelecao, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPaneTabela, javax.swing.GroupLayout.DEFAULT_SIZE, 580, Short.MAX_VALUE)
                    .addComponent(jPanelBotoes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanelBusca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanelSelecao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPaneTabela, javax.swing.GroupLayout.DEFAULT_SIZE, 281, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanelBotoes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }                        

    private void jBFecharActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
    }                                       

    private void jBBuscarActionPerformed(java.awt.event.ActionEvent evt) {
        controller.buscarFichasDoAluno();
    }                                        

    private void jCBFichasItemStateChanged(java.awt.event.ItemEvent evt) {
        if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
            controller.carregarExerciciosDaFichaSelecionada();
        }
    }   
   

    private void jBExportarPDFActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            // 1. Pegamos o Item Selecionado do JComboBox
            Object itemSelecionado = jCBFichas.getSelectedItem();

            // 2. Verificamos se Algo Válido Foi Selecionado (um objeto Ficha)
            if (!(itemSelecionado instanceof Ficha)) {
                JOptionPane.showMessageDialog(this, 
                    "Por favor, selecione uma ficha válida na lista antes de exportar.", 
                    "Nenhuma Ficha Selecionada", 
                    JOptionPane.WARNING_MESSAGE);
                return; // Interrompe a execução do método
            }

            // 3. Extraímos o ID da Ficha
            Ficha fichaSelecionada = (Ficha) itemSelecionado;
            int idFicha = fichaSelecionada.getId_ficha();

            // 4. Criamos o Mapa de Parâmetros
            Map<String, Object> parametros = new HashMap<>();

            // 5. Adicionamos o ID ao Mapa com uma chave (ex: "ID_FICHA")
            //    Atenção: A chave "ID_FICHA" é o nome do parâmetro no seu relatório!
            parametros.put("P_ID_FICHA", idFicha);

            System.out.println("Exportando relatório para a ficha de ID: " + idFicha);

            // 6. Chamamos o Relatório, passando o nome e os parâmetros
            //    Substitua "SeuRelatorioDeFicha" pelo nome real do seu arquivo .jasper
            Relatorios.gerarRelatorio("Ficha", parametros);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Ocorreu um erro ao gerar o relatório PDF:\n" + e.getMessage(), 
                "Erro de Relatório", 
                JOptionPane.ERROR_MESSAGE
            );
            e.printStackTrace(); // Ajuda a ver o erro completo no console
        }
    }                                             

    // Variables declaration - do not modify                     
    private JButton jBBuscar;
    private JButton jBExportarPDF;
    private JButton jBFechar;
    private JComboBox<Object> jCBFichas;
    private JPanel jPanelBotoes;
    private JPanel jPanelBusca;
    private JPanel jPanelSelecao;
    private JScrollPane jScrollPaneTabela;
    private JTable jTabelaExercicios;
    private JTextField jTxIdAlunoBusca;
    private JLabel lblIdAluno;
    private JLabel lblSelecionarFicha;
    // End of variables declaration                   
}