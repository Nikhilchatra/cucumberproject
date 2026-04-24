package core_logic;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;

public class BatchFileLogic {

	public static void run_batch(String batchPath) {
		try {
			String[] commands = { "cmd.exe", "/c", batchPath };
			Process p = Runtime.getRuntime().exec(commands);
			int exitVal = p.waitFor();
			InputStream in = p.getInputStream();
			ByteArrayOutputStream baos = new ByteArrayOutputStream();

			int c = -1;
			while ((c = in.read()) != -1) {
				baos.write(c);
			}

			String response = new String(baos.toByteArray());

			if (exitVal == 0) {
				System.out.println("Response From Exe : " + response + "Exit Value: " + exitVal);
			} else {
				// abnormal termination of batch...
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}