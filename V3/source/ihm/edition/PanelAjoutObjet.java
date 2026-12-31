package source.ihm.edition;

import java.awt.Image;
import java.awt.event.*;

import javax.swing.*;

import source.Controleur;

public class PanelAjoutObjet extends PanelAjoutElement
{

	private JToggleButton   objetSelectionne;
	private JToggleButton[] tabTglObjet;
	private ButtonGroup     btgObjet;

	private JPanel panelPrc;

	public PanelAjoutObjet( Controleur ctrl, FrameEdition frameMere)
	{
		super(ctrl, frameMere);

		/* ---------------------------------- */
		/*       Création des composants      */
		/* ---------------------------------- */

		this.panelPrc = new JPanel();

		this.tabTglObjet = new JToggleButton[this.ctrl.getEnsObjet().length];
		this.btgObjet    = new ButtonGroup();


		for (int cpt = 0; cpt < super.ctrl.getEnsObjet().length; cpt++) 	
		{

			Image sprite;

			JToggleButton tglBtnTemp;

			int tailleSelection = 120; // à ajuster

			sprite= new ImageIcon(FrameEdition.LIEN_SPRITES + "autre/" + super.ctrl.getEnsObjet()[cpt] + ".png").getImage();
			
			tglBtnTemp = super.configTglBtn(tailleSelection, sprite, 0.7, 0.0);
			tglBtnTemp.setText(super.ctrl.getEnsObjet()[cpt]);

			this.tabTglObjet[cpt] = tglBtnTemp;
		}
		

		/* ---------------------------------- */
		/*    Configuration des composants    */
		/* ---------------------------------- */

		this.panelPrc.setOpaque(false);

		this.panelPrc = this.configLignes(this.panelPrc, this.tabTglObjet, this.btgObjet,1);

		/* ---------------------------------- */
		/*    Positionnement des composants   */
		/* ---------------------------------- */

		this.add(this.panelPrc);

		/* ---------------------------------- */
		/*      Activation des composants     */
		/* ---------------------------------- */


	}

	/*public void retirerSelection()
	{
		this.btgObjet.clearSelection();
		this.objetSelectionne = null;

	}*/

	@Override
	public void majIHM() 
	{

		this.revalidate();
		this.repaint();

	}

	@Override
	public void actionPerformed(ActionEvent e)
	{
	
	}
}
