package source.ihm.edition;

import source.Controleur;

import java.awt.BorderLayout;
import java.awt.Image;

import javax.swing.*;
import java.awt.event.*;



public class PanelAjoutCellule extends PanelAjoutElement implements ActionListener
{


	private JToggleButton equipeSelectionnee;

	/* ----------- Composants ----------- */
	private JPanel panelPrc;

	private JPanel panelNord;
	private JPanel panelCentre;

	private JScrollPane spPanel;

	private JToggleButton[] tabTglEquipe;
	private ButtonGroup     btgEquipe;

	private JToggleButton[] tabTglCellule;
	private ButtonGroup     btgCellule;

	public PanelAjoutCellule(Controleur ctrl, FrameEdition frameMere)
	{
		super(ctrl, frameMere);
		this.setLayout(new BorderLayout());

		/* ---------------------------------- */
		/*       Création des composants      */
		/* ---------------------------------- */

		this.panelPrc    = new JPanel(new BorderLayout() );

		this.panelNord   = new JPanel();
		this.panelCentre = new JPanel();

		this.spPanel = new JScrollPane();

		this.btgEquipe     = new ButtonGroup();
		this.tabTglEquipe  = new JToggleButton[this.ctrl.getEnsEquipe().length ];

		this.btgCellule    = new ButtonGroup();
		this.tabTglCellule = new JToggleButton[this.ctrl.getEnsType().length];

		/* ------------- Equipes ------------ */

		for (int cpt = 0; cpt < this.ctrl.getEnsEquipe().length; cpt++) 	
		{

			Image sprite;

			JToggleButton tglBtnTemp;

			int tailleSelection = 120; // à ajuster

			sprite    = new ImageIcon(FrameEdition.LIEN_SPRITES + "equipe_" + this.ctrl.getEnsEquipe()[cpt]
                             + "/types_cellule/classique/niveau_1.png").getImage();
			
			tglBtnTemp = this.configTglBtn(tailleSelection, sprite);
			tglBtnTemp.setText(this.ctrl.getEnsEquipe()[cpt]);

			this.tabTglEquipe[cpt] = tglBtnTemp;
		}

		/* ---------- Types Cellule --------- */

		for (int cpt = 0; cpt < tabTglCellule.length; cpt++) 
			this.tabTglCellule[cpt] = new JToggleButton();
		
		/* ---------------------------------- */
		/*    Configuration des composants    */
		/* ---------------------------------- */

		/* ----- Configuration du Layout ---- */


		this.spPanel.setViewportView(this.panelPrc);
		this.spPanel.setOpaque      (false        );
		this.spPanel.getViewport    (             ).setOpaque(false);
		this.spPanel.setBorder      (null         );
		

		this.spPanel.getHorizontalScrollBar().setBlockIncrement(30);
		this.spPanel.getHorizontalScrollBar().setUnitIncrement (30);

		this.spPanel.getVerticalScrollBar  ().setBlockIncrement(30);
		this.spPanel.getVerticalScrollBar  ().setUnitIncrement (30);

		this.spPanel.setVerticalScrollBarPolicy  (JScrollPane.VERTICAL_SCROLLBAR_NEVER  );
		this.spPanel.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

		this.panelPrc   .setOpaque(false);
		this.panelNord  .setOpaque(false);
		this.panelCentre.setOpaque(false);

		this.panelNord = this.configLignes(this.panelNord, this.tabTglEquipe, this.btgEquipe, 2, 2, 1);


		/* ---------------------------------- */
		/*    Positionnement des composants   */
		/* ---------------------------------- */

		/* ------------ panelPrc ------------ */

		this.panelPrc.add(this.panelNord, BorderLayout.NORTH);

		/* ----------- PanelAjout ----------- */

		this.add(this.spPanel, BorderLayout.CENTER );


		/* ---------------------------------- */
		/*      Activation des composants     */
		/* ---------------------------------- */

		for (JToggleButton tglBtn : tabTglEquipe) 
			tglBtn.addActionListener(this);


	}

	public void majIHM()
	{


		if (this.equipeSelectionnee != null )
		{
			this.frameMere.setTailleSplitPane(FrameEdition.TAILLE_SP_ETENDU);
			this.panelPrc.remove(this.panelCentre);
			this.panelCentre.removeAll();

			for (JToggleButton tglCellule : tabTglCellule) 
				this.btgCellule.remove(tglCellule);
				
			

			for (int cpt = 0; cpt < this.ctrl.getEnsType().length; cpt++) 	
			{

				Image sprite;

				JToggleButton tglBtnTemp = this.tabTglCellule[cpt];

				int tailleSelection = 120; // à ajuster

				String fichierCellule = (FrameEdition.LIEN_SPRITES + "equipe_"           + 
				    this.equipeSelectionnee.getText().toLowerCase() + 
					"/types_cellule/" + this.ctrl.getEnsType()[cpt].toLowerCase() + "/niveau_1.png");

				if (fichierCellule.contains("é") ) fichierCellule = fichierCellule.replace('é', 'e');

				sprite = new ImageIcon
				(
					fichierCellule

				).getImage();


				// Permet de changer légèrement la façon dont l'anneau affiché
				// en fonction du type de cellule sélectionné

				double echelle   = 1.0;
				double decalageY = 0.0;

				switch (this.ctrl.getEnsType()[cpt].toLowerCase())
				{
					// Décale un peu vers le bas du fait que ça soit un triangle
					case "attaque"        -> decalageY = -1.0 / 6;	

					// Aggrandi un peu l'anneau car la forme d'origine touche les bords
					case "défense","bonus" -> echelle   = 1.10;		
				}

				tglBtnTemp = super.configTglBtn(tailleSelection, sprite, echelle, decalageY);

				tglBtnTemp.setText(this.ctrl.getEnsType()[cpt] );
				this.tabTglCellule[cpt] = tglBtnTemp;

			}
			
			this.panelCentre = this.configLignes(this.panelCentre, this.tabTglCellule, this.btgCellule, 3, 2);

			this.panelPrc.add(this.panelCentre, BorderLayout.CENTER);
		}

		else 
		{
			this.panelPrc.remove(this.panelCentre);
			this.frameMere.setTailleSplitPane( (int) (FrameEdition.TAILLE_SP_STANDARD) );
		}
		

		this.revalidate();
		this.repaint   ();
	}

	public void retirerSelection()
	{
		this.btgEquipe.clearSelection();
		this.equipeSelectionnee = null;

	}

	@Override
	public void actionPerformed(ActionEvent e) 
	{

		JToggleButton clic = (JToggleButton) e.getSource();

		if (clic == this.equipeSelectionnee) this.retirerSelection();
		else                                 this.equipeSelectionnee = clic;
	
		this.majIHM();

	}



}
