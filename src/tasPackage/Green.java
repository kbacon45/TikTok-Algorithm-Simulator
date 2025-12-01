package tasPackage;

public class Green {
	private int green;
	private int changeGreen;
	public Green() {
		green = 0;
		changeGreen = 0;
	}
	public int getChangeGreen() {
		return changeGreen;
	}
	public int getGreen() {
		return green;
	}
	public void changeGreen(int newGreen) {
		green = newGreen;
	}
	public void changeChangeGreen(int newChangeGreen) {
		changeGreen = newChangeGreen;
	}
}
