package source.metier;

import java.util.List;
import java.util.ArrayList;

import source.metier.unites.*;

public class Equipe
{

	/* ---------------------------------- */
	/*              Attributs             */
	/* ---------------------------------- */

	private int[] tabTypeCellules;
	private int[] tabProchainNumero;       

	private List<Cellule> lstCellule;
	private String        nom;

	public Equipe(String nom)
	{
		this.nom         = nom;
		this.lstCellule  = new ArrayList <Cellule>();

		this.tabTypeCellules   = new int[Niveau.TAB_TYPE     .length];
		this.tabProchainNumero = new int[this.tabTypeCellules.length];

	}

	/* ---------------------------------- */
	/*             Accesseurs             */
	/* ---------------------------------- */

	public Cellule getCellule (String nomCellule)
	{
		for (Cellule cellule : this.lstCellule) 
			if (cellule.getNom().equals(nomCellule) )
				
				return cellule;

		return null;
	}

	public Cellule getCellule(int indice) { return this.lstCellule.get(indice);}


	public List<Cellule> getLstCellules() { return this.lstCellule;}
	public int           getNbCellules () { return this.lstCellule.size();}  
	public String        getNom        () { return this.nom              ;}

	public int getNbTypeActifs(Cellule c)
	{
		for (int cpt = 0; cpt < this.tabTypeCellules.length; cpt++) 

			if ( (c.getCapacite().equals(Niveau.TAB_TYPE[cpt]) ) )
				return this.tabTypeCellules[cpt];

		return -1;
		
	}

	

	/* ---------------------------------- */
	/*            Modificateurs           */
	/* ---------------------------------- */

	public void setNbTypeActifs(char operation, Cellule c)
	{

		for (int cpt = 0; cpt < this.tabTypeCellules.length; cpt++) 

			if (c.getCapacite().equals(Niveau.TAB_TYPE[cpt]) )
				
				this.tabTypeCellules[cpt] += (operation == '+') ? 1 : -1;

	}


	/* ---------------------------------- */
	/*           Autres Méthodes          */
	/* ---------------------------------- */

	/**
	 * 
	 * @param c
	 */

	public void ajouterCellule(Cellule c)
	{
		if (c != null)
		{
			this.lstCellule.add(c);
			this.setNbTypeActifs('+', c);
		}
	}

	public String genererNomCellule(String capacite)
	{
		for (int cpt = 0; cpt < Niveau.TAB_TYPE.length; cpt++)

			if (Niveau.TAB_TYPE[cpt].equals(capacite) )
			
				return capacite + "_" +   this.nom.substring(0, 4) +
				                  "_" + this.tabProchainNumero[cpt]++;

		return null;
	}

	/**
	 * 
	 */

	public void viderListe() 
	{
		this.lstCellule.removeAll(lstCellule);

		for (int cpt = 0; cpt < this.tabTypeCellules.length; cpt++) 
			this.tabTypeCellules[cpt] = 0;
		
	}

	/**
	 * 
	 * @param c
	 */

	public void retirerCellule(Cellule c)
	{

		List<Cellule> lstTemp = new ArrayList<Cellule>(this.lstCellule);
		
		for (Cellule cellule : this.lstCellule) 
		
			if (cellule == c)
			{
				lstTemp.remove(c);
				this.setNbTypeActifs('-', c);
			}

		this.lstCellule = lstTemp;
		
	}

	/**
	 * 
	 * @return
	 */

	public String afficherListeCellule()
	{

		String sRet = "";

		for (Cellule cellule : this.lstCellule) 
			sRet += cellule + "\n";

		return sRet;

	}



	/**
	 * 
	 */

	public String toString()
	{

		String sRet = "/*--------------------------*/\n"                + 
		              "/*" + String.format("%16s",  this.nom )  +
					         String.format("%10s", " ") + "*/\n" + 
					  "/*--------------------------*/\n";

		sRet +=   this.lstCellule.size()                        + " cellule"  + 
		       ( (this.lstCellule.size() > 1) ? "s"  : "")      + " présente" + 
			   ( (this.lstCellule.size() > 1) ? "nt" : "")      + " dans l'équipe.\n";

		for (Cellule c : lstCellule) 
			sRet += "\nCellule " + c.getNom() + " de niveau " + c.getPuissance() + " de type " + c.getCapacite();
	
		return sRet;
		
	}
}