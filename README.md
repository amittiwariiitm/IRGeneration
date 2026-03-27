# IRGeneration — MiniJava IR Code Generator

A Java-based compiler front-end that parses [MiniJava](http://www.cambridge.org/resources/052182060X/) source code, builds a symbol table, and emits a linear intermediate representation (IR).

## Pipeline

```
MiniJava source (.java)
  → JavaCC/JTB Parser (MiniJavaParser)
    → AST (syntaxtree.*)
      → Pass 1: SymbolTableGeneratorPassOne  (collect classes, fields, methods)
      → Pass 2: SymbolTableGeneratorPassTwo  (resolve inheritance, cross-references)
        → IRGenerator  →  linear IR text output
```

## Quick Start

### Prerequisites

- **JDK 8+**
- **Eclipse** (or any Java IDE) — the project uses Eclipse `.project` / `.classpath`
- **JavaCC** and **JTB 1.3.2** (only needed to regenerate the parser from `minijava.jj`)

### Run

1. Open as an Eclipse Java project (or compile all `.java` files manually).
2. Run `Main.java` — it reads `testcase/BinaryTree.java` by default.
3. IR output is printed to **stderr**; field-list summary to **stdout**.

To use a different input, edit the path in `Main.java`:

```java
System.setIn(new FileInputStream("testcase/YourFile.java"));
```

Or modify `Main` to accept `args[0]`.

### Compile from command line

```bash
# From project root
javac -d bin Main.java syntaxtree/*.java visitor/*.java *.java
cd bin
java Main
```

## Project Structure

```
IRGeneration/
├── Main.java                        # Entry point: parse → symbol table → IR
├── minijava.jj                      # MiniJava grammar (JavaCC)
├── jtb.out.jj                       # JTB-processed grammar
├── MiniJavaParser*.java             # JavaCC-generated parser
├── syntaxtree/                      # JTB-generated AST node classes (50 files)
├── visitor/
│   ├── IRGenerator.java             # IR emission visitor
│   ├── IRInfo.java                  # IR string + temp ID carrier
│   ├── SymbolTableGeneratorPassOne.java  # Class/method/field collection
│   ├── SymbolTableGeneratorPassTwo.java  # Inheritance resolution
│   ├── ClassST.java                 # Class symbol table
│   ├── MethodST.java                # Method symbol table
│   ├── Symbol.java                  # Symbol representation
│   ├── TypeClass.java               # Type representation
│   └── Visitor.java, GJ*.java, ...  # JTB visitor framework
└── testcase/                        # 27 MiniJava sample programs
    ├── BinaryTree.java, BubbleSort.java, Factorial.java, ...
    └── TestCase1.java … TestCase18.java
```

## IR Format

The generated IR uses a simple linear form:

| Instruction | Meaning |
|---|---|
| `MAIN … END` | Main method block |
| `MOVE TEMPn <expr>` | Assign expression result to temp |
| `PLUS TEMPa TEMPb` | Addition |
| `MINUS TEMPa TEMPb` | Subtraction |
| `TIMES TEMPa TEMPb` | Multiplication |
| `LT TEMPa TEMPb` | Less-than comparison |
| `PRINT TEMPn` | Print a temp value |
| `CJUMP TEMPn LABEL` | Conditional jump |
| `JUMP LABEL` | Unconditional jump |

## Test Cases

The `testcase/` directory contains 27 MiniJava programs covering:
- **Standard benchmarks:** BinaryTree, BubbleSort, BinarySearch, Factorial, LinearSearch, LinkedList, QuickSort, TreeVisitor, MoreThan4
- **Focused tests:** TestCase1–TestCase18 (various language features: inheritance, arrays, method calls, etc.)
