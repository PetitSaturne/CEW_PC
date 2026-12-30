package source;

import source.metier.*;

import source.ihm.menu.*;
import source.ihm.edition.*;

import java.util.*;



public class Controleur
{

	private static final int METIER_EDITION = 1;
	private static final int METIER_JEU     = 2;

	private Metier metier;

	/* ---------------------------------- */
	/*       Composants IHM Edition       */
	/* ---------------------------------- */
	private FrameMenu     frameMenu;
	private FrameEdition  frameEdition;

	/* ---------------------------------- */
	/*         Composants IHM Jeu         */
	/* ---------------------------------- */

	/** */

	public Controleur()
	{

		this.metier        = new Metier      ();		
		this.frameMenu     = new FrameMenu   (this);
		this.frameEdition  = new FrameEdition(this);

	}

	/* ---------------------------------- */
	/*         Interactions Métier        */
	/* ---------------------------------- */

	/* ----------- Accesseurs ----------- */

	public String[] getEnsEquipe() { return this.metier.getEnsEquipe();}
	public String[] getEnsType  () { return this.metier.getEnsType  ();}
	public String[] getEnsObjet () { return this.metier.getEnsObjet ();}


	/* ---------- Modificateurs --------- */

	/**
	 * Change la configuration du Métier selon l'IHM
	 * 
	 * 
	 * 
	 /* ------Sera fait plus tard ----- */
	 /* Si le Métier est en mode Édition, il est inactif
	 * Si le Métier est en mode Jeu    , il joue le niveau du fichier fourni en @param


	 * 
	 */

	public void setConfigMetier(String niveau)
	{
		this.metier.setNiveau(niveau);



	}


	/* ---------------------------------- */
	/*          Interactions IHM          */
	/* ---------------------------------- */


	public void lancerFrame(String type) 
	{
		//if (type.equals("Jeu"    ) ) this.frameJeu = new FrameJeu (this);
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