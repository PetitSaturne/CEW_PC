package source;

import source.metier.*;
import source.metier.obstacles.*;
import source.metier.unites.*;

public class TestNiveau 
{
	public static void main(String[] args) 
	{
		Niveau n1 = new Niveau(10,10);
		Equipe e1, e2;


		System.out.println("/* ---------------------------------- */");
		System.out.println("/*       Test d'ajouts d'Équipe       */");
		System.out.println("/* ---------------------------------- */");

		n1.ajouterEquipe(new Equipe("Grise") ); // Ajout
		n1.ajouterEquipe(new Equipe("Grise") ); // Grise existe déjà, non ajoutée.
		n1.ajouterEquipe(new Equipe("Verte") ); // Ajout
		n1.ajouterEquipe(new Equipe("Rouge" ) ); // Ajout
		n1.ajouterEquipe(new Equipe("Rose"  ) ); // Ajout
		n1.ajouterEquipe(new Equipe("Orange") ); // Ajout

		System.out.println();

		
		e1 = n1.getEquipe("Verte");
		e2 = n1.getEquipe("Grise");

		n1.ajouterCellule("Verte", new Cellule       (e1, 1, 1) );
		n1.ajouterCellule("Verte", new Cellule       (e1, 2, 0) );
		n1.ajouterCellule("Verte", new CelluleSoin   (e1, 5, 5) );
		n1.ajouterCellule("Verte", new CelluleAttaque(e1, 5, 7) );
		n1.ajouterCellule("Verte", new CelluleDefense(e1, 1, 0) );
		n1.ajouterCellule("Verte", new CelluleBonus  (e1, 1, 0) );
		n1.ajouterCellule("Verte", new CelluleBonus  (e1, 1, 0) );

		n1.ajouterCellule("Grise", new CelluleBonus  (e2, 1, 0) );

		System.out.println("/* ---------------------------------- */");
		System.out.println("/*           Test de Liaison          */");
		System.out.println("/* ---------------------------------- */");


		System.out.println();

		n1.relierCellule(e1.getCellule(0).getNom() ,e1.getCellule(1).getNom() ) ;
		n1.relierCellule(e1.getCellule(1).getNom() ,e1.getCellule(2).getNom() ) ;
		n1.relierCellule(e1.getCellule(2).getNom() ,e1.getCellule(0).getNom() ) ;

		n1.relierCellule(e1.getCellule(6).getNom() ,e1.getCellule(1).getNom() ) ;
		n1.relierCellule(e1.getCellule(6).getNom() ,e2.getCellule(0).getNom() ) ;
		n1.relierCellule(e2.getCellule(0).getNom() ,e1.getCellule(6).getNom() ) ;

		
		
		System.out.println(n1.getDetailsLiaisons() );
		
		System.out.println("/* ---------------------------------- */");
		System.out.println("/*         Test de Suppression        */");
		System.out.println("/* ---------------------------------- */");
		System.out.println();

		n1.supprimerLiaison(e1.getCellule(6).getNom() ,e1.getCellule(0).getNom() );
		n1.supprimerLiaison(e1.getCellule(6).getNom() ,e1.getCellule(1).getNom() );

		System.out.println(n1.getDetailsLiaisons() );

		System.out.println("/* ---------------------------------- */");
		System.out.println("/*          Test de la grille         */");
		System.out.println("/* ---------------------------------- */\n");
		
		System.out.println("/* ------- Placement des murs ------- */\n");

		n1.placerElement(new Mur(0, 0) ); 
		n1.placerElement(new Mur(0, 0) ); 
		n1.placerElement(new Mur(-1, 0) ); 
		n1.placerElement(new Mur(0, -1) ); 
		n1.placerElement(new Mur(0, 1) ); 
		n1.placerElement(new Mur(1, 0) );

		System.out.println("\n/* ----- Placement des Cellules ----- */\n");

		n1.placerElement(e1.getCellule(0) );
		n1.placerElement(e1.getCellule(1) );
		n1.placerElement(e1.getCellule(2) );
		n1.placerElement(e1.getCellule(3) );

		System.out.println("\n/* ------ Ajout de nouveaux Mur ----- */\n");

		n1.placerElement(new Mur(5, 7) );
		n1.placerElement(new Mur(5, 6) );
		n1.placerElement(new Mur(4, 6) );
		n1.placerElement(new Mur(6, 6) );


		n1.afficherPlateau();

		Mur m1 = new Mur(0, 2);

		n1.placerElement(m1);

		m1.setPosition(4,5);
		n1.placerElement(m1);
		m1.setPosition(9,9);
		n1.placerElement(m1);



	}
	
}