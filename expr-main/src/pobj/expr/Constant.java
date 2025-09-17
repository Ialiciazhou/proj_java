package pobj.expr;

public class Constant implements Expression{
	private int value;
	
	public Constant(int value) {
		this.value = value;
	}
	
	public Constant() {
		value = 0;
	}
	
	
	public int getValue(){
		return value;
	}
	
	public boolean equals(Object o){
		if(o instanceof Constant) {
			Constant c = (Constant) o;
			return (c.getValue() == this.getValue()); 
		}
		return false;
	}
	
	public String toString() {
		String s = "" + this.value;
		return s;
	}
	
	@Override
	public int eval() {
		return value;
	}
	
	@Override
	public <T> T accept(IVisitor<T> v) {
		
		return v.visit(this);
	}
	

}
