package p1;

public class ParityRule implements Rule {
	private String ruleName = "ParityRule";
	
	@Override
	public boolean computeNextState(boolean currentState, int input) {
		return input % 2 == 0;
	}
	
	@Override
	public void printRuleName() {
		System.out.println(ruleName);
	}
}
