package source.metier.exceptions;

public class PlateauException extends Exception
{
	public PlateauException(String nomErreur, String erreur)
	{
		super(String.format("%-25s",nomErreur) + " : " + erreur);	
	}
}
