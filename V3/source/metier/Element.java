package source.metier;

public abstract class Element
{
	protected int lig = -1;
	protected int col = -1;

	protected Element(int lig, int col)
	{
		this.lig = lig;
		this.col = col;
	}

	public int getLig() { return this.lig; }
	public int getCol() { return this.col; }

	public boolean estPose() { return this.col >= 0 && this.lig >= 0; }

	// visibilité par défaut : seul le paquetage source.metier (donc Niveau) peut l'appeler
	protected void setPosition(int lig, int col) { this.lig = lig; this.col = col; }

	public int getLargeur() { return 1; }
	public int getHauteur() { return 1; }
}