public class ParserDemo {

	public static void main(String[] args) {

		// Change the path to your KAY program file
		String fileName = "prog1.kay"; // Default file
		
		// Allow command line argument for file path
		if (args.length > 0) {
			fileName = args[0];
		}

		TokenStream tStream = new TokenStream(fileName);

		ConcreteSyntax cSyntax = new ConcreteSyntax(tStream);
		Program p = cSyntax.program();
		System.out.println(p.display());

	}

}
