import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;

class Main {
	public static void main(String[] args) {

		final int numVerticesPerLine = 3;
		final int numFacesPerLine = 8;

		if (args.length == 0) {
			System.out.println("Input file path not provided");
			return;
		}

		String[][] vertices = {};
		String[][] faces = {};

		final File inputFile = new File(args[0]);
		final Scanner scanner;
		try {
			scanner = new Scanner(inputFile);
		} catch (FileNotFoundException e) {
			System.out.println("Failed to find input file (FileNotFoundException)");
			return;
		}

		for (int lineNr = 1; scanner.hasNextLine(); lineNr++) {
			final String line = scanner.nextLine();
			System.out.println("Parsing line " + lineNr);

			final int spaceIndex = line.indexOf(' ');
			if (spaceIndex < 1)
				continue;

			int sepIndex;
			switch (line.substring(0, spaceIndex)) {
			case "v":
				vertices = Arrays.copyOf(vertices, vertices.length + 1);
				vertices[vertices.length - 1] = new String[3];

				sepIndex = spaceIndex;
				for (int i = 0; i < 3; i++) {
					int nextSepIndex = line.indexOf(' ', sepIndex + 1);
					if (nextSepIndex == -1)
						nextSepIndex = line.length();

					vertices[vertices.length - 1][i] = line.substring(sepIndex + 1, nextSepIndex);
					sepIndex = nextSepIndex;
				}
				continue;
			case "f":
				faces = Arrays.copyOf(faces, faces.length + 1);
				faces[faces.length - 1] = new String[3];

				sepIndex = spaceIndex;
				for (int i = 0; i < 3; i++) {
					int nextSepIndex = line.indexOf(' ', sepIndex + 1);
					if (nextSepIndex == -1)
						nextSepIndex = line.length();

					faces[faces.length - 1][i] = line.substring(sepIndex + 1, nextSepIndex);

					final int slashIndex = faces[faces.length - 1][i].indexOf('/');
					if (slashIndex != -1)
						faces[faces.length - 1][i] = faces[faces.length - 1][i].substring(0, slashIndex);

					sepIndex = nextSepIndex;
				}
				continue;
			}
			
			System.out.println("Skipping line starting with \"" + line.substring(0, spaceIndex) + "\"");
		}

		System.out.println("\n**** RESULT ****");

		System.out.println("final float[] vertices = {");
		for (int i = 0; i < vertices.length; i += numVerticesPerLine) {
			for (int j = 0; j < numVerticesPerLine && i + j < vertices.length; j++)
				System.out.print("\t" + String.join("f, ", vertices[i + j]) + "f,");
			System.out.println();
		}
		System.out.println("};");

		System.out.println("final short[] faces = {");
		for (int i = 0; i < faces.length; i += numFacesPerLine) {
			for (int j = 0; j < numFacesPerLine && i + j < faces.length; j++)
				System.out.print("\t" + String.join(", ", faces[i + j]) + ",");
			System.out.println();
		}
		System.out.println("};");

		System.out.println("****************");
	}
}
