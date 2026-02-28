import org.antlr.v4.gui.TreeViewer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeWalker;

import javax.swing.*;
import java.util.Arrays;

public class Principal {

    public static void main(String[] args) throws Exception{
        CharStream input = CharStreams.fromFileName(args[0]);
        //Analex lexer = new Analex(input);
        Analex lexer = new Analex(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        //Anasint parser = new Anasint(tokens);
        Anasint parser = new Anasint(tokens);
        //ParseTree tree = parser.programa();

        //---------------------------------------------------
        //Mostrar el árbol de análisis
        ParseTree tree = parser.programa();
        //JFrame frame = new JFrame("Árbol de Análisis");
        JFrame frame = new JFrame("PARSE TREE");

        TreeViewer viewr = new TreeViewer(Arrays.asList(
                parser.getRuleNames()),tree);
        viewr.setScale(1.3);//scale a little
        JScrollPane panel = new JScrollPane(viewr);

        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500,400);
        frame.setVisible(true);
        //-----------------------------------------------------

        ParseTreeWalker walker = new ParseTreeWalker();
        Anasem anasem = new Anasem();
        walker.walk(anasem, tree);
        if (!anasem.error){
            Interprete interprete = new Interprete();
            walker.walk(interprete, tree);
            Compilador compilador = new Compilador();
            compilador.init(args[0]);
            walker.walk(compilador,tree);
        }
        else
           System.out.println("No es posible la interpretación/compilación por existencia de errores semánticos.");
    }
}
