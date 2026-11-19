package de.promocode.logic;

import javax.swing.SwingUtilities;
import de.promocode.gui.PromoCodeWindow;

public class CodeSearch {

	
	public static final int NOT_FOUND = 0;

	public static int findPromoCode(long[] list, long searchValue) {

		int links = 0;
		int rechts = list.length - 1;

		while (links <= rechts) {

			int mitte = (links + rechts) / 2;

			if (list[mitte] == searchValue) {
				return mitte;
			}

			else if (list[mitte] < searchValue) {
				links = mitte + 1;
			}

			else {
				rechts = mitte - 1;
			}
		}

		return 0;
	}
}
