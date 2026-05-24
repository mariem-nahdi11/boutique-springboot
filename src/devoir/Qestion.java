package devoir;

public abstract class Qestion{
	protected String enonce;
	protected int point;
	public Qestion(String enonce,int point) {
		this.enonce=enonce;
		this.point=point;
	}
	public abstract void afficher();
	public int getPoint(){
		return point;
	}

}
