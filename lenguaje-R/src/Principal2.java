import org.antlr.v4.gui.TreeViewer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import javax.swing.*;
import java.util.Arrays;


public class Principal2 {
    private static void mostrar_arbol_analisis(Anasint2 anasint,ParseTree arbol){
        JFrame frame = new JFrame("Antlr ParseTree (R)");
        TreeViewer v = new TreeViewer(Arrays.asList(anasint.getRuleNames()),arbol);
        JScrollPane panel = new JScrollPane(v);
        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setSize(1000,300);
        frame.setVisible(true);

    }

    public static void main(String[] args) throws Exception{
        CharStream input = CharStreams.fromFileName(args[0]);
        Analex lexer = new Analex(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        Anasint2 parser = new Anasint2(tokens);
        ParseTree tree = parser.programa();
        mostrar_arbol_analisis(parser,tree);  //mostrar árbol de derivación
        //ParseTreeWalker walker = new ParseTreeWalker();
        //Anasem anasem = new Anasem();
        //walker.walk(anasem, tree);
        Anasem2 anasem = new Anasem2();
        anasem.visit(tree);
    }
}
