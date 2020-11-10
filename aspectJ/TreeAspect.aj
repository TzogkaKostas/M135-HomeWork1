import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.Lock;

public aspect TreeAspect {
	private final ReentrantReadWriteLock rwl = new ReentrantReadWriteLock();
    private final Lock r = rwl.readLock();
	private final Lock w = rwl.writeLock();
	
	pointcut pointInsert_Called() : call(void Tree.insert(int));
	
	before() : pointInsert_Called() {
		w.lock();
	}

	after() : pointInsert_Called() {
		w.unlock();
	}


	pointcut pointDelete_Called() : call(void Tree.delete(int));
	
	before() : pointDelete_Called() {
		w.lock();
	}

	after() : pointDelete_Called() {
		w.unlock();
	}


	pointcut pointLookup_Called() : call(boolean Tree.lookup(int));
	
	before() : pointLookup_Called() {
		r.lock();
	}

	after() : pointLookup_Called() {
		r.unlock();
	}
}