package p1;

public class RandomRule implements Rule {
	private String ruleName = "RandomRule";
	
	@Override
	public boolean computeNextState(boolean currentState, int input) {
		return Math.random() < 0.5;
	}
	
	@Override
	public void printRuleName() {
		System.out.println(ruleName);
	}
}
