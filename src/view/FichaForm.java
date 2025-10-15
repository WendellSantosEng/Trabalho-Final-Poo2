package view;

import controller.FichaController;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 * Formulário para cadastro e edição de Fichas de Treino (versão "tudo-em-um").
 * @author P3nido
 * Versão final corrigida por Parceiro de Programacao
 */
public class FichaForm extends javax.swing.JInternalFrame {

    // --- Atributos ---
    private final FichaController fichaController;

    // --- Construtor ---
    public FichaForm() {
        initComponents();
        this.fichaController = new FichaController(this);
        fichaController.inicializarEstadoInicial();
    }

    // --- Getters para o Controller ---
    public JTextField getjTxIdFicha() { return jTxIdFicha; }
    public JTextField getjTxIdAluno() { return jTxIdAluno; }
    public JTextField getjTxIdInstrutor() { return jTxIdInstrutor; }
    public JTextField getjTxDataCriacao() { return jTxDataCriacao; }
    public JTextField getjTxDataValidade() { return jTxDataValidade; }
    public JTextField getjTxObjetivo() { return jTxObjetivo; }
    public JTextArea getjTaObservacoes() { return jTaObservacoes; }
    public JTable getTabelaExercicios() { return jTabelaExercicios; }
    public DefaultTableModel getTabelaExerciciosModel() {
        return (DefaultTableModel) jTabelaExercicios.getModel();
    }
    
    @SuppressWarnings("unchecked")
    private void initComponents() {

        lblTitulo = new JLabel();
        jPanelCampos = new JPanel();
        lblIdFicha = new JLabel();
        jTxIdFicha = new JTextField();
        lblIdAluno = new JLabel();
        jTxIdAluno = new JTextField();
        lblIdInstrutor = new JLabel();
        jTxIdInstrutor = new JTextField();
        lblDataCriacao = new JLabel();
        jTxDataCriacao = new JTextField();
        lblDataValidade = new JLabel();
        jTxDataValidade = new JTextField();
        lblObjetivo = new JLabel();
        jTxObjetivo = new JTextField();
        lblObservacoes = new JLabel();
        jScrollPaneObs = new JScrollPane();
        jTaObservacoes = new JTextArea();
        jPanelExercicios = new JPanel();
        jScrollPaneTabela = new JScrollPane();
        jTabelaExercicios = new JTable();
        jBAdicionarExercicio = new JButton();
        jBRemoverExercicio = new JButton();
        jPanelBotoesPrincipais = new JPanel();
        jBFecharFF = new JButton();
        jBEditarFF = new JButton();
        jBSalvarFF = new JButton();
        jBExcluirFF = new JButton();

        setClosable(false);
        setIconifiable(false);
        setMaximizable(false);
        setResizable(false);
        setTitle("Cadastro de Ficha de Treino (Completo)");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("CADASTRO DE FICHA DE TREINO");

        jPanelCampos.setBorder(javax.swing.BorderFactory.createTitledBorder("Dados da Ficha"));
        lblIdFicha.setText("ID da Ficha:");
        jTxIdFicha.setEditable(false);
        lblIdAluno.setText("ID do Aluno:");
        lblIdInstrutor.setText("ID do Instrutor:");
        lblDataCriacao.setText("Data de Criação:");
        jTxDataCriacao.setEditable(false);
        lblDataValidade.setText("Data de Validade (dd/mm/aaaa):");
        lblObjetivo.setText("Objetivo:");
        lblObservacoes.setText("Observações:");
        jTaObservacoes.setColumns(20);
        jTaObservacoes.setRows(3);
        jScrollPaneObs.setViewportView(jTaObservacoes);

        jPanelExercicios.setBorder(javax.swing.BorderFactory.createTitledBorder("Exercícios da Ficha"));
        jTabelaExercicios.setModel(new DefaultTableModel(
            new Object [][] {},
            new String [] { "ID Exercício", "Nome do Exercício" }
        ) {
            boolean[] canEdit = new boolean [] { false, false };
            public boolean isCellEditable(int rowIndex, int columnIndex) { return canEdit [columnIndex]; }
        });
        jScrollPaneTabela.setViewportView(jTabelaExercicios);
        jBAdicionarExercicio.setText("Adicionar Exercício");
        jBRemoverExercicio.setText("Remover Exercício");
        
        jBSalvarFF.setText("Salvar Ficha");
        jBEditarFF.setText("Editar");
        jBExcluirFF.setText("Excluir");
        jBFecharFF.setText("Fechar");

        jBAdicionarExercicio.addActionListener(this::jBAdicionarExercicioActionPerformed);
        jBRemoverExercicio.addActionListener(this::jBRemoverExercicioActionPerformed);
        jBSalvarFF.addActionListener(this::jBSalvarFFActionPerformed);
        jBEditarFF.addActionListener(this::jBEditarFFActionPerformed);
        jBExcluirFF.addActionListener(this::jBExcluirFFActionPerformed);
        jBFecharFF.addActionListener(this::jBFecharFFActionPerformed);

        // Layout do Painel de Campos Principais
        javax.swing.GroupLayout jPanelCamposLayout = new javax.swing.GroupLayout(jPanelCampos);
        jPanelCampos.setLayout(jPanelCamposLayout);
        jPanelCamposLayout.setHorizontalGroup(
            jPanelCamposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelCamposLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelCamposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblDataValidade, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                    .addComponent(lblDataCriacao, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblIdInstrutor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblIdAluno, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblIdFicha, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblObjetivo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblObservacoes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelCamposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTxIdFicha)
                    .addComponent(jTxIdAluno)
                    .addComponent(jTxIdInstrutor)
                    .addComponent(jTxDataCriacao)
                    .addComponent(jTxDataValidade)
                    .addComponent(jTxObjetivo)
                    .addComponent(jScrollPaneObs))
                .addContainerGap())
        );
        jPanelCamposLayout.setVerticalGroup(
            jPanelCamposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelCamposLayout.createSequentialGroup()
                .addGroup(jPanelCamposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(lblIdFicha).addComponent(jTxIdFicha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelCamposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(lblIdAluno).addComponent(jTxIdAluno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelCamposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(lblIdInstrutor).addComponent(jTxIdInstrutor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelCamposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(lblDataCriacao).addComponent(jTxDataCriacao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelCamposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(lblDataValidade).addComponent(jTxDataValidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelCamposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(lblObjetivo).addComponent(jTxObjetivo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelCamposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(lblObservacoes).addComponent(jScrollPaneObs, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        // Layout do Painel de Exercícios
        javax.swing.GroupLayout jPanelExerciciosLayout = new javax.swing.GroupLayout(jPanelExercicios);
        jPanelExercicios.setLayout(jPanelExerciciosLayout);
        jPanelExerciciosLayout.setHorizontalGroup(
            jPanelExerciciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelExerciciosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelExerciciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPaneTabela)
                    .addGroup(jPanelExerciciosLayout.createSequentialGroup()
                        .addComponent(jBAdicionarExercicio)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jBRemoverExercicio)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanelExerciciosLayout.setVerticalGroup(
            jPanelExerciciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelExerciciosLayout.createSequentialGroup()
                .addGroup(jPanelExerciciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jBAdicionarExercicio)
                    .addComponent(jBRemoverExercicio))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPaneTabela, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                .addContainerGap())
        );
        
        jPanelBotoesPrincipais.add(jBEditarFF);
        jPanelBotoesPrincipais.add(jBExcluirFF);
        jPanelBotoesPrincipais.add(jBFecharFF);
        jPanelBotoesPrincipais.add(jBSalvarFF);

        // Layout Geral da Janela
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
                    .addComponent(jPanelCampos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanelExercicios, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanelBotoesPrincipais, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanelCampos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanelExercicios, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanelBotoesPrincipais, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        
        pack();
    }                        

    // --- Métodos de Ação ---
    private void jBAdicionarExercicioActionPerformed(java.awt.event.ActionEvent evt) {
        fichaController.adicionarExercicioNaTabela();
    }
    private void jBRemoverExercicioActionPerformed(java.awt.event.ActionEvent evt) {
        fichaController.removerExercicioDaTabela();
    }
    private void jBSalvarFFActionPerformed(java.awt.event.ActionEvent evt) {
        fichaController.salvarFichaCompleta();
    }
    private void jBFecharFFActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
    }
    private void jBEditarFFActionPerformed(java.awt.event.ActionEvent evt) {
        // A lógica de editar uma ficha completa é mais complexa e pode ser implementada no futuro
        JOptionPane.showMessageDialog(this, "Funcionalidade de edição ainda não implementada.");
    }
    private void jBExcluirFFActionPerformed(java.awt.event.ActionEvent evt) {
        // A lógica de exclusão aqui deve ser tratada pelo controller
        // fichaController.excluirFicha();
        JOptionPane.showMessageDialog(this, "Funcionalidade de exclusão ainda não implementada.");
    }

    // --- Declaração de Variáveis ---
    private JButton jBAdicionarExercicio;
    private JButton jBEditarFF;
    private JButton jBExcluirFF;
    private JButton jBFecharFF;
    private JButton jBRemoverExercicio;
    private JButton jBSalvarFF;
    private JLabel lblDataCriacao;
    private JLabel lblDataValidade;
    private JLabel lblIdAluno;
    private JLabel lblIdFicha;
    private JLabel lblIdInstrutor;
    private JLabel lblObjetivo;
    private JLabel lblObservacoes;
    private JLabel lblTitulo;
    private JPanel jPanelBotoesPrincipais;
    private JPanel jPanelCampos;
    private JPanel jPanelExercicios;
    private JScrollPane jScrollPaneObs;
    private JScrollPane jScrollPaneTabela;
    private JTable jTabelaExercicios;
    private JTextArea jTaObservacoes;
    private JTextField jTxDataCriacao;
    private JTextField jTxDataValidade;
    private JTextField jTxIdAluno;
    private JTextField jTxIdFicha;
    private JTextField jTxIdInstrutor;
    private JTextField jTxObjetivo;
}