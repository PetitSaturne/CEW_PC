package source.metier;

import java.util.*;

public class Metier
{

	private Niveau niveau;

	public Metier()
	{
		this.niveau = null;
	}

	/* ---------------------------------- */
	/*             Accesseurs             */
	/* ---------------------------------- */

	public String[] getEnsEquipe() { return Niveau.TAB_EQUIPE;}
	public String[] getEnsType  () { return Niveau.TAB_TYPE  ;}
	public String[] getEnsObjet () { return Niveau.TAB_OBJET ;}
	
	/* ---------------------------------- */
	/*            Modificateurs           */
	/* ---------------------------------- */

	public void setNiveau(String niveau)
	{
		this.niveau = new Niveau();
		this.niveau.setNomNiveau(niveau);

	}

	/* --------- Partie Édition --------- */



	/* ----------- Partie Jeu ----------- */

	public void configurerJeu() 
	{

	}

	
}



