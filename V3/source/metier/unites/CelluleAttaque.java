package source.metier.unites;

import source.metier.Equipe;

public class CelluleAttaque extends Cellule
{

	public CelluleAttaque(Equipe equipe, int lig, int col )
	{
		super( equipe, lig, col);
		
		this.capacite = "Attaque";
		
	}

}