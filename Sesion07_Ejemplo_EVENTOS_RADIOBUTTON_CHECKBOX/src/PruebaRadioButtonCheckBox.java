import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

class VentanaInicio extends JFrame implements ActionListener{

	private JRadioButton radioMillas, radioPies, radioPulgadas;
	private JCheckBox checkTodos;
	private JLabel txtKM;
	private JTextField cajaKM, cajaResultadoMillas, cajaResultadoPies, cajaResultadoPulgadas;

	private JButton btnConvertir;
	
	private ConversorDistancias conversor;
	
	public VentanaInicio() {

		conversor = new ConversorDistancias();

		getContentPane().setLayout(new FlowLayout());
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setTitle("Conversor Distancias");
		setSize(350, 200);
		setLocationRelativeTo(null);
		
		txtKM = new JLabel("Ingresa KILOMETROS: ");
		add(txtKM);
		
		cajaKM = new JTextField("0", 10);
		cajaKM.setHorizontalAlignment(JTextField.RIGHT);
		add(cajaKM);
		
		checkTodos = new JCheckBox(" TODOS ");
		add(checkTodos);
		
		ButtonGroup bg = new ButtonGroup();
		
		radioMillas = new JRadioButton("Millas");
		add(radioMillas);
		bg.add(radioMillas);
		cajaResultadoMillas = new JTextField(8);
		add(cajaResultadoMillas);
		
		radioPies = new JRadioButton("Pies");
		add(radioPies);
		bg.add(radioPies);
		cajaResultadoPies = new JTextField(8);
		add(cajaResultadoPies);
		
		radioPulgadas = new JRadioButton("Pulgadas");
		add(radioPulgadas);
		bg.add(radioPulgadas);
		cajaResultadoPulgadas = new JTextField(8);
		add(cajaResultadoPulgadas);
		
		btnConvertir = new JButton("Convertir");
		add(btnConvertir);
		btnConvertir.addActionListener(this);

		setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		if(e.getSource() == btnConvertir) {

			try {

				double km = Double.parseDouble(cajaKM.getText());

				if(checkTodos.isSelected()) {

					double millas = conversor.kilometrosAMillas(km);
					millas = Math.round(millas * 100.0) / 100.0;
					cajaResultadoMillas.setText(String.valueOf(millas));

					double pies = conversor.kilometrosAPies(km);
					pies = Math.round(pies * 100.0) / 100.0;
					cajaResultadoPies.setText(String.valueOf(pies));

					double pulgadas = conversor.kilometrosAPulgadas(km);
					pulgadas = Math.round(pulgadas * 100.0) / 100.0;
					cajaResultadoPulgadas.setText(String.valueOf(pulgadas));
				}
				else {

					if(radioMillas.isSelected()) {

						double millas = conversor.kilometrosAMillas(km);
						millas = Math.round(millas * 100.0) / 100.0;
						cajaResultadoMillas.setText(String.valueOf(millas));
					}

					if(radioPies.isSelected()) {

						double pies = conversor.kilometrosAPies(km);
						pies = Math.round(pies * 100.0) / 100.0;
						cajaResultadoPies.setText(String.valueOf(pies));
					}

					if(radioPulgadas.isSelected()) {

						double pulgadas = conversor.kilometrosAPulgadas(km);
						pulgadas = Math.round(pulgadas * 100.0) / 100.0;
						cajaResultadoPulgadas.setText(String.valueOf(pulgadas));
					}
				}

			} catch(NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "Ingrese un numero valido");
			}
		}
	}
}
		
public class PruebaRadioButtonCheckBox {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				new VentanaInicio();
			}
		});
	}

}
