import java.util.*;
class twoD
{
public static void main (String args[])
{
int row,col;
Scanner s=new Scanner(System.in);
System.out.println("enter row size:");
row=s.nextInt();
System.out.println("enter column size:");
col=s.nextInt();
int[][] arr=new int[row][col];
System.out.println("you have entered the elements:");
for(int i=0;i<arr.length;i++)
{
for(int j=0;j<arr.length;j++)
{
arr[i][j]=s.nextInt();
}
}
System.out.println("enter row size for arr1:");
row=s.nextInt();
System.out.println("enter column size for arr1:");
col=s.nextInt();
int arr1[][]=new int[row][col];
System.out.println("you have entered the elements:");
for(int i=0;i<arr.length;i++)
{
for(int j=0;j<arr.length;j++)
{
arr1[i][j]=s.nextInt();
}
}
System.out.println("array1 elements are:");
for(int i=0;i<arr.length;i++)
{
for(int j=0;j<arr.length;j++)
{
System.out.println(arr[i][j] + " ");
}
System.out.println();
}
System.out.println("array2 elements are:");
for(int i=0;i<arr1.length;i++)
{
for(int j=0;j<arr1.length;j++)
{
System.out.println(arr1[i][j] + " ");
}
System.out.println();
}
if(arr.length!=arr1.length)
{
System.out.println("matrix multiplication not possible:");
}
else
{
int[][] product=new int[arr.length][arr1.length];
for(int i=0;i<arr.length;i++)
{
for(int j=0;j<arr.length;j++)
{
product[i][j]=0;
for(int k=0;k<arr.length;k++)
{
product[i][j]+=arr[i][k]*arr1[k][j];
}
}
}
}
System.out.println("product of array1 and array2 is:");
for(int i=0;i<product.length;i++)
{
for(int j=0;j<product[0].length;j++)
{
System.out.println(product[i][j] + " ");
}
System.out.println();
}
s.close();
}
}