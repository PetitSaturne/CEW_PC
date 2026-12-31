package source.metier.unites;

import source.metier.Equipe;

public class CelluleDefense extends Cellule
{

	public CelluleDefense(Equipe equipe, int lig, int col)
	{
		super( equipe, lig, col);

		this.capacite = "Défense";
		
	}

}