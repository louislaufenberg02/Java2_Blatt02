package p1;

public class ConwayRule implements Rule {
	private String ruleName = "ConwayRule";
	
	@Override
	public boolean computeNextState(boolean currentState, int input) {
		if (currentState && (input == 2 || input == 3)) {
			return true;
		}
		if (!currentState && input == 3) {
			return true;
		}
		return false;
	}
	
	@Override
	public void printRuleName() {
		System.out.println(ruleName);
	}
}
