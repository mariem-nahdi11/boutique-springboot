package devoir;

public class VraiFaux extends Qestion implements Evaluable{
	protected boolean reposeCorrecte;
	public VraiFaux(boolean reposeCorrecte,String reponseEtudiant) {
		this.reposeCorrecte=reposeCorrecte;
		super(reponseEtudiant);
	}
	public boolean afficher() {
		return reposeCorrecte;
	}
	
	public String corriger(String saisie) {
		if(saisie.equals("V")){
			return "vrai";	
		}
		if(saisie.equals("F")) {
			return "faux";
		}
	}
}
