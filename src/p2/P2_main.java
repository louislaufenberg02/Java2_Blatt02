package p2;

public class P2_main {
	public static void main(String[] args) {
		AlarmSystem alarm = new AlarmSystem();
		alarm.setEmergencyMode(true);
		System.out.println(alarm.alert());
	}
}
