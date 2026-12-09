grammar CPP;

// (eform EOF | COMMENT EOF)*
cvar    : sform* EOF ;
cexpr   : eform EOF ;

sform   : exprStmt | varDecl | letStmt;
eform   : '-' eform         #unMinusExpr
        | '(' eform ')'     #bracketExpr
        | eform '*' eform   #mulExpr
        | eform '/' eform   #divExpr
        | eform '+' eform   #addExpr
        | eform '-' eform   #subExpr
        | INT               #intExpr
        | ID                #idExpr
        ;

exprStmt: eform ;
varDecl : type ID '=' eform? ';' ;
letStmt : varDecl '{' sform* '}' ;
varExpr : ID ;

type    : 'int' | 'bool' ;

INT     : [0-9]+ ;
BOOL    : 'true' | 'false' ;
ID      : [a-z][a-zA-Z]* ;

COMMENT : '//' ~[\r\n]* -> skip ;
WS      : [ \t\n\r] -> skip ;
