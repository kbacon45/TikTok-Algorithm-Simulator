package tasPackage;

public class TikTokAlgorithmSimulation {
public static void shiftColors(int rateOfChange, Red redObj, Green greenObj, Blue blueObj) {
    int red = redObj.getRed();
    int green = greenObj.getGreen();
    int blue = blueObj.getBlue();
    int changeRed = redObj.getChangeRed();
    int changeGreen = greenObj.getChangeGreen();
    int changeBlue = blueObj.getChangeBlue();
	String max = "blank";
	String min = "blank";
	if(blue!=red && green!=red && blue != green && blue > red && green < red) {
		max = "blue";
		if(changeGreen > -255) {
			min = "green";	
		}
		else {
			min = "red";
		}
		
	}
	else if(blue!=red && green!=red && blue != green && blue < red && green > red) {
		max = "green";
		if(changeBlue > -255) {
			min = "blue";	
		}
		else {
			min = "red";
		}
		
	}
	else if(blue!=red && green!=red && blue != green && blue < red && green < red) {
		max = "red";
		if(blue > green) {
			if(changeGreen > -255) {
				min = "green";		
			}
			else {
				min = "blue";
			}
		}
		else {
			if(changeBlue > -255) {
				min = "blue";
			}
			else {
				min = "green";
			}
		}
		
	}
	else if(blue!=red && green!=red && blue != green && blue > red && green > red) {
		if(changeRed > -255) {
			min = "red";
		}
		else {
			if(blue < green) {
				min = "blue";	
			}
			else {
				min = "green";
			}	
		}
		
		if(blue < green) {
			max = "green";	
		}
		else {
			max = "blue";
		}
		
	}
	
	
	if(max.equals("red")) {
		redObj.changeChangeRed(changeRed + rateOfChange); 
	}
	if(min.equals("red")) {
		
		redObj.changeChangeRed(changeRed - rateOfChange);
	}
	if(max.equals("green")) {
	
		greenObj.changeChangeGreen(changeGreen + rateOfChange);
	}
	if(min.equals("green")) {
		
		greenObj.changeChangeGreen(changeGreen - rateOfChange);
	}
	if(max.equals("blue")) {
	
		blueObj.changeChangeBlue(changeBlue + rateOfChange);
	}
	if(min.equals("blue")) {
		
		blueObj.changeChangeBlue(changeBlue - rateOfChange);
	}
	
		if(blue == red && red > green) {
			redObj.changeChangeRed(changeRed + rateOfChange);
			blueObj.changeChangeBlue(changeBlue + rateOfChange);
			greenObj.changeChangeGreen(changeGreen - rateOfChange);
			
		}
		if(blue == green && blue > red) {
			greenObj.changeChangeGreen(changeGreen + rateOfChange);
			blueObj.changeChangeBlue(changeBlue + rateOfChange);
			redObj.changeChangeRed(changeRed - rateOfChange);
		}
		if(green == red && red > blue) {
			redObj.changeChangeRed(changeRed + rateOfChange);
			greenObj.changeChangeGreen(changeGreen + rateOfChange);
			blueObj.changeChangeBlue(changeBlue - rateOfChange);
		}
	
	
	
		if(blue == red && green > red) {
			redObj.changeChangeRed(changeRed - rateOfChange);
			blueObj.changeChangeBlue(changeBlue - rateOfChange);
			greenObj.changeChangeGreen(changeGreen + rateOfChange);
			
		}
		if(blue == green && red > blue) {
			greenObj.changeChangeGreen(changeGreen - rateOfChange);
			blueObj.changeChangeBlue(changeBlue - rateOfChange);
			redObj.changeChangeRed(changeRed + rateOfChange);
		}
		if(green == red && blue > red) {
			redObj.changeChangeRed(changeRed - rateOfChange);
			greenObj.changeChangeGreen(changeGreen - rateOfChange);
			blueObj.changeChangeBlue(changeBlue + rateOfChange);
		}
}
public static int[] generateRGB(Red redObj, Green greenObj, Blue blueObj) {
	int[] arrayRGB = new int[3];
	int red = 0;
	int green = 0;
	int blue = 0;
	int changeRed = redObj.getChangeRed();
    int changeGreen = greenObj.getChangeGreen();
    int changeBlue = blueObj.getChangeBlue();
	if(changeRed >= 0) {
		red = (int)((Math.random()*(255-changeRed))+1+changeRed);	
	}
	else {
		red = (int)((Math.random()*(255+changeRed)));
	}
	if(changeGreen >= 0) {
		green = (int)((Math.random()*(255-changeGreen))+1+changeGreen);
	} else {
		green = (int)((Math.random()*(255+changeGreen)));
	}
	if(changeBlue >= 0) {
		blue = (int)((Math.random()*(255-changeBlue))+1+changeBlue);	
	}
	else {
		blue = (int)((Math.random()*(255+changeBlue)));	
	}
	if(red > 255) {
		red = 255;
	}
	if(green > 255) {
		green = 255;
	}
	if(blue > 255) {
		blue = 255;
	}
	if(red < 0) {
		red = 0;
	}
	if(green < 0) {
		green = 0;
	}
	if(blue < 0) {
		blue = 0;
	}
	
	
	
	arrayRGB[0] = red;
	arrayRGB[1] = green;
	arrayRGB[2] = blue;
	return arrayRGB;
	
}
}
