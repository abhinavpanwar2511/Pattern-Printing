// 1 Pattern
//public class pattern {
//	public static void main(String[] args) {
//		for(int i = 0; i < 4; i++) {
//			for(int j = 0; j < 5; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//	}
//}


// 2 Pattern
//public class pattern {
//	public static void main(String[] args) {
//		for(int i = 1; i<=4; i++) {
//			for (int j = 1; j <= 4; j++) {
//				System.out.print(i);
//			}
//			System.out.println();
//		}
//	}
//}


// 3 Pattern
//public class pattern{
//	public static void main(String[] args) {
//		for(int i = 1; i<=5; i++) {
//			for(int j = 1; j<=i; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//	}
//}


// 4 Pattern
//public class pattern {
//	public static void main(String[] args) {
//		for(int i = 1; i <=5; i++) {
//			for (int j = 1; j<= i; j++) {
//				System.out.print(j);
//			}
//			System.out.println();
//		}
//	}
//}


// 5 Pattern
//public class pattern {
//	public static void main(String[] args) {
//		for(int i = 1; i<=5; i++) {
//			for (int j = 5; j>=i ; j--) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//	}
//}


// 6 Pattern
//public class pattern{
//	public static void main(String[] args) {
//		for(int i = 5; i>=1; i--) {
//			for(int j = 1; j<=i; j++) {
//				System.out.print(j);
//			}
//			System.out.println();
//		}
//	}
//}


// 7 Pattern
//public class pattern{
//	public static void main(String[] args) {
//		for(int i = 1; i<=5 ; i++) {
//			for (int j = 1; j<=5-i; j++) {
//				System.out.print(" ");
//			}
//			for(int k = 1; k<=i; k++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//	}
//}


// 8 Pattern
//public class pattern{
//	public static void main(String[] args) {
//		for(int i = 5; i>=1; i--) {
//			for(int j = 1; j<= 5-i; j++) {
//				System.out.print(" ");
//			}
//			for(int k = 1; k<=i; k++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//	}
//}


// 9 Pattern
//public class pattern{
//	public static void main(String[] args) {
//		for(int i = 1; i<=5; i++) {
//			for(int j = 1; j<= 5- i; j++) {
//				System.out.print(" ");
//			}
//			for(int k = 1; k<=i; k++) {
//				System.out.print("* ");
//			}
//			System.out.println();
//		}
//	}
//}


// 10 Pattern
//public class pattern{
//	public static void main(String[] args) {
//		for(int i = 1; i<=5; i++) {
//			for(int j = 1; j<=5-i; j++) {
//				System.out.print(" ");
//			}
//			for(int k = 1; k<=i; k++) {
//				System.out.print("* ");
//			}
//			System.out.println();
//		}
//		for(int i = 4; i>=1; i--) {
//			for(int j = 1; j<=5-i; j++) {
//				System.out.print(" ");
//			}
//			for(int k = 1; k<=i; k++) {
//				System.out.print("* ");
//			}
//			System.out.println();
//		}
//	}
//}


// 11 Pattern 
//public class pattern {
//	public static void main(String[] args) {
//		for(int i = 1; i<=5; i++) {
//			for(int j = 1; j<= 5; j++) {
//				if(i==1||i==5||j==1||j==5) {
//					System.out.print("*");
//				}
//				else {
//					System.out.print(" ");
//				}
//			}
//			System.out.println();
//		}
//	}
//}


// 12 Pattern
//public class pattern{
//	public static void main(String[] args) {
//		for(int i = 1; i<=5; i++) {
//			for(int j = 1 ; j<=i; j++) {
//				if( j==1 || j==i || i==5) {
//					System.out.print("*");
//				}else {
//					System.out.print(" ");
//				}
//			}
//			System.out.println();
//		}
//	}
//}


// 13 Pattern 
//public class pattern{
//	public static void main(String[] args) {
//		for (int i = 1; i<= 5; i++) {
//			for(int j = 1; j<=5-i; j++) {
//				System.out.print(" ");
//			}
//			for(int k = 1; k<=i; k++) {
//				if(k==1 || k==i || i==5) {
//					System.out.print("* ");
//				} else {
//					System.out.print("  ");
//				}
//			}
//			System.out.println();
//		}
//	}
//}


// 14 Pattern
//public class pattern{
//	public static void main(String[] args) {
//		char ch = 'A';
//		for(int i = 1; i<=4; i++) {
//			for (int j = 1; j<=i; j++) {
//				System.out.print(ch);
//			}
//			ch++;
//			System.out.println();
//		}
//		
//		ch= 'C';
//		for(int i = 3; i>= 1; i--) {
//			for(int j = 1; j<=i; j++) {
//				System.out.print(ch);
//			}
//			ch--;
//			System.out.println();
//		}
//		
//	}
//}


// 15 Pattern
//public class pattern{
//	public static void main(String[] args) {
//		for(int i = 1; i <=5; i++) {
//			for(int j = 1; j<=5-i; j++) {
//				System.out.print(" ");
//			}
//			for(int k = 1; k<=(2*i)-1; k++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//	}
//}


// 16 Pattern
//public class pattern{
//	public static void main(String[] args) {
//		for(int i= 1; i<=5; i++) {
//			for(int j = 1; j<=5-i; j++) {
//				System.out.print(" ");
//			}
//			for(int k = 1; k<=i; k++) {
//				if(k==1||k==i||i==5) {
//					System.out.print("* ");
//				} else {
//					System.out.print("  ");
//				}
//			}
//			System.out.println();
//		}
//	}
//}


// 17 Pattern
//public class pattern{
//	public static void main(String[] args) {
//		for(int i = 1; i<=5; i++) {
//			for(int j = 1; j<=5; j++) {
//				if(j==1||j==5||(i == j && i<= (5+1)/2)|| (i + j == 5+1 && i <= (5+1)/2)){
//					System.out.print("* ");
//				} else {
//					System.out.print("  ");
//				}
//			}
//			System.out.println();
//		}
//	}
//}


// 18 Universal pattern

import java.util.Scanner;

public class pattern{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for(int i = 0; i<n; i++) {
			for(int j = 0; j<n; j++) {
				if(i==0 || j==0 || i==n-1 || j==n-1 || i==((n-1)/2) || j==((n-1)/2) || i==j || i+j==n-1|| i+j==((n-1)/2) || j-i==((n-1)/2)
						|| i-j==((n-1)/2) || i+j==((n-1)+((n-1)/2))) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
}