package source.metier.unites;

import source.metier.Equipe;

public class CelluleBonus extends Cellule
{

	public CelluleBonus(Equipe equipe,int lig, int col)
	{
		super( equipe, lig, col);
		
		this.capacite = "Bonus";
		this.nbLiaisonsPossible++;
		
	}
	
}