package day1;

public class AustralianTraffic implements CentralTraffic,Continentialtraffic {

	public static void main(String[] args) {
		CentralTraffic d = new AustralianTraffic();
		d.RedStop();
		d.GreenGo();
		d.SparklingYellow();
		
		AustralianTraffic d1 = new AustralianTraffic();
		d1.WalkingGo();
		
		Continentialtraffic ct = new AustralianTraffic();
		ct.Trainsymbol();

	}

	@Override
	public void GreenGo() {
		System.out.println("Green to go");
		
	}
	public void WalkingGo() {
		System.out.println("Walk on green symbol");
	}

	@Override
	public void RedStop() {
		System.out.println("Red to stop");
		
	}

	@Override
	public void SparklingYellow() {
		
		System.out.println("Yellow to ready");
	}

	@Override
	public void Trainsymbol() {
		
		System.out.println("Stop when train comes");
		
		
	}

}
