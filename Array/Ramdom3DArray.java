

import java.util.Random;

 class Ramdom3DArray {
	public static void main(String[] args) {
		Random random = new Random();



			


		int[][][] numbers = new int[2][3][2];
		for (int i = 0; i < 2; i++)
             {
           for (int j = 0; j < 3; j++) 
            {
           
          
        for (int k = 0; k <2 ;k++) 
            {
			numbers[i][j][k] = random.nextInt(100); 
		}
    }
}

		System.out.print("Random array: ");
		for (int i = 0; i <2; i++)
             {
           for (int j = 0; j < 3; j++) 
            {
           
          
        for (int k = 0; k < 2; k++) 
            {
			System.out.println(numbers[i][j][k]+" ");
		}
        System.out.println();
            }
            System.out.println();
        }
    }
 }










