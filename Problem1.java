class Problem1{
public static void main(String args[]){
	int mathMark=80;
	int sciMark=85;
	int hisMark=90;
	int avgMark=(mathMark+sciMark+hisMark)/3;
	System.out.println("Avrage mark is ="+avgMark);
	char gread;
	if(avgMark>=90){
		System.out.println("Grade:A");
	}
	else if(avgMark>=70&&avgMark<=89){
		System.out.println("Grade:B");
	}
	else if(avgMark>=50&&avgMark<=69){
		System.out.println("Grade:C");
	}
	else if(avgMark>=30&&avgMark<=49){
		System.out.println("Grade:D");
	}
	else{
		System.out.println("Grade:Fail");
	}
}
}
