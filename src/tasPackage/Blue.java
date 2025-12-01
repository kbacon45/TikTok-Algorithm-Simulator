package tasPackage;

public class Blue {
	private int blue;
	private int changeBlue;
	public Blue() {
		blue = 0;
		changeBlue = 0;
	}
	public int getChangeBlue() {
		return changeBlue;
	}
	public int getBlue() {
		return blue;
	}
	public void changeBlue(int newBlue) {
		blue = newBlue;
	}
	public void changeChangeBlue(int newChangeBlue) {
		changeBlue = newChangeBlue;
	}
}
