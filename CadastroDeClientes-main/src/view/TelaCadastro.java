package view;

import java.awt.EventQueue;
import java.awt.Image;
import java.util.ArrayList;
import java.time.LocalDate;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JRadioButton;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import dao.ClienteDAO;
import model.Cliente;
import model.ClienteTableModel;
import util.DadosMockados;

import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import util.Validador;

public class TelaCadastro extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textNome;
	private JTextField textEmail;
	private JTextField textTelefone;
	private JTextField textBuscar;
	private JTextField textDataInicial;
	private JTextField textDataFinal;
	private JTable table;
	private ClienteTableModel modelo;
	private ArrayList<Cliente> clientes;
	private FileWriter fileWriter;
	private BufferedWriter bufferedWriter;
	private FileReader fileReader;
	private BufferedReader bufferedReader;
	private ClienteDAO dao;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaCadastro frame = new TelaCadastro();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	
	public TelaCadastro() {
	    dao = new ClienteDAO();
	    clientes = new ArrayList<Cliente>();

	    if (!java.beans.Beans.isDesignTime()) {
	        try {
	            modelo = new ClienteTableModel(dao.listar());
	        } catch (Exception e) {
	            modelo = new ClienteTableModel(new ArrayList<>());
	        }
	    } else {
	        modelo = new ClienteTableModel(new ArrayList<>());
	    }
		
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 737, 658);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		ImageIcon image = new ImageIcon(TelaCadastro.class.getResource("/img/cadastro.png"));
		Image imageScaled = image.getImage();
		Image novaImg = imageScaled.getScaledInstance(80, 80, java.awt.Image.SCALE_SMOOTH);
		lblNewLabel.setIcon(new ImageIcon(novaImg));
		lblNewLabel.setBounds(23, 35, 112, 92);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("CADASTRO DE CLIENTES");
		lblNewLabel_1.setFont(new Font("Dialog", Font.BOLD, 16));
		lblNewLabel_1.setBounds(280, 63, 209, 24);
		contentPane.add(lblNewLabel_1);
		
		JPanel panel = new JPanel();
		panel.setBounds(23, 127, 690, 158);
		contentPane.add(panel);
		panel.setLayout(null);
		
		textNome = new JTextField();
		textNome.setBounds(12, 29, 339, 35);
		panel.add(textNome);
		textNome.setColumns(10);
		
		textEmail = new JTextField();
		textEmail.setBounds(12, 99, 339, 35);
		panel.add(textEmail);
		textEmail.setColumns(10);
		
		textTelefone = new JTextField();
		textTelefone.setBounds(393, 29, 285, 35);
		panel.add(textTelefone);
		textTelefone.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Nome");
		lblNewLabel_2.setBounds(12, 12, 60, 17);
		panel.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("E-mail");
		lblNewLabel_3.setBounds(12, 80, 60, 17);
		panel.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Telefone");
		lblNewLabel_4.setBounds(394, 12, 60, 17);
		panel.add(lblNewLabel_4);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(new Color(255, 255, 255));
		panel_2.setBounds(393, 99, 285, 35);
		panel.add(panel_2);
		panel_2.setLayout(null);
		
		JRadioButton rdbtnMasculino = new JRadioButton("Masculino");
		rdbtnMasculino.setBackground(new Color(255, 255, 255));
		rdbtnMasculino.setBounds(0, 8, 130, 25);
		panel_2.add(rdbtnMasculino);
		
		JRadioButton rdbtnFeminino = new JRadioButton("Feminino");
		rdbtnFeminino.setBackground(new Color(255, 255, 255));
		rdbtnFeminino.setBounds(155, 8, 130, 25);
		panel_2.add(rdbtnFeminino);
		
		ButtonGroup buttonGroup = new ButtonGroup();
		buttonGroup.add(rdbtnFeminino);
		buttonGroup.add(rdbtnMasculino);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBounds(23, 299, 690, 77);
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblDe = new JLabel("De:");
		lblDe.setBounds(156, 49, 30, 27);
		panel_1.add(lblDe);

		JLabel lblAte = new JLabel("Até:");
		lblAte.setBounds(358, 49, 30, 27);
		panel_1.add(lblAte);
		
		textDataInicial = new JTextField();
		textDataInicial.setBounds(196, 49, 120, 27);
		panel_1.add(textDataInicial);

		textDataFinal = new JTextField();
		textDataFinal.setBounds(398, 49, 120, 27);
		panel_1.add(textDataFinal);
		
		JButton btnSalvar = new JButton("Salvar");
		btnSalvar.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				String nome = textNome.getText().toString();
				String email = textEmail.getText().toString();
				String telefone = textTelefone.getText().toString();
				if (!Validador.validarNome(nome)) {
				    JOptionPane.showMessageDialog(
				        TelaCadastro.this,
				        "Nome inválido!\nDigite apenas letras e espaços.",
				        "Erro",
				        JOptionPane.ERROR_MESSAGE);
				    return;
				}

				if (!Validador.validarEmail(email)) {
				    JOptionPane.showMessageDialog(
				        TelaCadastro.this,
				        "E-mail inválido!",
				        "Erro",
				        JOptionPane.ERROR_MESSAGE);
				    return;
				}

				if (!Validador.validarTelefone(telefone)) {
				    JOptionPane.showMessageDialog(
				        TelaCadastro.this,
				        "Telefone inválido!\nUse o formato:\n(69) 99999-9999",
				        "Erro",
				        JOptionPane.ERROR_MESSAGE);
				    return;
				}
				
				String sexo = rdbtnMasculino.isSelected() ? "Masculino" : "Feminino";
				if (nome.isBlank() || email.isBlank() || telefone.isBlank() 
						|| sexo.isBlank()) {
					JOptionPane.showMessageDialog(TelaCadastro.this, 
							"Preencha todos os campos", "Alerta", 
							JOptionPane.WARNING_MESSAGE);
				}else {
					Cliente cliente = new Cliente(
					        nome,
					        telefone,
					        email,
					        sexo,
					        LocalDate.now()
					);
					modelo.addCliente(cliente);					
					dao.inserir(cliente);
					JOptionPane.showMessageDialog(TelaCadastro.this, 
							"Cliente adicionado com sucesso!", "Sucesso!", 
							JOptionPane.INFORMATION_MESSAGE);
				}
				textNome.setText("");
				textTelefone.setText("");
				textEmail.setText("");
				buttonGroup.clearSelection();
				
			}
			
		});
		btnSalvar.setBounds(21, 11, 105, 27);
		panel_1.add(btnSalvar);
		
		JButton btnExcluir = new JButton("Excluir");
		btnExcluir.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent arg0) {

		        int indice = table.getSelectedRow();

		        if (indice < 0) {
		            JOptionPane.showMessageDialog(
		                TelaCadastro.this,
		                "Selecione um cliente antes de continuar.",
		                "Aviso",
		                JOptionPane.WARNING_MESSAGE
		            );
		            return;
		        }

		        Cliente cliente = modelo.getCliente(indice);
		        dao.excluir(cliente.getId());
		        modelo.removerCliente(indice);
		    }
		});
		
		btnExcluir.setBounds(146, 11, 105, 27);
		panel_1.add(btnExcluir);
		
		JButton btnBuscar = new JButton("Buscar");

		btnBuscar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {

		        String nome = textBuscar.getText();

		        ArrayList<Cliente> resultado = dao.buscarPorNome(nome);

		        if (resultado.isEmpty()) {
		            JOptionPane.showMessageDialog(
		                TelaCadastro.this,
		                "Nenhum cliente encontrado"
		            );
		        } else {
		            modelo.atualizarTabela(resultado);
		        }
		    }
		});

		btnBuscar.setBounds(271, 11, 105, 27);
		panel_1.add(btnBuscar);
		
		JButton btnFiltrar = new JButton("Filtrar");
		btnFiltrar.setBounds(21, 49, 105, 27);
		panel_1.add(btnFiltrar);
		
		btnFiltrar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {

		        try {
		            LocalDate ini = LocalDate.parse(textDataInicial.getText());
		            LocalDate fim = LocalDate.parse(textDataFinal.getText());

		            if (ini.isAfter(fim)) {
		                JOptionPane.showMessageDialog(
		                    TelaCadastro.this,
		                    "Data inicial não pode ser maior que a final"
		                );
		                return;
		            }

		            ArrayList<Cliente> resultado = dao.buscarPorPeriodo(ini, fim);

		            modelo.atualizarTabela(resultado);

		        } catch (Exception ex) {
		            JOptionPane.showMessageDialog(
		                TelaCadastro.this,
		                "Formato inválido. Use yyyy-MM-dd"
		            );
		        }
		    }
		});

		textBuscar = new JTextField();
		textBuscar.setBounds(411, 11, 269, 27);
		panel_1.add(textBuscar);
		textBuscar.setColumns(10);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(23, 395, 690, 196);
		contentPane.add(scrollPane);
		
		table = new JTable();
		
		table.setModel(modelo);
		scrollPane.setViewportView(table);
		
		JMenuBar menuBar = new JMenuBar();
		menuBar.setBounds(0, 0, 737, 23);
		contentPane.add(menuBar);
		
		JMenu mnNewMenu = new JMenu("Arquivo");
		menuBar.add(mnNewMenu);
		
		JMenuItem mntmAbrir = new JMenuItem("Abrir");
		mnNewMenu.add(mntmAbrir);
		mntmAbrir.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				JFileChooser jFileChooser = new JFileChooser();
				if (jFileChooser.showOpenDialog(TelaCadastro.this) 
						== JFileChooser.APPROVE_OPTION) {
					File file = jFileChooser.getSelectedFile();
					carregarDados(file, modelo);
						
				}
				
			}
		});
		
		JMenuItem mntmSalvar = new JMenuItem("Salvar");
		mnNewMenu.add(mntmSalvar);
		mntmSalvar.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				JFileChooser jFileChooser = new JFileChooser();
				if (jFileChooser.showSaveDialog(TelaCadastro.this) 
						== JFileChooser.APPROVE_OPTION) {
					File file = jFileChooser.getSelectedFile();
					salvarDados(file, modelo);
				}
				
			}
		});
		
		JMenuItem mntmSair = new JMenuItem("Sair");
		mntmSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				System.exit(0);
			}
		});
		mnNewMenu.add(mntmSair);
		
		
		JMenu mnNewMenuEditar = new JMenu("Editar");
		menuBar.add(mnNewMenuEditar);
		
		JMenuItem mntmAtualizar = new JMenuItem("Atualizar");
		mntmAtualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				int linha = table.getSelectedRow();
				if (linha < 0) {
					JOptionPane.showMessageDialog(TelaCadastro.this, "Selecione um cliente para atualizar!", 
							"Aviso", JOptionPane.WARNING_MESSAGE);
					return;
				}else {
					Cliente cliente = modelo.getCliente(linha);
					TelaAtualizar dialogo = new TelaAtualizar(TelaCadastro.this, cliente);
					dialogo.setVisible(true);
					if (dialogo.getClienteEditado() != null) {
						dao.atualizar(dialogo.getClienteEditado());
						modelo.atualizarTabela(dao.listar());
					}
				}
			}
		});
		mnNewMenuEditar.add(mntmAtualizar);
		
		JMenu mnFerramentas = new JMenu("Ferramentas");
		menuBar.add(mnFerramentas);
		JMenuItem mntmValidar = new JMenuItem("Validar dados");
		JMenuItem mntmExportar = new JMenuItem("Exportar relatório");
		JMenuItem mntmImportar = new JMenuItem("Importar CSV validado");

		mnFerramentas.add(mntmValidar);
		mnFerramentas.add(mntmExportar);
		mnFerramentas.add(mntmImportar);
		
		mntmValidar.addActionListener(e -> {
		    JOptionPane.showMessageDialog(this,
		        "Total de clientes: " + dao.listar().size());
		});
		
		mntmExportar.addActionListener(e -> {
		    JFileChooser fc = new JFileChooser();
		    if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
		        exportarRelatorio(fc.getSelectedFile());
		    }
		});
		
		mntmImportar.addActionListener(e -> {
		    JFileChooser fc = new JFileChooser();
		    if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
		        importarCSVValidado(fc.getSelectedFile());
		    }
		});
		
		JMenu mnNewMenu_3 = new JMenu("Sobre");
		menuBar.add(mnNewMenu_3);
	}
	
	private void carregarDados(File file, ClienteTableModel modelo) {
		if (!file.exists()) {
		    JOptionPane.showMessageDialog(
		        this,
		        "Arquivo não encontrado.",
		        "Erro",
		        JOptionPane.ERROR_MESSAGE
		    );
		    return;
		}

		if (file.length() == 0) {
		    JOptionPane.showMessageDialog(
		        this,
		        "O arquivo está vazio.",
		        "Erro",
		        JOptionPane.ERROR_MESSAGE
		    );
		    return;
		}
		try {
			fileReader = new FileReader(file);
			bufferedReader = new BufferedReader(fileReader);
			modelo.limparDados();
			bufferedReader.readLine();
			String linha = "";
			while((linha = bufferedReader.readLine()) != null) {
				String campos [] = linha.split(",");
				if (campos.length != 4) {
				    JOptionPane.showMessageDialog(
				        this,
				        "Arquivo inválido: uma das linhas possui quantidade incorreta de campos.",
				        "Erro",
				        JOptionPane.ERROR_MESSAGE
				    );
				    continue;
				}
					String nome = campos[0];
					String telefone = campos[1];
					String email = campos[2];
					String sexo = campos[3];
					Cliente cliente = new Cliente(nome, telefone, email, sexo, LocalDate.now());
					modelo.addCliente(cliente);
				}
			
		}catch (IOException e) {
		    JOptionPane.showMessageDialog(
		            this,
		            "Erro ao ler o arquivo.",
		            "Erro",
		            JOptionPane.ERROR_MESSAGE
		        );
		} finally {
			try {
				bufferedReader.close();
				fileReader.close();				
			}catch(IOException e) {
				e.printStackTrace();
			}
		}	
	}
		
	
	private void salvarDados(File file, ClienteTableModel modelo) {
		try {
			fileWriter = new FileWriter(file);
			bufferedWriter = new BufferedWriter(fileWriter);
			bufferedWriter.write("Nome,Telefone,Email,Sexo");
			bufferedWriter.newLine();
			for (int i=0; i < modelo.getRowCount(); i++) {
				String nome = (String) modelo.getValueAt(i, 0);
				String telefone = (String) modelo.getValueAt(i, 1);
				String email = (String) modelo.getValueAt(i, 2);
				String sexo = (String) modelo.getValueAt(i, 3);
				bufferedWriter.write(nome + "," + telefone + "," + email + "," + sexo);
				bufferedWriter.newLine();
			}
		}catch (IOException e) {
		    JOptionPane.showMessageDialog(
		            this,
		            "Não foi possível salvar o arquivo.",
		            "Erro",
		            JOptionPane.ERROR_MESSAGE
		        );
		    }
		}
		
	private void exportarRelatorio(File file) {
	    try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {

	        ArrayList<Cliente> lista = dao.listar();

	        int total = lista.size();
	        int masc = 0;
	        int fem = 0;

	        for (Cliente c : lista) {
	            if (c.getSexo().equalsIgnoreCase("Masculino")) masc++;
	            else fem++;
	        }

	        bw.write("RELATÓRIO DE CLIENTES");
	        bw.newLine();
	        bw.write("Data de geração: " + LocalDate.now());
	        bw.newLine();
	        bw.write("Total de clientes: " + total);
	        bw.newLine();
	        bw.write("Masculino: " + masc);
	        bw.newLine();
	        bw.write("Feminino: " + fem);
	        bw.newLine();
	        bw.write("----------------------------------");
	        bw.newLine();

	        for (Cliente c : lista) {
	            bw.write("Nome: " + c.getNome());
	            bw.newLine();
	            bw.write("Telefone: " + c.getTelefone());
	            bw.newLine();
	            bw.write("Email: " + c.getEmail());
	            bw.newLine();
	            bw.write("Sexo: " + c.getSexo());
	            bw.newLine();
	            bw.write("Data de cadastro: " + c.getDataCadastro());
	            bw.newLine();
	            bw.write("----------------------------------");
	            bw.newLine();
	        }

	        JOptionPane.showMessageDialog(this, "Relatório exportado com sucesso.");

	    } catch (Exception e) {
	        JOptionPane.showMessageDialog(this, "Erro ao exportar relatório.");
	    }
	}	

private void importarCSVValidado(File file) {

    int importados = 0;
    int rejeitados = 0;

    try (BufferedReader br = new BufferedReader(new FileReader(file))) {

        String linha = br.readLine(); // cabeçalho

        while ((linha = br.readLine()) != null) {

            String[] campos = linha.split(",");

            if (campos.length != 4) {
                rejeitados++;
                continue;
            }

            String nome = campos[0];
            String telefone = campos[1];
            String email = campos[2];
            String sexo = campos[3];

            Cliente c = new Cliente(nome, telefone, email, sexo, LocalDate.now());

            if (!Validador.validarNome(nome) ||
                !Validador.validarEmail(email) ||
                !Validador.validarTelefone(telefone)) {
                rejeitados++;
                continue;
            }

            dao.inserir(c);
            importados++;
        }

        modelo.atualizarTabela(dao.listar());

        JOptionPane.showMessageDialog(this,
                "Importação concluída.\nImportados: " + importados +
                "\nRejeitados: " + rejeitados);

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Erro ao importar CSV.");
    }
  }

private boolean validarCliente(Cliente cliente) {
    return Validador.validarNome(cliente.getNome()) &&
           Validador.validarEmail(cliente.getEmail()) &&
           Validador.validarTelefone(cliente.getTelefone());
 }
}
