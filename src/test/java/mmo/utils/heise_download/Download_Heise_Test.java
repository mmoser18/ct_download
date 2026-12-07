/**
 * Copyright © 2024-2025 by Michael Moser
 * Released under GPL V3 or later
 *
 * @author mmo / Michael Moser / 17732576+mmoser18@users.noreply.github.com
 */

package mmo.utils.heise_download;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class Download_Heise_Test
{
	@BeforeAll
	public static void setUpBrowser() {
		// done in called code ...
	}

	@AfterAll
	public static void closeBrowser() {
		// done in called code already...
	}

	@Test
	public void loadLastCT() {
		// you can enter your actual credentials here for testing. The defaults just
		// cause the browser to open but will not allow to do any actual download
		Download_Heise.main(new String[] {"-m", "ct",
		                                  "-u", "yourUserIdHere",
		                                  "-p", "yourPwdHere",
		                                  "-t", "C:\\temp\\"
		                                 });
	}

	@Test
	public void loadLastMake() {
		// you can enter your actual credentials here for testing. The defaults just
		// cause the browser to open but will not allow to do any actual download
		Download_Heise.main(new String[] {"-m", "make",
		                                  "-u", "yourUserIdHere",
		                                  "-p", "yourPwdHere",
		                                  "-t", "C:\\temp\\"
		                                 });
	}
}