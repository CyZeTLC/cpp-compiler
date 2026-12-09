package de.cyzetlc;

import de.cyzetlc.expr.Expr;
import de.cyzetlc.expr.Stmt;
import de.cyzetlc.expr.Type;

import java.util.List;

public class CppCvarAstBuilder extends CppCexprAstBuilder {
    @Override
    public List<Stmt> visitCvar(CPPParser.CvarContext ctx) {
        return ctx.sform().stream().map(this::visit).map(this::asStmt).toList();
    }

    @Override
    public Object visitVarExpr(CPPParser.VarExprContext ctx) {
        return new Expr.VarExpr(ctx.ID().getText());
    }

    @Override
    public Stmt visitExprStmt(CPPParser.ExprStmtContext ctx) {
        Expr expr = asExpr(visit(ctx.eform()));
        return new Stmt.ExprStmt(expr);
    }
    @Override
    public Type visitType(CPPParser.TypeContext ctx) {
        if (ctx.getText().equals("int")) return Type.BuiltinType.INT;
        throw new RuntimeException("'int' type expected");
    }

    protected Stmt asStmt(Object o) {
        if (o instanceof Stmt) return (Stmt) o;
        throw new RuntimeException("expected stmt, got " + o.getClass().getName());
    }
}
