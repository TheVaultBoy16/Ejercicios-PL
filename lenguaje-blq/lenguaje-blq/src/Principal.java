import org.antlr.v4.gui.TreeViewer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeWalker;

import javax.swing.*;
import java.util.Arrays;

public class Principal {
    private static void mostrar_arbol_analisis(Anasint anasint,ParseTree arbol){
        JFrame frame = new JFrame("Antlr ParseTree (Blq)");
        TreeViewer v = new TreeViewer(Arrays.asList(anasint.getRuleNames()),arbol);
        JScrollPane panel = new JScrollPane(v);
        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setSize(1000,300);
        frame.setVisible(true);

    }

    public static void main(String[] args) throws Exception{
        CharStream f = CharStreams.fromFileName(args[0]);
        Analex analex = new Analex(f);
        CommonTokenStream ts = new CommonTokenStream(analex);
        Anasint anasint = new Anasint(ts);
        ParseTree arbol = anasint.programa();

        mostrar_arbol_analisis(anasint,arbol);  //mostrar árbol de derivación

        System.out.println("\nAnalizador Semántico  (listener):");
        ParseTreeWalker walker = new ParseTreeWalker();
        Anasem anasem = new Anasem();
        walker.walk(anasem,arbol);

        System.out.println("\nAnalizador Semántico alternativo (visitor):");
        Anasem2 anasem2 = new Anasem2();
        anasem2.visit(arbol);
    }
}
