package p3;

@SuppressWarnings("deprecation")
public class P3_main {
	public static void main(String[] args) {
		Add a = new Add();
		Multiply m = new Multiply();
		System.out.println(a.calculate(2,3));
		System.out.println(m.calculate(2,3));
		System.out.println(a.getDescription());
		System.out.println(a.getDescription());
		
		LegacyCalculator l = new LegacyCalculator();
		l.add(2, 3);
	}
	
	public static int methode(LegacyCalculator l) {
		return l.add(2, 3);
	}
}
