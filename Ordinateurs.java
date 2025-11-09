package fr.poo.Ordinateurs;

public class Ordinateurs {
	private String marque;
	private String modele;		
	private String processeur;
	private int ram;  // en Go
	private int stockage; // en Go
		
//Constructeur	
	public Ordinateurs(String marque, String modele, String processeur, int ram, int stockage) {
		
		this.marque=marque;
		this.modele=modele;
		this.processeur=processeur;
		this.ram=ram;
		this.stockage=stockage;
	}
		// Getters
		public String getMarque() {
			return marque;
		}
		
		public String getModele() {
			return modele;
		}
		
		public String getProcesseur() {
			return processeur;
		}
		
		public int getRam() {
			return ram;
		}
		
		public int getStockage() {
			return stockage;
		}
		
		//Setters
		public void setMarque(String marque) {
			this.marque=marque;
		}
		
		public void setModele(String modele) {
			this.modele=modele;
		}
		
		public void setProcesseur(String processeur) {
			this.processeur=processeur;
		}
		
		public void setRam(int ram) {
			this.ram=ram;
		}
		
		public void setStockage(int stockage) {
			this.stockage=stockage;
		}
		
		//Afficheinfos
		public void afficherInfos() {
			System.out.println("Details de l'ordnateur");
			System.out.println("Marque:" + this.marque);
			System.out.println("Modele:" + this.modele);
			System.out.println("Processeur:" + this.processeur);
			System.out.println("RAM:" + this.ram);
			System.out.println("Stockage:" + this.stockage);
		}
}
