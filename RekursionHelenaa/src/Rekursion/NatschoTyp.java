package Rekursion;

import java.util.Scanner;

public class NatschoTyp {
	public static int fibbonacci(int n) {
		if (n == 0) {
			return 0;
		} else if (n == 1) {
			return 1;
		} else if (n == 2) {
			return 1;
		} else {
			return fibbonacci(n - 1) + fibbonacci(n - 2);
		}

	}

	public static void main(String[] args) {
		Scanner scann = new Scanner(System.in);
		int n = scann.nextInt();
		NatschoTyp fibbo = new NatschoTyp();
		System.out.println(NatschoTyp.fibbonacci(n));

	}

}
