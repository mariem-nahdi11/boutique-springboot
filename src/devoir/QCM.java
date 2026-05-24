package devoir;

public class QCM extends Qestion implements Evaluable{
	protected String propositions;
	protected int indiceCorrect;
	public QCM(String proposition,int indiceCorrect,String enonce,int point) {
		this.propositions=proposition;
		this.indiceCorrect=indiceCorrect;
		super(enonce,point);
	}
	if(proposition.length() != 4) {
		System.out.println("donner une proposition de taille 4");
	}
	if(indiceCorrect<0 &&indiceCorrect>3) {
		System.out.println("numero de reponse correcte 0..3");
	}
	en=new(enonce)Qestion;
	pn=new(point)Qestion;
	public void afficher() {
		return (propositions+indiceCorrect+en+pn);
	}
	public boolean corriger(String r) {
		if(reponseEtudiant==int(indiceCorrecte)) {
			return true;
		}return false;
	}
		
	
	
	
}
