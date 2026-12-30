package source.ihm.edition;

import javax.swing.*;

import source.Controleur;

public class PanelAjoutObjet extends JPanel
{
	private Controleur   ctrl;
	private FrameEdition frameMere;

	private JToggleButton[] tabTglObjet;

	public PanelAjoutObjet( Controleur ctrl, FrameEdition frameMere)
	{
		this.ctrl      = ctrl;
		this.frameMere = frameMere;

		/* ---------------------------------- */
		/*       Création des composants      */
		/* ---------------------------------- */

		this.tabTglObjet = new JToggleButton[this.ctrl.getEnsObjet().length];

		

		/* ---------------------------------- */
		/*    Configuration des composants    */
		/* ---------------------------------- */

		
		/* ---------------------------------- */
		/*    Positionnement des composants   */
		/* ---------------------------------- */

		/* ---------------------------------- */
		/*      Activation des composants     */
		/* ---------------------------------- */


	}
}
