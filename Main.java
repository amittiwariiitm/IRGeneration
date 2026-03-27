
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.Set;

import javax.sound.midi.SysexMessage;

import syntaxtree.*;
import visitor.*;

public class Main {

	public static String argNameForMainClass;

	public static void main(String[] args) throws FileNotFoundException {
		try {
			System.setIn(new FileInputStream("testcase/BinaryTree.java"));
			Node root = new MiniJavaParser(System.in).Goal();
			argNameForMainClass = ((Goal) root).f0.f11.f0.tokenImage;
			root.accept(new SymbolTableGeneratorPassOne());
			root.accept(new SymbolTableGeneratorPassTwo());
			for (ClassST classObj : SymbolTableGeneratorPassOne.classListMap.values()) {
				System.out.println(classObj.className + " fieldList: " + classObj.fieldList);
				// System.out.println(classObj.className+" myFieldList: "+
				// classObj.myFieldList);
				// System.out.println(classObj.className+" myMethodList: "+
				// classObj.myFieldList);
//				System.out.println(classObj.className + " methodList: " + classObj.methodList);
			}
			IRInfo ir = root.accept(new IRGenerator());
			System.err.println(ir.ir);
			System.out.println("IR generation successfully");

		} catch (ParseException e) {
			System.out.println(e.toString());
		}
	}

	public static Symbol getSymbol(Node n, String id) {

		Node cur = n.getParent();
		//
		boolean checkSymbolInHierarchy = false;

		while (cur != null) {

			if (cur instanceof MethodDeclaration) {
				MethodST methodObj = SymbolTableGeneratorPassOne.methodListMap.get(cur);
				Symbol sym = methodObj.methodSymbolTable.get(id);

				if (sym != null) {
					return sym;
				}

			} else if (cur instanceof ClassDeclaration) {
				ClassDeclaration classNode = (ClassDeclaration) cur;
				ClassST classObj = SymbolTableGeneratorPassOne.classListMap.get(classNode.f1.f0.tokenImage);
				Symbol sym = classObj.classFieldTable.get(id);

				if (sym != null) {
					return sym;
				}
			} else if (cur instanceof ClassExtendsDeclaration) {
				ClassExtendsDeclaration classNode = (ClassExtendsDeclaration) cur;
				ClassST classObj = SymbolTableGeneratorPassOne.classListMap.get(classNode.f1.f0.tokenImage);
				Symbol sym = classObj.classFieldTable.get(id);

				if (sym != null) {
					return sym;
				}

				checkSymbolInHierarchy = true;
				break;

			}

			cur = cur.getParent();
		}

		if (checkSymbolInHierarchy) {
			ClassExtendsDeclaration classNode = (ClassExtendsDeclaration) cur;
			ClassST classObj = SymbolTableGeneratorPassOne.classListMap.get(classNode.f1.f0.tokenImage);
			ClassST curObj = classObj.parent;

			while (curObj != null) {
				Symbol sym = classObj.classFieldTable.get(id);

				if (sym != null) {
					return sym;
				}
				curObj = curObj.parent;
			}
		}

		return null;
	}
}
