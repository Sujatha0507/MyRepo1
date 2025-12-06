package in.sujatha;

public class DieselEngine implements IEngine {

	public DieselEngine() {
		System.out.println("DieselEngine::zero-param constructor");
	}

	@Override
	public int start() {
		System.out.println("DieselEngine started....");
		return 1;
	}

}
