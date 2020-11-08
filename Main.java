import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class Main {
	public static void main(String[] args) {
		A a = new A();
		B b = new B();
		C c = new C();

		Visitor proxy = (Visitor) Proxy.newProxyInstance(
				Main.class.getClassLoader(),
				new Class[] {Visitor.class},
				new PrintHandler());

		a.accept(proxy);
		b.accept(proxy);
		c.accept(proxy);
	}
}

class PrintHandler implements InvocationHandler {
	public PrintHandler() {}

	public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
		System.out.println("* The dynamic proxy handler was called *");

		if (args[0] instanceof A) {
			System.out.println("Printing for A");
		} 
		else if (args[0] instanceof B) {
			System.out.println("Printing for B");
		}
		else if (args[0] instanceof C) {
			System.out.println("Printing for C");
		}
		else if (args[0] instanceof D) {
			System.out.println("Printing for D");
		}
		else if (args[0] instanceof E) {
			System.out.println("Printing for E");
		}
		else {
			System.out.println("Unsupported instance");
		}
		return null;
	}
}
