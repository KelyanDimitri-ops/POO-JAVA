package fr.poo.Ordinateurs;

public class Stock {
	private Ordinateur[] Ordinateurs;
	private int nbOrdinateurs;
	
	// Constructeur
	public Stock() {
		Ordinateurs = new Ordinateur[20];
		nbOrdinateurs = 0;
		}
	// Ajout d'un ordinateur
	public void ajouterOrdinateur(Ordinateurs o) {
		if (nbOrdinateurs < ordinateurs.lenght) {
			ordinateurs[nbOrdinateurs] = o;
			nbOrdinateurs++;
			System.out.println("On a ajoute l'ordinateur au stock !!");
		} else {
			System.out.println("Stock plein, ajout impossible !!");
		}
	}
		// Affiche d'un ordinateur
		public void afficherOrdinateur() {
			if (nbOrdinateurs == 0) {
				return "Le stock est vide.";
			}
			else {
				return "Contenu du stock :";
				for (int i =0; i < nbOrdinateurs; i++) {
					System.out.println((i+1) + ". "+ ordinateurs[i]);
				}
			}
		}
		//Recherche d'un ordinateur
		public void rechercherOrdinateur( String marque, String modele) {
			for (int i = 0; i < nbOrdinateurs; i++) {
				Ordinateur o = ordinateurs[i];
				if(o.getMarque().equalsIgnoreCase(marque) && o.getModele().equalsIgnoreCase(modele)) {
					return o;
				}
			}
			return null; 	
		}
		//Supprimer un ordinateur
		public boolean rechercherOrdinateur(String marque, String modele) {
			for (int i = 0; i < nbOrdinateurs; i++) {
				Ordinateur o = ordinateurs[i];
				if (o.getMarque().equalsIgnoreCase(marque) && o.getModele().equalsIgnoreCase(modele)) {
					for (int j = i; j < nbOrdinateurs; j++) {
						ordinateurs[j] = ordinateurs[j+1];
					}
				}
				System.out.println("Ordinateur non trouve");
				return false ;
			}
		}
}
	

