package de.cyzetlc;

import de.cyzetlc.expr.Expr;
import de.cyzetlc.expr.Expr.*;
import de.cyzetlc.expr.ValueImpl;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

import java.util.List;

public class Main {
    static void main() {
        InterpreterCexpr cexpr = new InterpreterCexpr();
        IO.println(cexpr.eval(new MulExpr(new IntLiteral(5), new IntLiteral(3))));

        String input = IO.readln("expr?> ");
        IO.println(solve(input));
    }

    public static ValueImpl.IntVal solve(String input) {
        CPPLexer lexer = new CPPLexer(CharStreams.fromString(input));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        CPPParser parser = new CPPParser(tokens);
        CPPParser.CvarContext tree = parser.cvar(); // Start-Regel
        CppCexprAstBuilder astBuilder = new CppCexprAstBuilder();
        Expr ast = (Expr) astBuilder.visitCvar(tree); // wirft natürlich Fehler weil es ja eine Liste ist, aber NameResolver fehtl halt noch

        IO.println(tree.toStringTree(parser));  //debug
        InterpreterCexpr interpreterCexpr = new InterpreterCexpr();
        return (ValueImpl.IntVal) interpreterCexpr.eval(ast);
    }
}
