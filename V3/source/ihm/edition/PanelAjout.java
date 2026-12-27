package source.ihm.edition;

import source.Controleur;

import javax.swing.*;

public class PanelAjout extends JPanel
{
	private Controleur   ctrl;
	private FrameEdition frameMere;

	/* ----------- Composants ----------- */

	JToggleButton[] tabTglBtn;


	public PanelAjout(Controleur ctrl, FrameEdition frameMere)
	{
		this.ctrl      = ctrl;
		this.frameMere = frameMere;

		/* ---------------------------------- */
		/*       Création des composants      */
		/* ---------------------------------- */

		this.tabTglBtn = new JToggleButton[5];

		/*for (int cpt = 0; cpt < tabTglBtn.length; cpt++) {
			this.tabTglBtn[cpt] = new JToggleButton()
		}*/

		for (String nomEquipe : this.ctrl.getEnsEquipe() ) 
			this.tabTglBtn[this.ctrl.getEnsEquipe().indexOf(nomEquipe) ] = new JToggleButton(nomEquipe);
			
		/* ---------------------------------- */
		/*    Positionnement des composants   */
		/* ---------------------------------- */

		for (JToggleButton tgBtn : tabTglBtn) 
			this.add(tgBtn);
		


	}
}