package pobj.expr;

public abstract class BinOP implements Expression{
	
	private Expression left;
	private Expression right;
	
	public BinOP(Expression left,Expression right) {
		this.left = left;
		this.right = right;
	}
	
	public Expression getLeft() {
		return left;
	}
	
	public Expression getRight() {
		return right;
	}
	
}
