package source.metier;

import source.metier.unites.*;
import source.metier.exceptions.*;
import source.metier.obstacles.*;

import java.util.*;


public class Niveau
{ 

	private static final int NB_LIGNE_MAX   = 100;
	private static final int NB_COLONNE_MAX = 100;

	// La taillke qu'une Cellule prend sur le plateau, sa surface étant taille * taille;
	private static final int TAILLE_EMPRISE = 3;

	protected static final String[] TAB_EQUIPE = {"Verte"    , "Rouge"  , "Rose", "Orange", "Grise"  };
	protected static final String[] TAB_TYPE   = {"Classique", "Attaque", "Soin", "Bonus" , "Défense"};
	protected static final String[] TAB_OBJET  = {"Mur"};

	private Element[][] plateauElements;

	private List<Equipe>  lstEquipes;
	private List<Liaison> lstLiaisons;


	private String nomNiveau;
	
	public Niveau(int nbLigne, int nbCol)
	{
		this.lstEquipes  = new ArrayList<Equipe >();
		this.lstLiaisons = new ArrayList<Liaison>();

		this.nomNiveau = null;
		this.plateauElements = new Element[nbLigne][nbCol];
	}

	/* ---------------------------------- */
	/*              Acceseurs             */
	/* ---------------------------------- */

	public String getNomNiveau() { return this.nomNiveau;}

	public Equipe getEquipe(String nomEquipe)
	{
		for (Equipe e : this.lstEquipes) 
			if (e.getNom().equals(nomEquipe) )
			
				return e;

		return null;

	}

	/**
	 * 
	 * @return
	 */

	public String getDetailsLiaisons()
	{
		String sRet = "";

		if (!lstLiaisons.isEmpty() )
		{
			sRet += "\n/*----Lien présents entre toutes les cellules-----*/\n\n";
	
			for (Liaison l : this.lstLiaisons) 
				sRet += l;

			sRet += "\n\n/* -- Liaisons Actives par Cellule -- */\n\n";
			for (Equipe e : lstEquipes) 
			{
				for (Cellule c : e.getLstCellules() ) 
				{
					if (c.getNbLiaisonsActive() > 0 )
						sRet += String.format("%-16s",     c.getNom() ) + " effectue "  + c.getNbLiaisonsActive() +
										"/" + c.getNbLiaisonsPossible() + " liaisons actives.\n";	
				}
			}

		}
		sRet += "\n";
		
		return sRet;

	}

	public Element getElement(int lig, int col) {return this.plateauElements[lig][col];}



	/* ---------------------------------- */
	/*            Modificateurs           */
	/* ---------------------------------- */

	public void setNomNiveau(String nom) { this.nomNiveau = nom;}

	/* ---------------------------------- */
	/*           Autres Méthodes          */
	/* ---------------------------------- */

	public void ajouterEquipe(Equipe e)
	{
		try 
		{
			for (Equipe eq : lstEquipes) 
			{
				if (eq.getNom().equals(e.getNom() ) ) 
					throw new AjoutException("ExistingTeamException", "L'équipe " + e.getNom() + " existe déjà.");
	
			}

			this.lstEquipes.add(e);
			System.out.println("Équipe " + String.format("%-6s",e.getNom()  )+ " ajoutée.");
		} 
		catch (Exception ex) 
		{
			System.out.println(ex.getMessage() + "\n" );
		}

	}

	/**
	 * 
	 * @param nomEquipe
	 * @param c
	 */

	public void ajouterCellule(String nomEquipe, Cellule c)
	{

		try 
		{
			if (c == null) throw new AjoutException("NullCellException", "La cellule en paramètre n'est pas définie.");
	
			for (Equipe e : this.lstEquipes) 
				if (e.getNom().equals(nomEquipe) )
				{
					e.ajouterCellule(c);
					c.setNom(e.genererNomCellule(c.getCapacite() ) );	

					System.out.println
					("Cellule " + String.format("%-16s", c.getNom() ));

					
				}
		} 
		catch (Exception e) 
		{
			System.out.println(e.getMessage() );
		}
		
	}

	public boolean estPlace(Element e) 
	{
		for (int cptLig = 0; cptLig < this.plateauElements.length; cptLig++) 
			for (int cptCol = 0; cptCol < this.plateauElements[cptLig].length; cptCol++) 

				if (this.plateauElements[cptLig][cptCol] == e)
					return true;

		return false;
	}

	public boolean placerElement(Element e) 
	{

		try 
		{

			
			if (e.getLig() < 0 || e.getLig() >= this.plateauElements.length ||
				e.getCol() < 0 || e.getCol() >= this.plateauElements[0].length)
				throw new PlateauException
				( "InvalidPositionException", "La position [" + e.getLig() + ":" + e.getCol() + "]   est invalide");

			if (this.plateauElements[e.getLig()][e.getCol()] != null) 
				throw new PlateauException("ExistingElementException",
			 "Un élément " + "existe déjà en [" + e.getLig() + ":" + e.getCol() + "]");

			if (estPlace(e) ) throw new PlateauException("AlreadyPlacedException", "L'élément a déjà été posé");

			if (e instanceof Cellule)
			{
				int rayon = Niveau.TAILLE_EMPRISE / 2;
				
				for (int cptLig = -rayon; cptLig <= rayon; cptLig++) 
					for (int cptCol = -rayon; cptCol <= rayon; cptCol++) 
					{
						int ligEmprise = e.getLig() + cptLig;
						int colEmprise = e.getCol() + cptCol;
	
						if 
						(
							ligEmprise >= 0 && ligEmprise < this.plateauElements   .length        &&
							colEmprise >= 0 && colEmprise < this.plateauElements[0].length        &&
	
							this.plateauElements[e.getLig() + cptLig][e.getCol() + cptCol] != null &&
							this.plateauElements[e.getLig() + cptLig][e.getCol() + cptCol] instanceof Cellule
						)
	
						throw new PlateauException
						("AreaOccupiedException", 
						"La zone autour de [" + e.getLig() + ":" + e.getCol() + "] ne peut pas avoir d'autres Cellule");
					}	
			}

			System.out.println("Élément placé en [" + e.getLig() + ":" + e.getCol() + "]");

			this.plateauElements[e.getLig()][e.getCol()] = e;

			return true;
		} 
		catch (Exception ex) 
		{
			System.out.println(ex.getMessage() );
			return false;
		}



	}

	/**
	 * 
	 * @param de
	 * @param vers
	 */

	public void relierCellule(String de, String vers)
	{
		Cellule celSource, celDest;

		celSource = celDest = null;

		for (Equipe equipe : lstEquipes) 

			for (Cellule c : equipe.getLstCellules() ) 
			{
				if ( c.getNom().equals(de)   ) celSource = c;
				if ( c.getNom().equals(vers) ) celDest   = c;
			}

		try 
		{

			switch (this.gererException(celSource, celDest) ) 
			{
				case 1 -> 
				throw new LiaisonException("BothNullElementsException",
				"Les cellules source et de destination ne sont pas définies." );
				case 2 -> throw new LiaisonException("MissingFirstCellException", "La cellule source n'est pas définie.");
				case 3 -> 
				throw new LiaisonException("MissingLastCellException" ,"La cellule de destination n'est pas définie.");
				case 4 -> 
				throw new LiaisonException
				("IdenticCellException", "La cellule source est identique à la cellule de destination.");
					
			}

			if (celSource.getEquipe().getNom().equals("Grise") ) 
				throw new LiaisonException("NeutralCellException", "La cellule source n'appartient à aucune équipe.");

			if (celSource != celDest )
			{
				// S'il y a déjà un lien entre les deux cellule, le lien change de sens...

				Liaison lTemp = null;
				
				for (Liaison l : lstLiaisons) 
				{
					if (celSource == l.getDest() && celDest == l.getSource() )
					{
						lTemp = l;
						// ...Uniquement si la cellule destination n'est pas Neutre
						if ( celDest.getEquipe().getNom().equals("Grise") )
						{
							throw new LiaisonException("NeutralCellException", 
							"La cellule de destination " + celDest.getNom() + " n'appartient à aucune équipe.");

						}
						
						if (!celSource.lienPossible() )
						{
							throw new LiaisonException
							("TooManyLinksException", "La Cellule source " + celSource.getNom() + 
							" possède trop de liens existants.");
						}

						

						l.echanger();
						System.out.println("Direction du lien modifié");
						celDest.setNbLiaisonsActive('-');
						celSource.setNbLiaisonsActive('+');
						
					}					
				}
				// On vérifie également que le nombre de liaisons restantes sur la Cellule Dest est valide.

				if (lTemp == null )
				{

					if (!celSource.lienPossible() )
					{
						throw new LiaisonException
						("TooManyLinksException", "La Cellule source " + celSource.getNom() + 
						" possède trop de liens existants.");
					}

					this.lstLiaisons.add(new Liaison(celSource, celDest) );

					celSource.setNbLiaisonsActive('+');
					System.out.println("Lien crée");
				}
			}	
			
		} 
		catch (Exception ex) 
		{	
			System.out.println(ex.getMessage() );
		}

	}

	/**
	 * 
	 * @param nom1
	 * @param nom2
	 */
			

	public void supprimerLiaison(String nom1, String nom2)
	{

		Cellule cel1, cel2;
		Liaison lTemp;
		ArrayList<Liaison> lstTemp;

		cel1 = cel2 = null;
		lTemp       = null;
		lstTemp     = new ArrayList<Liaison>(this.lstLiaisons);

		for (Equipe equipe : lstEquipes) 
			for (Cellule c : equipe.getLstCellules() ) 
			{
				if (c.getNom().equals(nom1) || c.getNom().equals(nom2) )
				{
					if (cel1 == null) cel1 = c;
					else              cel2 = c;		
				}
			}

		try 
		{

			switch (this.gererException(cel1, cel2) ) 
			{
				case 1 -> 
				throw new LiaisonException("BothNullElementsException",
				"Les cellules n°1 et n°2 ne sont pas définies." );
				case 3 -> 
				throw new LiaisonException("MissingLastCellException" ,"La deuxième cellule n'est pas définie.");
				case 4 -> 
				throw new LiaisonException
				("IdenticCellException", "La cellule source est la même que la cellule de destination.");
			}


			for (Liaison l : lstLiaisons) 
			{

				if (cel1 == l.getSource() && cel2 == l.getDest() ||
			        cel1 == l.getDest  () && cel2 == l.getSource() )
				{
					lTemp = l;
					l.getSource().setNbLiaisonsActive('-');
					lstTemp.remove(l);
					System.out.println("Lien supprimé");

				}
			}

			this.lstLiaisons = lstTemp;

			if (lTemp == null) 
				throw new LiaisonException("NoLinkToCellException", "Aucun lien identifié entre ces deux cellules.");

		} 

		catch (Exception ex) 
		{
			System.out.println(ex.getMessage() );
		}

	}



	public void viderLiaison()
	{

		for (Liaison l : this.lstLiaisons) 
		{
			Cellule cSource = l.getSource();
			
			while (cSource.getNbLiaisonsActive() > 0)
				cSource.setNbLiaisonsActive('-');
		}

		this.lstLiaisons.removeAll(lstLiaisons);

	}

	/* ---------------------------------- */
	/*             Affichages             */
	/* ---------------------------------- */

	public void afficherPlateau()
	{
		String sRet = "";
		

		for (int lig = 0; lig < this.plateauElements.length; lig++) 
		{
			sRet += "\n";
			for (int col = 0; col < this.plateauElements[lig].length; col++)
			{
				if (this.getElement(lig, col) != null )
				{
					Element elt = this.getElement(lig, col);

					if (this.getElement(lig, col) instanceof Mur    ) sRet += " M ";
					if (this.getElement(lig, col) instanceof Cellule)
					{
						Cellule cell = (Cellule) elt;

						sRet += " " + cell.getNomPlateau();
					}
				}
				else sRet += " . ";

			}
		
		}

		System.out.println(sRet);
	}

	public String toString()
	{
		String sRet = "";

		for (Equipe e : this.lstEquipes) 
		{
			if (!e.getLstCellules().isEmpty() )
				sRet += e + "\n\n";
		}

		sRet += this.getDetailsLiaisons();

		return sRet;

	}
	

	/* ---------------------------------- */
	/*     Méthodes Privées/Protégées     */
	/* ---------------------------------- */
	
	/**
	 * 
	 * @param c1
	 * @param c2
	 * @return
	 */

	private int gererException(Cellule c1, Cellule c2)
	{

		if (c1 == null && c2 == null) return 1; // Les deux Cellules sont null
		if (c1 == null)               return 2; // La Cellule 1 est null
		if (c2 == null)               return 3; // La Cellule 2 est null
		if (c1 == c2)                 return 4; // La Cellule 1 et 2 sont identiques.
		
		return 0; // Il n'y a pas d'erreur
		
	}

}