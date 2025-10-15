package view;

import util.Relatorios;
import Dao.AlunoDAO;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener; // Import added
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Aluno;
import util.Relatorios; // Assuming Relatorios class is in this package or properly imported

/**
 *
 * @author P3nido
 */
public class AlunoListagem extends javax.swing.JInternalFrame {

    public AlunoListagem() {
        initComponents();
        // Logo ao criar a tela, chama o método para carregar os dados na tabela
        carregarAlunosNaTabela();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTAlunos = new javax.swing.JTable();
        jFecharAL = new javax.swing.JButton();
        jExportarAL = new javax.swing.JButton(); // Declaring the new button

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setTitle("Listagem de Alunos");

        jTAlunos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                //cabeçalhos das colunas
                "ID", "Nome", "CPF", "Telefone", "E-mail", "Data de Matrícula"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTAlunos);
        if (jTAlunos.getColumnModel().getColumnCount() > 0) {
            jTAlunos.getColumnModel().getColumn(0).setPreferredWidth(40);
            jTAlunos.getColumnModel().getColumn(1).setPreferredWidth(200);
            jTAlunos.getColumnModel().getColumn(2).setPreferredWidth(120);
            jTAlunos.getColumnModel().getColumn(3).setPreferredWidth(120);
            jTAlunos.getColumnModel().getColumn(4).setPreferredWidth(200);
            jTAlunos.getColumnModel().getColumn(5).setPreferredWidth(120);
        }

        jFecharAL.setText("FECHAR");
        jFecharAL.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jFecharALActionPerformed(evt);
            }
        });

        // Configure the new Export button
        jExportarAL.setText("EXPORTAR");
        jExportarAL.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Action for the export button
                btnListarAlunosActionPerformed(e);
            }
        });
        
        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 788, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                // Adjusting horizontal group to place buttons side-by-side
                .addGap(250, 250, 250) // Adjust this value to center both buttons
                .addComponent(jExportarAL, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20) // Space between buttons
                .addComponent(jFecharAL, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 379, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE) // Use BASLINE for vertical alignment
                    .addComponent(jFecharAL, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jExportarAL, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(18, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>

    private void jFecharALActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
    }
    
    private void btnListarAlunosActionPerformed(java.awt.event.ActionEvent evt) {                                               
        try {
            // Chama o método estático da classe Relatorios
            // 1º argumento: O nome do arquivo .jasper (sem a extensão)
            // 2º argumento: null, porque não há parâmetros
            Relatorios.gerarRelatorio("Lista_Alunos", null);

        } catch (Exception e) {
            // Mostra uma mensagem de erro amigável para o usuário
            JOptionPane.showMessageDialog(
                this, // 'this' se refere ao JFrame atual
                "Ocorreu um erro ao gerar o relatório:\n" + e.getMessage(), 
                "Erro", 
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void carregarAlunosNaTabela() {
        // Puxa os dados do DAO
        AlunoDAO dao = new AlunoDAO();
        //Busca os dados do banco
        List<Aluno> alunos = dao.findAll();
        //Pega o modelo da tabela
        DefaultTableModel model = (DefaultTableModel) jTAlunos.getModel();
        //Limpa pra nao ter duplicacao
        model.setRowCount(0);
        //tera sobre a lista de alunos e adiciona cada um como uma nova linha
        for (Aluno aluno : alunos) {
            model.addRow(new Object[]{
                aluno.getId_aluno(),
                aluno.getNome(),
                aluno.getCpf(),
                aluno.getTelefone(),
                aluno.getEmail(),
                aluno.getData_matricula()
            });
        }
    }

    private javax.swing.JButton jFecharAL;
    private javax.swing.JButton jExportarAL; // New button declaration
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTAlunos;
}