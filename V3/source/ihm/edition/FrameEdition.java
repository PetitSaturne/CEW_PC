package source.ihm.edition;

import source.Controleur;


import javax.swing.*;

import java.awt.BorderLayout;

import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;


public class FrameEdition extends JFrame
{

	public static final int LARGEUR_FRAME = Toolkit.getDefaultToolkit().getScreenSize().width;
	public static final int HAUTEUR_FRAME = Toolkit.getDefaultToolkit().getScreenSize().height;

	public static final String LIEN_IMAGE   = "./source/ihm/images/fond/pattern_fog_512.png";
	public static final String LIEN_SPRITES = "./source/ihm/images/sprites/";


	private static Image imageFond;

	private Controleur ctrl;
	private MenuBarreEdit menuBarre;

	private PanelEdition panelEdition;
	private PanelAjout panelAjout;

	/* ----------- Composants ----------- */

	private JSplitPane spp;



	public FrameEdition(Controleur ctrl)
	{

		this.ctrl = ctrl;

		this.setTitle        ("Mode Édition"   );
		this.setExtendedState(JFrame.MAXIMIZED_BOTH);

		this.setSize(LARGEUR_FRAME, HAUTEUR_FRAME);	

		


		FrameEdition.imageFond = this.getToolkit().getImage (FrameEdition.LIEN_IMAGE) ;

		/* ---------------------------------- */
		/*       Création des composants      */
		/* ---------------------------------- */

		this.menuBarre = new MenuBarreEdit(ctrl, this);

		this.panelEdition = new PanelEdition(ctrl, this);
		this.panelAjout   = new PanelAjout  (ctrl, this);

		this.spp = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
		
		/* ---------------------------------- */
		/*    Configuration des composants    */
		/* ---------------------------------- */

		//this.spp.setEnabled        (false);
		this.spp.setDividerLocation( (int) (LARGEUR_FRAME * 0.75) );

		/* ---------------------------------- */
		/*    Positionnement des composants   */
		/* ---------------------------------- */

		this.spp.setLeftComponent (this.panelEdition);
		this.spp.setRightComponent(this.panelAjout  );

		this.add(this.spp, BorderLayout.CENTER);
		
		this.setJMenuBar(menuBarre);

		/* ---------------------------------- */
		/*      Activation des composants     */
		/* ---------------------------------- */

		//this.setVisible(true);

		//this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		this.addWindowListener(new GestionFermeture() );
		

	}

	public static Image getImageFond() { return FrameEdition.imageFond; }

	private class GestionFermeture extends WindowAdapter
	{
		@Override
		public void windowClosing(WindowEvent e) 
		{
			FrameEdition.this.panelAjout.retirerSelection();
			FrameEdition.this.panelAjout.majIHM();
			FrameEdition.this.ctrl.lancerFrame("Menu");
		}
	}
}

