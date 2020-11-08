public class A implements Printer {

	@Override
	public void accept(Visitor visitor) {
		visitor.visit(this);
	}
 }