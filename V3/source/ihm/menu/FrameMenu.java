package source.ihm.menu;

import source.Controleur;

import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.*;


public class FrameMenu extends JFrame
{

	public static final String LIEN_IMAGE = "./source/ihm/images/fond/fond1.png";
	
	private static Image imageFond;

	private Controleur ctrl;
	private JPanel     panelActuel;

	public FrameMenu(Controleur ctrl)
	{
		this.ctrl = ctrl;

		FrameMenu.imageFond = this.getToolkit().getImage (FrameMenu.LIEN_IMAGE) ;

		this.setTitle        ("Organisms Battle"   );
		this.setExtendedState(JFrame.MAXIMIZED_BOTH);
		//this.setSize(400,400);

		this.setSize(Toolkit.getDefaultToolkit().getScreenSize().width, 
		             Toolkit.getDefaultToolkit().getScreenSize().height);	

		/* ---------------------------------- */
		/*       Création des composants      */
		/* ---------------------------------- */

		this.panelActuel = new PanelMenu(ctrl,this);

		/* ---------------------------------- */
		/*    Positionnement des composants   */
		/* ---------------------------------- */

		this.add(this.panelActuel);

		/* ---------------------------------- */
		/*      Activation des composants     */
		/* ---------------------------------- */

		this.setVisible              (true);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	public static Image getImageFond() { return FrameMenu.imageFond; }

	public boolean changerPanel(JPanel panelAppelant)
	{
		if ( panelAppelant == null  ) return false;

		this.remove(this.panelActuel);

		if (panelAppelant instanceof PanelSelection) this.panelActuel = new PanelMenu     (this.ctrl, this) ;
		if (panelAppelant instanceof PanelMenu )     this.panelActuel = new PanelSelection(this.ctrl, this) ;
		

		this.add(this.panelActuel);
		this.majIHM();

		return true;

	}

	public void majIHM()
	{
		this.repaint   ();
		this.revalidate();
	}
	
}