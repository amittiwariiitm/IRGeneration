package visitor;

import syntaxtree.ClassDeclaration;
import syntaxtree.ClassExtendsDeclaration;
import syntaxtree.MethodDeclaration;

public class Symbol {

	public final String varName;
	public final TypeClass type;
	public final Scopeable scope;
	public final boolean isAParam;
	public final int paramNum;
	

	public Symbol(String varName, TypeClass type, Scopeable scope) {
		this.scope = scope;
		this.type = type;
		this.varName = varName;
		this.isAParam = false;
		this.paramNum = -1;
	}

	public Symbol(String varName, TypeClass type, Scopeable scope, boolean isAParam, int paramNum) {
		this.scope = scope;
		this.type = type;
		this.varName = varName;
		this.isAParam = isAParam;
		this.paramNum = paramNum;
	}

	public static interface Scopeable{}

	@Override
	public String toString() {
		String returnStr = "\n\t"+"Variable Name: "+varName;
		returnStr += "\n\t"+"Param or not: "+isAParam;
		returnStr += "\n\t"+"Type Name: "+type.typeName;

		if(scope instanceof ClassDeclaration)
		{
			returnStr += "\n\t"+"Scope: "+ ((ClassDeclaration)scope).f1.f0.tokenImage;
		}
		else if(scope instanceof ClassExtendsDeclaration)
		{

			returnStr += "\n\t"+"Scope: "+ ((ClassExtendsDeclaration)scope).f1.f0.tokenImage;
		}
		else
		{
			returnStr += "\n\t"+"Scope: "+ ((MethodDeclaration)scope).f2.f0.tokenImage;
			assert(scope instanceof MethodDeclaration);
		}

		return returnStr;
	}

}
