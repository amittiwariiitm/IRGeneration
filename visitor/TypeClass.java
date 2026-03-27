package visitor;

public class TypeClass {

	public final TypeTypes typeDefine;
	public final String typeName;

	public TypeClass(TypeTypes typeDefine, String typeName) {
		this.typeDefine = typeDefine;
		this.typeName = typeName;
	}

	public static enum TypeTypes{
		INT, BOOLEAN, ARRAY, REF

	}

}
