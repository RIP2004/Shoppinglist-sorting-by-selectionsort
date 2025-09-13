import java.util.Scanner;

public class shoptinglistsort {
    public static void main(String[]args)
    {
        //Input for number of item 
        Scanner sc = new Scanner(System.in);
        System.out.println("No of Product in Cart :");
        int n = sc.nextInt();
        sc.nextLine();
    
        
        String product[] = new String[n];
        int cost[] = new int[n];
        
        System.out.println();
      
        //user input 
        for(int i = 0 ;i < n; i++)
        {
            System.out.print("Enter the Product name " + (i+1) + ": ");
            product[i] = sc.nextLine();
            

            System.out.print("Enter product cost " + product[i] +": ");
            cost[i] = sc.nextInt();
            sc.nextLine();
        }
         
        //selection sorting to order the list of item 
        for(int i = 0 ; i < cost.length ; i++)
        {
            int minIndex = i;

            for(int j = i+1 ; j<cost.length ; j++)
            {
                if(cost[j] < cost[minIndex])
                {
                    minIndex = j;
                }
            }

            int temp = cost[minIndex];
            cost[minIndex] = cost[i];
            cost[i] = temp;

            String temps = product[minIndex];
            product[minIndex] = product[i];
            product[i] = temps;
        }

        //returning the sorted shopping list 

         System.out.println(" Shopping Cart (Sorted by Price - Ascending):");
        for (int i = 0; i < n; i++) {
            System.out.println(product[i] + " - $" + cost[i]);
        }
    }
}
