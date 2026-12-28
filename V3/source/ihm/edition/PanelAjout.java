package source.ihm.edition;

import source.Controleur;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.*;

import javax.swing.*;

public class PanelAjout extends JPanel implements ActionListener
{
	private Controleur   ctrl;
	private FrameEdition frameMere;

	/* ----------- Composants ----------- */

	private JToggleButton[] tabTglBtn;


	public PanelAjout(Controleur ctrl, FrameEdition frameMere)
	{
		JPanel panelNord;

		ButtonGroup btgEquipe;

		this.ctrl      = ctrl;
		this.frameMere = frameMere;

		this.setLayout(new BorderLayout() );

		// Permet d'ajouter un écart entre les bordures du panel et ses composants
		this.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0)); // haut, gauche, bas, droite

		/* ---------------------------------- */
		/*       Création des composants      */
		/* ---------------------------------- */

		panelNord = new JPanel();

		btgEquipe = new ButtonGroup();

		this.tabTglBtn = new JToggleButton[this.ctrl.getEnsEquipe().size() ];

		for (String nomEquipe : this.ctrl.getEnsEquipe() )
		{

			JToggleButton tglBtnTemp = new JToggleButton();

			tglBtnTemp.setIcon
			(
				new ImageIcon(FrameEdition.LIEN_SPRITES + "equipe_"+ nomEquipe + "/types_cellule/classique/niveau_1.png") 
			);

			tglBtnTemp.setText(nomEquipe);

			tglBtnTemp.setPreferredSize(new Dimension(100,115) );
			tglBtnTemp.setContentAreaFilled(false);
			tglBtnTemp.setOpaque           (false);
			tglBtnTemp.setBorderPainted    (false);
			tglBtnTemp.setFocusPainted     (false);


			tglBtnTemp.setVerticalTextPosition(SwingConstants.BOTTOM);
			tglBtnTemp.setHorizontalTextPosition(SwingConstants.CENTER);
			
			this.tabTglBtn[this.ctrl.getEnsEquipe().indexOf(nomEquipe) ] = tglBtnTemp;
		}

		/* ---------------------------------- */
		/*    Configuration des composants    */
		/* ---------------------------------- */

		/* ----- Configuration du Layout ---- */

		panelNord.setLayout(new GridBagLayout());

		GridBagConstraints gbc = new GridBagConstraints();

		gbc.gridwidth = 2;
		gbc.insets    = new Insets(10, 10, 10, 10);

		for (int cpt = 0; cpt < tabTglBtn.length; cpt++)
		{
			gbc.gridy     = cpt / 2;
			gbc.gridx     = (cpt % 2) * 2;
			gbc.gridwidth = 2;

			// le dernier, seul sur sa ligne : il occupe les 4 colonnes et se centre
			if (cpt == tabTglBtn.length - 1 && tabTglBtn.length % 2 == 1)
			{
				gbc.gridx     = 0;
				gbc.gridwidth = 4;
				gbc.anchor    = GridBagConstraints.CENTER;
			}

			btgEquipe.add(tabTglBtn[cpt]);

			/* ------- Ajout sur panelNord ------ */

			panelNord.add(tabTglBtn[cpt], gbc);
		}

		/* ---------------------------------- */
		/*    Positionnement des composants   */
		/* ---------------------------------- */


		/* ----------- PanelAjout ----------- */


		this.add(panelNord, BorderLayout.NORTH );


		/* ---------------------------------- */
		/*      Activation des composants     */
		/* ---------------------------------- */

		for (JToggleButton tglBtn : tabTglBtn) 
			tglBtn.addActionListener(this);

		this.majIHM();
		

	}

	public void majIHM()
	{
		this.revalidate();
		this.repaint();
	}


	@Override
	public void actionPerformed(ActionEvent e) 
	{
		System.out.println( ( (JToggleButton) e.getSource() ).getText() );

		//for (JToggleButton tglBtn : tabTglBtn)
		//	tglBtn.setBorderPainted(tglBtn.isSelected() );

		this.majIHM();

	}
}