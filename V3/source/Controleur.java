package source;

import source.metier.*;
import source.ihm.menu.*;

public class Controleur
{

	private FrameMenu frameMenu;
	private Niveau    metier;

	public Controleur()
	{

		this.metier    = new Niveau   ();
		this.frameMenu = new FrameMenu(this);

	}

	public String getListeEquipes() { return this.metier.toString();}
	public void lancerFrame(String type) 
	{
		//if (type.equals("Jeu"    ) ) new FrameJeu    (this);
		//if (type.equals("Edition") ) new FrameEdition(this);

	}

	public static void main(String[] args) 
	{
		new Controleur();
	}

}