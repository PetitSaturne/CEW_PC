package source.ihm.edition;

import source.Controleur;

import java.awt.BorderLayout;

import javax.swing.*;
import javax.swing.event.*;


public class PanelAjout extends JPanel implements ChangeListener
{
	private Controleur   ctrl;
	private FrameEdition frameMere;

	private PanelAjoutCellule panelAjoutCellule;
	private PanelAjoutObjet   panelAjoutObjet;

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
		this.panelAjoutObjet   = new PanelAjoutObjet  (ctrl, frameMere);

		this.tbAjout = new JTabbedPane();

		/* ---------------------------------- */
		/*    Configuration des composants    */
		/* ---------------------------------- */

		
		/* ---------------------------------- */
		/*    Positionnement des composants   */
		/* ---------------------------------- */

		this.tbAjout.addTab("Cellule", this.panelAjoutCellule);
		this.tbAjout.addTab("Objet"  , this.panelAjoutObjet  );

		this.add(this.tbAjout );


		/* ---------------------------------- */
		/*      Activation des composants     */
		/* ---------------------------------- */

		this.tbAjout.addChangeListener(this);
		
	}


    public void majIHMCellule () 
	{
		this.panelAjoutCellule.retirerSelection();
		this.panelAjoutCellule.majIHM();
	}


	@Override
	public void stateChanged(ChangeEvent e) 
	{
		if ( ( (JTabbedPane) e.getSource() ).getSelectedComponent() == this.panelAjoutCellule )
			this.panelAjoutCellule.majIHM();
		else
		{
			this.frameMere.setTailleSplitPane(FrameEdition.TAILLE_SP_STANDARD);
			this.panelAjoutObjet.majIHM();
		}

	}          
	
}