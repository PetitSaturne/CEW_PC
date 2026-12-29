package source.ihm.edition;

import source.Controleur;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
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

	/* ----------- Composants ----------- */

	
	private JPanel panelNord;
	private JPanel panelCentre;

	private JToggleButton[] tabTglEquipe;
	private ButtonGroup btgEquipe;

	private JToggleButton[] tabTglCellule;


	public PanelAjout(Controleur ctrl, FrameEdition frameMere)
	{


		this.ctrl      = ctrl;
		this.frameMere = frameMere;

		this.setLayout(new BorderLayout() );

		// Permet d'ajouter un écart entre les bordures du panel et ses composants
		this.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0)); // haut, gauche, bas, droite

		/* ---------------------------------- */
		/*       Création des composants      */
		/* ---------------------------------- */

		this.panelNord   = new JPanel();
		this.panelCentre = new JPanel();

		this.btgEquipe = new ButtonGroup();

		this.tabTglEquipe  = new JToggleButton[this.ctrl.getEnsEquipe().size() ];
		this.tabTglCellule = new JToggleButton[5];

		for (String nomEquipe : this.ctrl.getEnsEquipe() )
		{

			Image sprite;
			Image selection;

			int tailleSelection = 120; // à ajuster

			JToggleButton tglBtnTemp = new JToggleButton();

			/* --- Apparence du JToggleButton --- */

			sprite = new ImageIcon(FrameEdition.LIEN_SPRITES + "equipe_" + nomEquipe
                             + "/types_cellule/classique/niveau_1.png").getImage();

			selection = new ImageIcon(FrameEdition.LIEN_SPRITES + "autre/select1.png").getImage();

			tglBtnTemp.setMargin       (new Insets(0,0,0,0                                      ) );  
			tglBtnTemp.setPreferredSize(new Dimension(tailleSelection + 20, tailleSelection + 40) );
			tglBtnTemp.setContentAreaFilled(false);
			tglBtnTemp.setOpaque           (false);
			tglBtnTemp.setBorderPainted    (false);
			tglBtnTemp.setFocusPainted     (false);

			tglBtnTemp.setIcon        (new IconeSuperposee(null     , sprite, tailleSelection, tailleSelection) );
			tglBtnTemp.setSelectedIcon(new IconeSuperposee(selection, sprite, tailleSelection, tailleSelection) );

			/* ------- Apparence du texte ------- */

			tglBtnTemp.setText(nomEquipe);
			tglBtnTemp.setForeground(Color.WHITE);

			tglBtnTemp.setVerticalTextPosition  (SwingConstants.BOTTOM);
			tglBtnTemp.setHorizontalTextPosition(SwingConstants.CENTER);

			/* ----- Gestion de la selection ---- */

			this.tabTglEquipe[this.ctrl.getEnsEquipe().indexOf(nomEquipe) ] = tglBtnTemp;
		}

		/* ---------------------------------- */
		/*    Configuration des composants    */
		/* ---------------------------------- */

		/* ----- Configuration du Layout ---- */

		this.panelNord.setLayout(new GridBagLayout());
		this.panelNord.setOpaque(false);

		GridBagConstraints gbc = new GridBagConstraints();

		gbc.gridwidth = 2;
		gbc.insets    = new Insets(10, 10, 10, 10);

		for (int cpt = 0; cpt < tabTglEquipe.length; cpt++)
		{
			gbc.gridy     =  cpt / 2;
			gbc.gridx     = (cpt % 2) * 2;
			gbc.gridwidth = 2;

			// le dernier, seul sur sa ligne : il occupe les 4 colonnes et se centre
			if (cpt == tabTglEquipe.length - 1 && tabTglEquipe.length % 2 == 1)
			{
				gbc.gridx     = 0;
				gbc.gridwidth = 4;
				gbc.anchor    = GridBagConstraints.CENTER;
			}

			this.btgEquipe.add(tabTglEquipe[cpt]);

			/* ------- Ajout sur panelNord ------ */

			this.panelNord.add(tabTglEquipe[cpt], gbc);
		}

		

		/* ---------------------------------- */
		/*    Positionnement des composants   */
		/* ---------------------------------- */


		/* ----------- PanelAjout ----------- */


		this.add(this.panelNord, BorderLayout.NORTH );


		/* ---------------------------------- */
		/*      Activation des composants     */
		/* ---------------------------------- */

		for (JToggleButton tglBtn : tabTglEquipe) 
			tglBtn.addActionListener(this);

		this.majIHM();
		

	}

	public void majIHM()
	{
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

		int imageW = this.panelNord.getWidth () / 2;
		int imageH = this.panelNord.getHeight() / 2;

		for (int x = 0; x < this.getWidth(); x += imageW)
			for (int y = 0; y < this.getHeight(); y += imageH)

			g2.drawImage(FrameEdition.getImageFond(), x, y, imageW, imageH, this);

		
		//this.panelNord.setBackground( new Color(93, 13, 147) );

	}

	/* ---------------------------------- */
	/*        Option séléction n°1        */
	/* ---------------------------------- */

	private class IconeSuperposee implements Icon
	{
		private Image fond;     // l'anneau de sélection (null si non sélectionné)
		private Image sprite;
		private int   largeur;
		private int   hauteur;


		public IconeSuperposee(Image fond, Image sprite, int largeur, int hauteur)
		{
			this.fond    = fond;
			this.sprite  = sprite;
			this.largeur = largeur;
			this.hauteur = hauteur;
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
				g2.drawImage(this.fond, x, y +1, this.largeur, this.hauteur, c);
			

			// Sprite centré, sans rotation

			int sw = this.sprite.getWidth (c);
			int sh = this.sprite.getHeight(c);
			g2.drawImage(this.sprite, x + (this.largeur - sw) / 2, y + (this.hauteur - sh) / 2, c);

			g2.dispose();
		}

		
	}
}