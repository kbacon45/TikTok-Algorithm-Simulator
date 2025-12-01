package tasPackage;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TikTokAlgDriver {
	public static void main(String[] args) { 
		int collect = 0;
		int lives1 = 0;
		int lives2 = 0;
		int level = 0;
		int count = 0;
		boolean alive = true;
	
			
			Red redObj = new Red();
			Green greenObj = new Green();
			Blue blueObj = new Blue();
		System.out.println("Hello and welcome to the game Beat That Algorithm!");	
		System.out.println("Please select a level");
		
		while(level < 1) {
		try {
			Scanner pickLevel = new Scanner(System.in);
			level = pickLevel.nextInt();	
		}
		catch(InputMismatchException e) {
			System.out.println("Invalid!");
		}
		
		
		}
		
		int rateOfChange = level * 15;
		 
		while(alive) {
			collect = 0;
			count++;
		int[] text1RGB = TikTokAlgorithmSimulation.generateRGB(redObj,greenObj,blueObj);
		
		int[] text2RGB = TikTokAlgorithmSimulation.generateRGB(redObj,greenObj,blueObj);
		
		int[] text3RGB = TikTokAlgorithmSimulation.generateRGB(redObj,greenObj,blueObj);
		
		String resetCode = "\033[0m";
		int textUse = 0;
		String escapeCode1 = "\033[38;2" + ";" + text1RGB[0] + ";" + text1RGB[1] + ";" + text1RGB[2] + "m";
		

		System.out.print(escapeCode1 + "text1" + resetCode + " ");
	
		
        String escapeCode2 = "\033[38;2" + ";" + text2RGB[0] + ";" + text2RGB[1] + ";" + text2RGB[2] + "m";
		

		System.out.print(escapeCode2 + "text2" + resetCode + " ");
		
        String escapeCode3 = "\033[38;2" + ";" + text3RGB[0] + ";" + text3RGB[1] + ";" + text3RGB[2] + "m";
		

		System.out.println(escapeCode3 + "text3" + resetCode);
		while(textUse != 3 && textUse != 2 && textUse != 1) {
		try {
			
		Scanner colorPick = new Scanner(System.in);
		
			textUse = colorPick.nextInt();
			if(textUse != 3 && textUse != 2 && textUse != 1) {
				System.out.println("Invalid!");
			}
		}
        catch(InputMismatchException e) { 
        	System.out.println("Invalid!");
		}
		}
		
	
	
		
		if(textUse == 1) {
			redObj.changeRed(text1RGB[0]);
			greenObj.changeGreen(text1RGB[1]);
			blueObj.changeBlue(text1RGB[2]);
		}
		else if(textUse == 2) {
			redObj.changeRed(text2RGB[0]);
			greenObj.changeGreen(text2RGB[1]);
			blueObj.changeBlue(text2RGB[2]);
		}
		else if(textUse == 3) {
			redObj.changeRed(text3RGB[0]);
			greenObj.changeGreen(text3RGB[1]);
			blueObj.changeBlue(text3RGB[2]);
		}
		
		
		
	
		
		
		
	
		TikTokAlgorithmSimulation.shiftColors(rateOfChange,redObj,greenObj,blueObj);
		
	
	
			
		
			
		
			
		collect += redObj.getRed();
		collect += greenObj.getGreen();
		collect += blueObj.getBlue();
		if(collect == 255) {
			lives1++;
		}
		else {
			lives1 = 0;
		}
		if(collect == 510) {
			lives2++;
		}
		else {
			lives2 = 0;
		}
		if(lives1 > 5 || lives2 > 5) {
			alive = false;
		}
				
		}
		System.out.println("Game Over!");
		System.out.println("Level Played: " + level);
		System.out.println("Your Score: " + count);
		
		
		
		}
	}

