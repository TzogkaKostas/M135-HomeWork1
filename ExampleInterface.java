public interface ExampleInterface {
	public void accept(Visitor visitor);
}

class A implements ExampleInterface{

	@Override
	public void accept(Visitor visitor) {
		visitor.visit(this);
	}
}

class B implements ExampleInterface{

	@Override
	public void accept(Visitor visitor) {
		visitor.visit(this);
	}
}

class C implements ExampleInterface{

	@Override
	public void accept(Visitor visitor) {
		visitor.visit(this);
	}
 }

class D implements ExampleInterface{

	@Override
	public void accept(Visitor visitor) {
		visitor.visit(this);
	}
}

class E implements ExampleInterface{

	@Override
	public void accept(Visitor visitor) {
		visitor.visit(this);
	}
}