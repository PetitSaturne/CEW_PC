package source.ihm.edition;

import source.Controleur;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.*;


public class PanelAjout extends JPanel
{
	private Controleur   ctrl;
	private FrameEdition frameMere;

	private PanelAjoutCellule panelAjoutCellule;

	//private JPanel panelObjets;

	/* ----------- Composants ----------- */

	private JTabbedPane tbAjout;

	public PanelAjout(Controleur ctrl, FrameEdition frameMere)
	{

		this.ctrl      = ctrl;
		this.frameMere = frameMere;

		this.setLayout(new BorderLayout() );

		/* ---------------------------------- */
		/*       Création des composants      */
		/* ---------------------------------- */

		this.panelAjoutCellule = new PanelAjoutCellule(ctrl, frameMere);


		this.tbAjout = new JTabbedPane();

		
		/* ---------------------------------- */
		/*    Configuration des composants    */
		/* ---------------------------------- */

		
		/* ---------------------------------- */
		/*    Positionnement des composants   */
		/* ---------------------------------- */

		this.tbAjout.addTab("Cellule", this.panelAjoutCellule);
		this.tbAjout.addTab("Objet"  , new JPanel() );

		this.add(this.tbAjout );


		/* ---------------------------------- */
		/*      Activation des composants     */
		/* ---------------------------------- */
		
	}

	public void retirerSelection() {this.panelAjoutCellule.retirerSelection();}
    public void majIHM          () {this.panelAjoutCellule.majIHM          ();}          
	
}