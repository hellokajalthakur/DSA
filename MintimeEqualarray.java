
import java.util.Scanner;
public class MintimeEqualarray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("size of an array:");
		int n=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
		int max=a[0];
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				max=a[i];	
			}
		}
		int time=0;
		for(int i=0;i<a.length;i++) {
			time+=max-a[i];
		}
		System.out.println(time);
	}
	}