package de.cyzetlc.expr;

import java.util.List;
import java.util.Optional;

public interface Stmt {
    record VarDecl(String name, Type type, Optional<Expr> init) implements Stmt {}
    record ExprStmt(Expr expr) implements Stmt {}
    record BlockStmt(List<Stmt> stmts) implements Stmt {}
}
