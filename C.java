public class C implements Printer {

	@Override
	public void accept(Visitor visitor) {
		visitor.visit(this);
	}
 }