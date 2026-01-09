package day2;

public class InterviewMinimum {

	public static void main(String[] args) {
		/* 2 3 4
		 * 3 2 8
		 * 1 9 3
		 */
		int abc[][]= {{2,3,4},{3,2,8},{1,9,3}};
		int min=abc[0][0];
		
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				if(abc[i][j]<min)
				{
					min=abc[i][j];
					System.out.println(min);
					int mincoloumn = 0;
					min=abc[i][j];
					mincoloumn=j;
					}
					}
					}
					//=1
					int mincoloumn = 0;
					int max=abc[0][mincoloumn];
					int k = 0;
					while(k<3)
					{
					if(abc[k][mincoloumn]>max)
					{
					max=abc[k][mincoloumn];
					}
					k++;
					}

					System.out.println(max);
	}
}
	
	


