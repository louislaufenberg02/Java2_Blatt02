package p1;

public class P1_main {
	public static void main(String[] args) {
		Rule toggle = new ToggleRule();
		Rule zweierpotenzen = new ZweierPotenzenRule();
		Rule parity = new ParityRule();
		Rule conway = new ConwayRule();
		Rule random = new RandomRule();
		testCellBehaviour(true, random, 16);
	}
	
	public static void testCellBehaviour(boolean initialState, Rule regel) {
		Cell cell = new Cell(initialState, regel);
		
		cell.printMyRule();
		cell.printMyState();
		
		for(int i = 1; i < 17; i++) {
			System.out.println("Aenderung Nummer / Uebergabewert: " + i);
			cell.nextState(i);
			cell.printState();
		}
	}
	
	public static void testCellBehaviour(boolean initialState, Rule regel, int z) {
		Cell cell = new Cell(initialState, regel);
		
		cell.printMyRule();
		cell.printMyState();
		
		for(int i = 1; i <= z; i++) {
			System.out.println("Aenderung Nummer / Uebergabewert: " + i);
			cell.nextState(i);
			cell.printState();
		}
	}
}
