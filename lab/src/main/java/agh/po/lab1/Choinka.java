package agh.po.lab1;

public class Choinka {
	public static void main(String[] args) {
		int wys = 5;
		if (args.length > 0) {
			wys = Integer.parseInt(args[0]);
		}

		for (int i = 1; i <= wys; i++) {
			for (int s = 0; s < wys - i; s++) {
				System.out.print(" ");
			}
			for (int j = 0; j < 2 * i - 1; j++) {
				System.out.print("*");
			}
			System.out.println();
		}

		for (int s = 0; s < wys - 1; s++) {
			System.out.print(" ");
		}
		System.out.println("*");
	}
}