package p1;

public class Cell {
	private boolean state;
	private Rule regel;
	
	public Cell(boolean state, Rule regel) {
		this.state = state;
		this.regel = regel;
	}
	
	public void nextState(int input) {
		state = regel.computeNextState(state, input);
	}
	
	public void printState() {
		System.out.println("Status ist: " + state);
	}
	
	public void printMyRule() {
		this.regel.printRuleName();
	}
	
	public void printMyState() {
		System.out.println("Status ist: " + this.state);
	}
	
	//Getters und Setters
	public boolean isState() {
		return state;
	}

	public void setState(boolean state) {
		this.state = state;
	}

	public Rule getRegel() {
		return regel;
	}

	public void setRegel(Rule regel) {
		this.regel = regel;
	}
	
	
}
