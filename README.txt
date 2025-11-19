KAY LANGUAGE SCANNER AND PARSER
================================

This project implements a lexical analyzer (scanner) and syntactic analyzer (parser) 
for the KAY programming language.

FILES INCLUDED:
--------------
1. Token.java - Defines the Token class with type and value
2. TokenStream.java - Scanner implementation for KAY (COMPLETED)
3. ScannerDemo.java - Demo program to test the scanner (COMPLETED)
4. Program.java - Abstract syntax tree classes
5. ConcreteSyntax.java - Parser implementation for KAY (COMPLETED)
6. ParserDemo.java - Demo program to test the parser (COMPLETED)
7. prog1.kay - Simple test program
8. prog2.kay - Test with while loop
9. prog3.kay - Test with if-else statement

KAY LANGUAGE SPECIFICATION:
--------------------------

KEYWORDS (7):
- main, if, else, while, integer, bool
- NOTE: "void" is NOT a keyword in KAY (unlike JAY)

OPERATORS:
- Arithmetic: +, -, *, /
- Relational: <, <=, >, >=, ==, !=, <>
- Logical: &&, ||, !
- Assignment: := (NOTE: this is different from JAY which uses =)

SEPARATORS:
- { } ; ( )

LITERALS:
- Integer literals: 0, 1, 2, 3, ... (sequences of digits)
- Boolean literals: True, False (NOTE: uppercase in KAY, unlike JAY)

IDENTIFIERS:
- Start with a letter, followed by letters or digits
- Case-insensitive

COMMENTS:
- Single-line comments start with //

GRAMMAR (EBNF):
--------------
Program      = main { Declarations Statements }
Declarations = { Declaration }
Declaration  = Type Identifier ;
Type         = integer | bool
Statements   = { Statement }
Statement    = Block | Assignment | IfStatement | WhileStatement
Block        = { Statements }
Assignment   = Identifier := Expression ;
IfStatement  = if ( Expression ) Statement [ else Statement ]
WhileStatement = while ( Expression ) Statement
Expression   = Conjunction { || Conjunction }
Conjunction  = Equality { && Equality }
Equality     = Relation [ (== | !=) Relation ]
Relation     = Addition [ (< | <= | > | >= | <>) Addition ]
Addition     = Term { (+ | -) Term }
Term         = Factor { (* | /) Factor }
Factor       = [ ! | - ] Primary
Primary      = Identifier | Literal | ( Expression )
Literal      = IntegerLiteral | True | False

COMPILATION AND EXECUTION:
-------------------------

To compile all files:
javac Token.java TokenStream.java ScannerDemo.java Program.java ConcreteSyntax.java ParserDemo.java

To run the scanner:
java ScannerDemo

To run the parser:
java ParserDemo
(or with a specific file: java ParserDemo prog2.kay)

SCANNER OUTPUT FORMAT:
---------------------
Token 1 - Type: Keyword - Value: main
Token 2 - Type: Separator - Value: {
Token 3 - Type: Keyword - Value: integer
Token 4 - Type: Identifier - Value: i
...

PARSER OUTPUT FORMAT:
--------------------
Abstract syntax of the KAY Program: 
  Declarations: 
    Declarations = {<i, integer>}
  Block: 
    Assignment: 
      Variable: i
      Value: 7

KEY CHANGES FROM JAY TO KAY:
----------------------------
1. Program structure: main { ... } instead of void main() { ... }
2. Assignment operator: := instead of =
3. Boolean literals: True/False (uppercase) instead of true/false
4. Type keywords: integer and bool are keywords in KAY
5. void is NOT a keyword in KAY

EXAMPLES OF VALID KAY PROGRAMS:
-------------------------------

Example 1 - Simple assignment:
main {
  integer i;
  i := 7;
}

Example 2 - Loop (sum of first n numbers):
main {
  integer n;
  integer sum;
  integer i;
  n := 10;
  sum := 0;
  i := 1;
  while (i <= n) {
    sum := sum + i;
    i := i + 1;
  }
}

Example 3 - Conditional (minimum of two numbers):
main {
  integer a;
  integer b;
  integer min;
  a := 15;
  b := 20;
  if (a < b)
    min := a;
  else
    min := b;
}

COMMON ERRORS:
-------------

Lexical Errors:
1. Using = instead of := for assignment: "x = 5;" 
2. Using lowercase boolean literals: "true" instead of "True"
3. Invalid operators: "<=>" or "@"
4. Invalid identifiers starting with digits: "3abc"

Syntax Errors:
1. Missing main keyword: "{ integer x; }"
2. Declarations after statements: "main { x := 5; integer x; }"
3. Using = instead of := : "main { integer x; x = 5; }"
4. Missing semicolons: "main { integer x x := 5 }"

Semantic Errors (not detected by scanner/parser):
1. Using undeclared variables: "main { x := 5; }"
2. Type mismatches: "main { integer x; x := True; }"
3. Division by zero: "main { integer x; x := 5 / 0; }"

TESTING:
-------
The scanner and parser have been implemented to handle:
- All KAY keywords and operators
- Comments (// style)
- Multi-character operators (<=, >=, ==, !=, :=, &&, ||, <>)
- Nested expressions with proper precedence
- Block statements
- If-else statements
- While loops
- Error detection and reporting
