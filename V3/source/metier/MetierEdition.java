package source.metier;

import java.util.*;

public class MetierEdition
{

	private Niveau niveauEdit;

	public MetierEdition()
	{
		this.niveauEdit = new Niveau();

		this.niveauEdit.ajouterEquipe(new Equipe("Verte" ) );
		this.niveauEdit.ajouterEquipe(new Equipe("Rouge" ) );
		this.niveauEdit.ajouterEquipe(new Equipe("Orange") );
		this.niveauEdit.ajouterEquipe(new Equipe("Rose"  ) );
		this.niveauEdit.ajouterEquipe(new Equipe("Grise" ) );
	}

	/* ---------------------------------- */
	/*             Accesseurs             */
	/* ---------------------------------- */

	public List<String> getEnsEquipe() { return this.niveauEdit.getEnsEquipe();}
	
	/* ---------------------------------- */
	/*            Modificateurs           */
	/* ---------------------------------- */

	public void setNomNiveau(String nom) { this.niveauEdit.setNomNiveau(nom);}

	
}



