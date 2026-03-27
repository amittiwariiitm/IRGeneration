package visitor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MethodST {
	public String methodName;
	public Map<String, Symbol> methodSymbolTable = new HashMap<>();
	public ClassST enclosingClass;
	
	// IR Start
	
	/**
	 * Local variable to its temporary register ID  
	 */
	public Map<String, Integer> stackMap = new HashMap<>();
	/**
	 * Ref Variable to its type (ClassST)
	 */
	public Map<String, ClassST> refTypeMap = new HashMap<>();
	
	
	// IR End
	
	public MethodST(String methodName) {
		this.methodName = methodName;
	}
}
