class IT25103875Y1Semester2PreparationQ4{
	public static void main(String args[]){
		
		System.out.println("Using while loop");
		System.out.println("");
		
		int j=0;
		while(j<5){
			int i=0;
			while(i<5){
				System.out.print("* ");
				i++;
			}
			j++;
			System.out.println("");
		}
		
		System.out.println("");
		System.out.println("Using for loop");
		System.out.println("");
		
	//	    *
	//	   * *
	//	  * * *
	//	 * * * *
	//	* * * * *
	
	int m=4;
	for(int k=0; k<5; k++){
		for(int l=m; l>0; l--){
			System.out.print(" ");
		}
		for(int n=0; n<k+1; n++){
			System.out.print("* ");
		}
		System.out.println("");
		m--;
	}
	
	}
}
