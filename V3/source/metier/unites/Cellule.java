package source.metier.unites;

import source.metier.*;

/**
 * La classe {@code Cellule} est le type simple des autres Cellules.
 * Cependant cette classe n'est pas abstraite car il est également possible d'instancier des objets de type {@code Cellule}.
 * 
 * La plupart de ces paramètres sont également utilisés par ses classes filles.
 */

public class Cellule extends Element
{
	/** 
	 * Ces constantes sont utilisées pour définir des valeurs maximal à ne pas dépasser.
	 * 
	 * NB_TENTACULE_MAXI : Le nombre maximale qu'une {@code Cellule} peut avoir, indépendant de sa capacité.
	 * NIVEAU_MAXI       : Le niveau maximal  qu'une {@code Cellule} peut atteindre.
	 * PV_MAXI           : Le nombre maximal  qu'une {@code Cellule} peut posséder. 
	 * 
	 * Ces valeurs seront ammenées à être changées pour de futures mises à jour.
	 */
	private static final int NB_TENTACULE_MAXI = 4;
	private static final int NIVEAU_MAXI       = 6;
	private static final int PV_MAXI           = 300;

	/**
	 * Ces constantes définissent l'ensembles des valeurs clés correspondantes au changement d'un niveau.
	 * La {@code Cellule} doit voir son nombre de PV égaler les dites valeurs pour qu'un changement de niveau soit effectuer.
	 * 
	 * Les valeurs UP indiquent que le niveau de la {@code Cellule} est inférieur au numéro accompagnant la constante.
	 * Les valeurs DW indiquent que le niveau de la {@code Cellule} est supérieur au numéro accompagnant la constante.
	 * 
	 * Ex : Une {@code Cellule} instanciée avec 10 PV et de niveau 1 doit atteindre 15 Points de Vie pour passer au niveau 2.
	 *      Une {@code Cellule} instanciée avec 70 PV et de niveau 4 doit atteindre 60 Points de Vie pour repasser au niveau 3. 
	 */
	

	protected Equipe equipe;

	protected String nom;
	protected String capacite;

	protected int pv;
	protected int puissance;
	protected int nbLiaisonsPossible;
	protected int nbLiaisonsActives;


	
	public Cellule(Equipe equipe, int lig, int col)
	{
		super(lig, col);
		
		this.equipe = equipe;

		this.nbLiaisonsActives  = 0;
		this.nbLiaisonsPossible = 1;
		this.pv                 = 10;
		this.puissance          = 1;

		this.capacite          = "Classique";


	}

	/* ---------------------------------- */
	/*              Accesseur             */
	/* ---------------------------------- */

	public Equipe getEquipe            () { return this.equipe            ; }
	public int    getPv                () { return this.pv                ; }
	public int    getPuissance         () { return this.puissance         ; }
	public int    getNbLiaisonsPossible() { return this.nbLiaisonsPossible; }
	public int    getNbLiaisonsActive  () { return this.nbLiaisonsActives ; }
	public String getCapacite          () { return this.capacite          ; }
	public String getNom               () { return this.nom               ; }

	/* -------- Méthodes pour CUI ------- */

	public String getNomPlateau() 
	{
		return "" + this.getEquipe().getNom().charAt(0)+
		        Character.toLowerCase(this.getCapacite().charAt(0) ) ;
	}
	
	/* ---------------------------------- */
	/*            Modificateurs           */
	/* ---------------------------------- */
	public void setNom             (String nom) { this.nom = nom;}
	public void setEquipe          (Equipe e  ) { this.equipe             = e                    ;}
	public void setNbLiaisonsActive(char ope  ) { this.nbLiaisonsActives += (ope == '+') ? 1 : -1;}

	/* ---------------------------------- */
	/*           Autres Méthodes          */
	/* ---------------------------------- */

	public boolean lienPossible() { return this.nbLiaisonsActives < this.nbLiaisonsPossible;}

	public String toString()
	{
		String sRet = "Cellule " + this.nom + " :\n\n";


		return sRet;
		
	}

}