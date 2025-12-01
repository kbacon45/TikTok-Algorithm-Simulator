package tasPackage;

public class Red {
private int red;
private int changeRed;
public Red() {
	red = 0;
	changeRed = 0;
}
public int getChangeRed() {
	return changeRed;
}
public int getRed() {
	return red;
}
public void changeRed(int newRed) {
	red = newRed;
}
public void changeChangeRed(int newChangeRed) {
	changeRed = newChangeRed;
}
}
