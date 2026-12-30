package source.ihm.edition;

import javax.swing.*;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Insets;
import java.awt.RenderingHints;

import source.Controleur;

public abstract class PanelAjoutElement extends JPanel
{

	protected Controleur   ctrl;
	protected FrameEdition frameMere;

	public PanelAjoutElement( Controleur ctrl, FrameEdition frameMere)
	{
		this.ctrl      = ctrl;
		this.frameMere = frameMere;

	}

	public abstract void majIHM();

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

	protected JPanel configLignes(JPanel panel, JToggleButton[] tab, ButtonGroup btg, int... parLigne)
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

	protected JToggleButton configTglBtn(int tailleSelection, Image sprite)
	{
		return this.configTglBtn(tailleSelection, sprite, 1.0, 0.0);
	}

	protected JToggleButton configTglBtn(int tailleSelection, Image sprite, double echelleAnneau, double decalageY)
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

			// Anneau : centré sur la zone de l'icône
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
