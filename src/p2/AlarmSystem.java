package p2;

public class AlarmSystem implements Notifiable {
	private boolean emergencyMode;
	
	@Override
	public String getNotification() {
		return "Alarm! Please check your home!";
	}
	
	public String alert() {
		if (emergencyMode) {
			String s = getNotification();
			return s;
		}
		String s = Notifiable.super.getNotification();
		return s;
	}
	
	//Getters und Setters
	public boolean isEmergencyMode() {
		return emergencyMode;
	}

	public void setEmergencyMode(boolean emergencyMode) {
		this.emergencyMode = emergencyMode;
	}
}
