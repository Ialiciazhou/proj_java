package pobj.expr;

public class Var implements Expression{
	private final String nom;
	
	public Var(String n) {
		nom = n;
	}
	
	public String getName() {
		return nom;
	}
	
	public boolean equals(Object o){
		if(o instanceof Var) {
			Var c = (Var) o;
			return (c.getName() == this.getName()); 
		}
		return false;
	}
	
	public String toString() {
		return nom;
	}

	@Override
	public int eval() throws UnsupportedOperationException{
		throw new UnsupportedOperationException();
		//return 0;
	}
	
	@Override
	public <T> T accept(IVisitor<T> v) {
		
		return v.visit(this);
	}
	
	

}
