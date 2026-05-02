class multiplication{
	int number1;
	int number2;

	multiplication(int num1, int num2){
		this.number1 = num1;
		this.number2 = num2;
	}

	void displayTotal(){
		int result = number1 * number2;
		System.out.println("Hasil perkalian: " + result);
	}
}

public class Main{
	public static void main(String[] args){
		multiplication mult = new multiplication();
		mult.displayTotal();
	}
}

