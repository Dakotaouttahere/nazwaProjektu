public abstract class Figura{
	private String kolor;
	public abstract double obliczPole();
	public abstract double obliczObwod();
	public String getKolor(){
		return kolor;
	}
}
public Figura(String kolor){
	this.kolor = kolor;
}
	@Override
 	public String toString() {
 	return "Figura [kolor=" + kolor + "]";
 	}
}
