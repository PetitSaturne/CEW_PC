package source.ihm.edition;

import source.Controleur;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.*;


import javax.swing.*;


public class PanelAjout extends JPanel implements ActionListener
{
	private Controleur   ctrl;
	private FrameEdition frameMere;

	/* ------------ Selection ----------- */

	private JToggleButton equipeSelectionnee;

	/* ----- Composants Objets autre ---- */

	private JPanel panelObjets;

	/* ------- Composants Cellules ------ */

	private JPanel panelCellule;

	private JPanel panelNord;
	private JPanel panelCentre;

	private JScrollPane spPanel;

	private JToggleButton[] tabTglEquipe;
	private ButtonGroup     btgEquipe;

	private JToggleButton[] tabTglCellule;
	private ButtonGroup     btgCellule;


	public PanelAjout(Controleur ctrl, FrameEdition frameMere)
	{

		this.ctrl      = ctrl;
		this.frameMere = frameMere;

		this.setLayout(new BorderLayout() );

		// Permet d'ajouter un écart entre les bordures du panel et ses composants
		//this.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0)); // haut, gauche, bas, droite

		/* ---------------------------------- */
		/*       Création des composants      */
		/* ---------------------------------- */


		this.panelCellule    = new JPanel(new BorderLayout() );

		this.panelNord   = new JPanel();
		this.panelCentre = new JPanel();

		this.spPanel = new JScrollPane();

		this.btgEquipe     = new ButtonGroup();
		this.tabTglEquipe  = new JToggleButton[this.ctrl.getEnsEquipe().length ];

		this.btgCellule    = new ButtonGroup();
		this.tabTglCellule = new JToggleButton[5];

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


		this.spPanel.setViewportView(this.panelCellule);
		this.spPanel.setOpaque      (false        );
		this.spPanel.getViewport    (             ).setOpaque(false);
		this.spPanel.setBorder      (null         );
		

		this.spPanel.getHorizontalScrollBar().setBlockIncrement(30);
		this.spPanel.getHorizontalScrollBar().setUnitIncrement (30);

		this.spPanel.getVerticalScrollBar  ().setBlockIncrement(30);
		this.spPanel.getVerticalScrollBar  ().setUnitIncrement (30);

		this.spPanel.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
		this.spPanel.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

		this.panelCellule   .setOpaque(false);
		this.panelNord      .setOpaque(false);
		this.panelCentre    .setOpaque(false);

		this.panelNord = this.configLignes(this.panelNord, this.tabTglEquipe, this.btgEquipe, 2, 2, 1);


		/* ---------------------------------- */
		/*    Positionnement des composants   */
		/* ---------------------------------- */

		this.spPanel.add(this.panelNord);

		/* ------------ panelCellule ------------ */

		this.panelCellule.add(this.panelNord, BorderLayout.NORTH);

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
			this.panelCellule.remove(this.panelCentre);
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

				tglBtnTemp = this.configTglBtn(tailleSelection, sprite, echelle, decalageY);

				tglBtnTemp.setText(this.ctrl.getEnsType()[cpt] );
				this.tabTglCellule[cpt] = tglBtnTemp;

			}
			
			this.panelCentre = this.configLignes(this.panelCentre, this.tabTglCellule, this.btgCellule, 3, 2);

			this.panelCellule.add(this.panelCentre, BorderLayout.CENTER);
		}

		else 
		{
			this.panelCellule.remove(this.panelCentre);
			this.frameMere.setTailleSplitPane( (int) (FrameEdition.TAILLE_SP_ETENDU) );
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

	@Override
	public void paintComponent(Graphics g)
	{
		super.paintComponent(g);

		Graphics2D g2 = (Graphics2D) g;

		int imageW = this.getWidth () / 2;
		int imageH = this.getHeight() / 2;

		if (imageW > 0 && imageH > 0)

			for (int x = 0; x < this.getWidth(); x += imageW)
				for (int y = 0; y < this.getHeight(); y += imageH)

				g2.drawImage(FrameEdition.getImageFond(), x, y, imageW, imageH, this);

	}

	private JPanel configLignes(JPanel panel, JToggleButton[] tab, ButtonGroup btg, int... parLigne)
	{
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

		int indice = 0;

		for (int nbLigne : parLigne)
		{
			JPanel ligne = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10) );
			ligne.setOpaque(false);

			for (int cpt = 0; cpt < nbLigne && indice < tab.length; cpt++)
			{
				btg  .add(tab[indice]);
				ligne.add(tab[indice]);
				
				indice++;
			}

			panel.add(ligne);
		}

		return panel;
	}

	private JToggleButton configTglBtn(int tailleSelection, Image sprite)
	{
		return this.configTglBtn(tailleSelection, sprite, 1.0, 0.0);
	}

	private JToggleButton configTglBtn(int tailleSelection, Image sprite, double echelleAnneau, double decalageY)
	{

		Image selection = new ImageIcon(FrameEdition.LIEN_SPRITES + "autre/select1.png").getImage();

		JToggleButton tglBtnTemp = new JToggleButton();

		/* --- Apparence du JToggleButton --- */

		tglBtnTemp.setMargin       (new Insets(0,0,0,0                                      ) );  
		tglBtnTemp.setPreferredSize(new Dimension(tailleSelection + 20, tailleSelection + 40) );
		tglBtnTemp.setContentAreaFilled(false);
		tglBtnTemp.setOpaque           (false);
		tglBtnTemp.setBorderPainted    (false);
		tglBtnTemp.setFocusPainted     (false);

		/* ------- Apparence du texte ------- */

		tglBtnTemp.setForeground(Color.WHITE);

		tglBtnTemp.setVerticalTextPosition  (SwingConstants.BOTTOM);
		tglBtnTemp.setHorizontalTextPosition(SwingConstants.CENTER);

		/* ----- Gestion de la selection ---- */

		tglBtnTemp.setIcon        
		(new IconeSuperposee(null     , sprite, tailleSelection, tailleSelection, echelleAnneau, decalageY) );

		tglBtnTemp.setSelectedIcon
		(new IconeSuperposee(selection, sprite, tailleSelection, tailleSelection, echelleAnneau, decalageY) );

		return tglBtnTemp;

	}
	/* ---------------------------------- */
	/*        Option séléction n°1        */
	/* ---------------------------------- */

	private class IconeSuperposee implements Icon
	{
		private Image  fond;     // l'anneau de sélection (null si non sélectionné)
		private Image  sprite;
		private int    largeur;
		private int    hauteur;
		private double echelleAnneau;
		private double decalageY;

		public IconeSuperposee(Image fond, Image sprite, int largeur, int hauteur, double echelleAnneau, double decalageY)
		{
			this.fond          = fond;
			this.sprite        = sprite;
			this.largeur       = largeur;
			this.hauteur       = hauteur;
			this.echelleAnneau = echelleAnneau;
			this.decalageY     = decalageY;
		}

		@Override 
		public int getIconWidth () { return this.largeur; }

		@Override 
		public int getIconHeight() { return this.hauteur; }

		@Override
		public void paintIcon(Component c, Graphics g, int x, int y)
		{
			Graphics2D g2 = (Graphics2D) g.create(); // copie : l'état de g reste intact

			g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
								RenderingHints.VALUE_INTERPOLATION_BILINEAR);

			// Anneau : centré sur la zone de l'icône, puis tourné
			if (this.fond != null)
			{
				int d = (int) (this.largeur * this.echelleAnneau);
				
				g2.drawImage(this.fond, x + (this.largeur - d) / 2, y + (this.hauteur - d) / 2 + 1, d, d, c);
			}
			

			// Sprite centré, sans rotation

			int sw = this.sprite.getWidth (c);
			int sh = this.sprite.getHeight(c);
			int dy = (int) (sh * this.decalageY);

			g2.drawImage(this.sprite, x + (this.largeur - sw) / 2, y + (this.hauteur - sh) / 2 + dy, c);
			
			g2.dispose();
		}

		
	}
}