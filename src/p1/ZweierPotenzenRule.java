package p1;

public class ZweierPotenzenRule implements Rule {
	private String ruleName = "ZweierPotenzenRule";
	
	@Override
	public boolean computeNextState(boolean currentState, int input) {
		int a = 2;
		while (input > a) {
			a *= 2;
		}
		return input == a;
	}
	
	@Override
	public void printRuleName() {
		System.out.println(ruleName);
	}
}
