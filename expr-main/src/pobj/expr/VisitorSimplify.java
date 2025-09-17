package pobj.expr;

public class VisitorSimplify implements IVisitor<Expression>{

	@Override
	public Expression visit(Constant c) {
		return c;
	}

	@Override
	public Expression visit(Add e) {
		VisitorEval ve = new VisitorEval();
		VisitorConstant vc = new VisitorConstant();
		if (e.getLeft().accept(vc) && e.getRight().accept(vc)) {
			Constant C = new Constant(e.accept(ve));
			return C;
		}
		if(e.getLeft().accept(vc)){
			if (e.getLeft().accept(ve) == 0 ) {
				return e.getRight();
			}
		}
		if(e.getRight().accept(vc)) {
			if (e.getRight().accept(ve) == 0) {
				return e.getLeft();
			}
		}
		return new Add( e.getLeft().accept(this), e.getRight().accept(this));
	}

	@Override
	public Expression visit(Mult e) {
	VisitorEval ve = new VisitorEval();
	VisitorConstant vc = new VisitorConstant();
		if (e.getLeft().accept(vc) && e.getRight().accept(vc)) {
			Constant C = new Constant(e.accept(ve));
			return C;
		}
		
		if(e.getLeft().accept(vc)) {
			if(e.getLeft().accept(ve) == 0) {
				return new Constant(0) ;
			}
			if (e.getLeft().accept(ve) == 1 ) {
				return e.getRight();
			}
		}
		
		if(e.getRight().accept(vc)){
			if (e.getRight().accept(ve) == 1) {
				return e.getLeft();
			}
			if (e.getRight().accept(ve) == 0) {
				return new Constant(0) ;
			}
		}
		return new Mult(e.getLeft().accept(this) , e.getRight().accept(this));
	}

	@Override
	public Expression visit(Var v) {
		return v;
	}
	
	

}
