package visitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import syntaxtree.MethodDeclaration;
import syntaxtree.Node;

public class ClassST {
	public Node ownerNode;
	public Map<String, Symbol> classFieldTable = new HashMap<>();
	public Map<MethodDeclaration, MethodST> methodNameToMethodMap = new HashMap<>();
	
	// IR Start
	
	/**
	 * List of all fields including inherited & fields that only belong to this class resp
	 */
	public List<String> fieldList;
	public List<String> myFieldList = new ArrayList<>();
	/**
	 * List of all methods including inherited & methods that only belong to this class resp
	 */
	public List<String> methodList = new ArrayList<>();
	public List<String> myMethodList = new ArrayList<>();
	/**
	 * Ref Variable to its type (ClassST)
	 */
	public Map<String, ClassST> refTypeMap = new HashMap<>();
	
	// IR End
	
	public ClassST parent;
	public String className;

	public ClassST(Node n, String className)
	{
		this.ownerNode = n;
		this.className = className;
	}

}
