package fr.poo.Ordinateurs;

public class TestStock {

	public static void main(String[] args) {
	
	// TODO Auto-generated method stub
		// Creation d'ordinateurs
	   Ordinateur o1 = new Ordinateur ("Dell", "X11", "SGX", 16, 225);
	   Ordinateur o2 = new Ordinateur ("Lenovo", "thinkpad", "Corei12", 8, 512);
	   Ordinateur o3 = new Ordinateur ("HP", "upsilon", "4K47", 16, 1024);
	   
	   // Ajout des ordinateurs dans stock
	   o1.ajouterOrdinateur();
	   o2.ajouterOrdinateur();
	   o3.ajouterOrdinateur();
	   
	   // Recherche d'un ordinateur
	   
	   o2.rechercherOrdinateur();
	   
	   //Suppression d'un ordinateur
	   
	   o1.rechercherOrdinateur();
	}

}
