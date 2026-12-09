package de.cyzetlc.expr;

public interface Expr {
    record IntLiteral(int value) implements Expr {}
    record AddExpr(Expr left, Expr right) implements Expr {}
    record SubExpr(Expr left, Expr right) implements Expr {}
    record MulExpr(Expr left, Expr right) implements Expr {}
    record DivExpr(Expr left, Expr right) implements Expr {}
    record VarExpr(String name) implements Expr {}
}
