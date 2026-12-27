package source.ihm.edition;


import source.Controleur;

import javax.swing.*;

import java.awt.Graphics;

public class PanelEdition extends JPanel
{

	/* ---------- Associations ---------- */
	
	private Controleur   ctrl;
	private FrameEdition frameMere;

	/* ----------- Composants ----------- */

	public PanelEdition(Controleur ctrl, FrameEdition frameMere)
	{
		this.ctrl      = ctrl;
		this.frameMere = frameMere;

	}

	@Override
	public void paintComponent(Graphics g)
	{
		super.paintComponent(g);

		int imageW = this.getWidth () / 3;
		int imageH = this.getHeight() / 3;

		for (int x = 0; x < this.getWidth(); x += imageW)
			for (int y = 0; y < this.getHeight(); y += imageH)

				g.drawImage(FrameEdition.getImageFond(), x, y, imageW, imageH, this);

	}
	
}
