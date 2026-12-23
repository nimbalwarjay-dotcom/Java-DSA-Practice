package arryquestion;

public class largestno_optimalsoln {
	public static void main(String[] args) {
		int largest = 0;
		int arry []= {1,3,2,7,6,1,9,5};
		for(int i=0;i<arry.length;i++) {
			if (arry[i]>largest) {
				largest=arry[i];
				
			}
		}
		System.out.println("laest element is ="+largest);
	}

}
