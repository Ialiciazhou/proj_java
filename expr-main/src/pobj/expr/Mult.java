package pobj.expr;

public class Mult extends BinOP implements Expression{
	
	public Mult(Expression left,Expression right){
		super(left,right);
	}
	
	public String toString() {
		String s = super.getLeft() + " * " + super.getRight();
		return s;
	}
	
	@Override
	public int eval() {
		
		return super.getLeft().eval() * super.getRight().eval();
	}
	
	@Override
	public <T> T accept(IVisitor<T> v) {
		
		return v.visit(this);
	}
	

}
