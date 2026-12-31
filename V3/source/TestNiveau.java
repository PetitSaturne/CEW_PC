package source;

import source.metier.*;
import source.metier.unites.*;

public class TestNiveau 
{
	public static void main(String[] args) 
	{
		Niveau n1 = new Niveau();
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

		n1.ajouterCellule("Verte", new Cellule       (e1, 0, 0) );
		n1.ajouterCellule("Verte", new Cellule       (e1, 1, 0) );
		n1.ajouterCellule("Verte", new CelluleSoin   (e1, 1, 0) );
		n1.ajouterCellule("Verte", new CelluleAttaque(e1, 1, 0) );
		n1.ajouterCellule("Verte", new CelluleDefense(e1, 1, 0) );
		n1.ajouterCellule("Verte", new CelluleBonus  (e1, 1, 0) );
		n1.ajouterCellule("Verte", new CelluleBonus  (e1, 1, 0) );

		n1.ajouterCellule("Grise", new CelluleBonus  (e2, 1, 0) );

		System.out.println("/* ---------------------------------- */");
		System.out.println("/*           Test de Liaison          */");
		System.out.println("/* ---------------------------------- */");


		System.out.println();
		//n1.relierCellule(e1.getLstCellules().get(0).getNom() ,e1.getLstCellules().get(0).getNom() ) ;
		n1.relierCellule(e1.getLstCellules().get(0).getNom() ,e1.getLstCellules().get(1).getNom() ) ;
		n1.relierCellule(e1.getLstCellules().get(1).getNom() ,e1.getLstCellules().get(2).getNom() ) ;
		n1.relierCellule(e1.getLstCellules().get(2).getNom() ,e1.getLstCellules().get(0).getNom() ) ;

		n1.relierCellule(e1.getLstCellules().get(6).getNom() ,e1.getLstCellules().get(1).getNom() ) ;
		n1.relierCellule(e1.getLstCellules().get(6).getNom() ,e2.getLstCellules().get(0).getNom() ) ;
		n1.relierCellule(e2.getLstCellules().get(0).getNom() ,e1.getLstCellules().get(6).getNom() ) ;

		
		
		System.out.println(n1.getDetailsLiaisons() );
		
		System.out.println("/* ---------------------------------- */");
		System.out.println("/*         Test de Suppression        */");
		System.out.println("/* ---------------------------------- */");
		System.out.println();

		n1.supprimerLiaison(e1.getLstCellules().get(6).getNom() ,e1.getLstCellules().get(0).getNom() );
		n1.supprimerLiaison(e1.getLstCellules().get(6).getNom() ,e1.getLstCellules().get(1).getNom() );

		System.out.println(n1.getDetailsLiaisons() );

		

		/*System.out.println();

		n1.relierCellule('Z', 'E'); // La Cellule source n'existe pas
		n1.relierCellule('E', 'Z'); // La cellule de destination n'existe pas
		n1.relierCellule('Z', 'P'); // Les deux cellules n'existent pas 

		n1.relierCellule('A', 'E'); // La cellule source est Grise
		n1.relierCellule('A', 'A'); // Les deux cellules sont identiques

		n1.relierCellule('E', 'A'); // Liaison réussie.

		System.out.println(n1.getDetailsLiaisons() );
		
		/* --- Test Unitaire des exceptions ------ */
		/* --- Dans la méthode supprimerLiaison -- */


		/*System.out.println();

		n1.supprimerLiaison('E', 'Z'); // La Cellule n°2 n'existe pas	
		n1.supprimerLiaison('Z', 'P'); // Les deux Cellules n'existent pas
		n1.supprimerLiaison('E', 'A'); // Suppression de la liaison
		n1.supprimerLiaison('E', 'A'); // La liaison n'existe plus.

		System.out.println(n1.getDetailsLiaisons() );
		 */
		//System.out.println("/* ----------------------------------*/");
		//System.out.println("/*     Test avec ajouts complexes    */");
		//System.out.println("/* ----------------------------------*/");
		//System.out.println();

		/*n1.relierCellule('E', 'F'); // Ici F est à la fois source

		n1.relierCellule('F', 'G'); // Et destination.
		n1.relierCellule('G', 'F'); // Inversion du sens de la liaison
		n1.relierCellule('F', 'G'); // Inversion du sens de la liaison
		n1.relierCellule('G', 'F'); // Inversion du sens de la liaison

		n1.relierCellule('E', 'A');
		n1.relierCellule('A', 'E'); // Inversion impossible car 'A' est Grise.
		System.out.println(n1.getDetailsLiaisons() );
		

		n1.viderLiaison();
		*/

		//System.out.println("/* ---------------------------------- */");
		//System.out.println("/*     Test d'ajouts triangulaire     */");
		//System.out.println("/* ---------------------------------- */");
		/*
		n1.relierCellule('E', 'F');
		n1.relierCellule('F', 'G');
		n1.relierCellule('G', 'E');
		n1.relierCellule('G', 'A');

		System.out.println(n1.getDetailsLiaisons() );

		*/

		//System.out.println("/* ---------------------------------- */");
		//System.out.println("/*     Test d'ajouts inter-équipes    */");
		//System.out.println("/* ---------------------------------- */");

		/* 
		n1.viderLiaison();

		n1.relierCellule('E', 'A');		
		n1.relierCellule('E', 'I');		
		n1.relierCellule('I', 'D');		
		n1.relierCellule('I', 'A');		
		n1.relierCellule('I', 'B');
		n1.relierCellule('I', 'B');
		n1.relierCellule('E', 'I');
		
		System.out.println(n1.getDetailsLiaisons() );
		*/
	}
	
}