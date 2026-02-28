import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeWalker;

public class Principal{
	public static void  main(String[] args) throws Exception{

	try{
		CharStream f = CharStreams.fromFileName(args[0]);
		Analex analex = new Analex(f);
        CommonTokenStream ts = new CommonTokenStream(analex);
		Anasint anasint = new Anasint(ts);
        ParseTree arbol = anasint.programa();

        //Analizador semántico
        Anasem anasem = new Anasem();
        anasem.visit(arbol);

		System.out.println("--------------------");
		System.out.println("ANALIZADOR ALTERNATIVO");
		System.out.println("--------------------");
		ParseTreeWalker walker = new ParseTreeWalker();
		Anasem2 anasem2 = new Anasem2();
		walker.walk(anasem2,arbol);


	}catch(Exception e){e.printStackTrace();}
   }
}