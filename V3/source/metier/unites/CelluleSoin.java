package source.metier.unites;

import source.metier.Equipe;

public class CelluleSoin extends Cellule
{

	public CelluleSoin(Equipe equipe, int lig, int col)
	{
		super( equipe, lig, col);
		
		this.capacite = "Soin";
		
	}

}