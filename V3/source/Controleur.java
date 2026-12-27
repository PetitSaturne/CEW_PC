package source;

import source.metier.*;

import source.ihm.menu.*;

import java.util.*;

import source.ihm.edition.*;


public class Controleur
{

	/* ---------------------------------- */
	/*         Composants Edition         */
	/* ---------------------------------- */
	private FrameMenu     frameMenu;
	private FrameEdition  frameEdition;
	private MetierEdition metierEdition;

	/* ---------------------------------- */
	/*           Composants Jeu           */
	/* ---------------------------------- */

	/** */

	public Controleur()
	{

		this.metierEdition = new MetierEdition();		
		this.frameMenu     = new FrameMenu   (this);
		this.frameEdition  = new FrameEdition(this);

	}

	/* ---------------------------------- */
	/*         Interactions Métier        */
	/* ---------------------------------- */

	/* ----------- Accesseurs ----------- */

	public List<String> getEnsEquipe() { return this.metierEdition.getEnsEquipe();}

	/* ---------- Modificateurs --------- */

	public void setNomNiveau(String nom) { this.metierEdition.setNomNiveau(nom);}


	/* ---------------------------------- */
	/*          Interactions IHM          */
	/* ---------------------------------- */


	public void lancerFrame(String type) 
	{
		//if (type.equals("Jeu"    ) ) new FrameJeu    (this);
		if (type.equals("Edition") ) 
		{

			this.frameMenu   .setVisible(false);
			this.frameEdition.setVisible(true );
		}

		if (type.equals("Menu") )
		{
			this.frameEdition.setVisible(false);
			this.frameMenu   .setVisible(true );
		}

	}

	public static void main(String[] args) 
	{
		new Controleur();
	}

}