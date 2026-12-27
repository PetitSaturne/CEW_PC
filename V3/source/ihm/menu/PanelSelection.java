package source.ihm.menu;

import source.Controleur;
import source.ihm.gestionSouris.*;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;

import java.awt.event.*;

import javax.swing.*;




public class PanelSelection extends JPanel implements ActionListener
{
	private Controleur ctrl;
	private FrameMenu  frameMenu;

	private JButton[] tabBtnAction;
	
	public PanelSelection(Controleur ctrl, FrameMenu frameMenu)
	{

		JPanel panelNord;
		JPanel panelSud;
		JPanel panelPrc;

		this.ctrl      = ctrl     ;
		this.frameMenu = frameMenu;

		/* ---------------------------------- */
		/*       Création des composants      */
		/* ---------------------------------- */

		this.setLayout(new GridBagLayout() );

		panelPrc  = new JPanel (new GridLayout(2,1,0,300        ) );
		panelNord = new JPanel (new GridLayout(1,2,120,0        ) );
		panelSud  = new JPanel (new FlowLayout(FlowLayout.CENTER) );

		this.tabBtnAction = new JButton[3];

		this.tabBtnAction[0] = new JButton("Mode Campagne" );
		this.tabBtnAction[1] = new JButton("Mode Édition"  );
		this.tabBtnAction[2] = new JButton("Retour au menu");

		this.tabBtnAction[0].setName("campagne");
		this.tabBtnAction[1].setName("edition" );
		this.tabBtnAction[2].setName("retour"  );

		panelNord.setOpaque(false);
		panelSud .setOpaque(false);
		panelPrc .setOpaque(false);

		for (JButton btn : tabBtnAction) 
		{
			btn.setText(btn.getText().toUpperCase() );
			btn.setPreferredSize(new Dimension(200,40) );
		}

		/* ---------------------------------- */
		/*    Configuration des composants    */
		/* ---------------------------------- */

		

		/* ---------------------------------- */
		/*    Positionnement des composants   */
		/* ---------------------------------- */

		panelNord.add(this.tabBtnAction[0]);
		panelNord.add(this.tabBtnAction[1]);
		
		panelSud.add(this.tabBtnAction[2] );

		panelPrc.add(panelNord);
		panelPrc.add(panelSud);
		
		this.add(panelPrc, new GridBagConstraints() );

		/* ---------------------------------- */
		/*      Activation des composants     */
		/* ---------------------------------- */

		for (JButton btn : tabBtnAction) 
			btn.addActionListener(this);

		/* --------- Gestion souris --------- */

		GererSouris gereSouris = new GererSelection(this, this.tabBtnAction);
		
	}

	@Override
	public void actionPerformed(ActionEvent e) 
	{
		if (e.getSource() == this.tabBtnAction[0] ) this.ctrl.lancerFrame      ("Jeu"    );
		if (e.getSource() == this.tabBtnAction[1] ) this.ctrl.lancerFrame      ("Edition");
		if (e.getSource() == this.tabBtnAction[2] ) this.frameMenu.changerPanel(this     );
		
	}

	@Override
	public void paintComponent(Graphics g)
	{

		super.paintComponent(g);

		g.drawImage(FrameMenu.getImageFond(), 0, 0, this.getWidth(), this.getWidth(), this);

		g.setColor(Color.RED);
	}

	

}