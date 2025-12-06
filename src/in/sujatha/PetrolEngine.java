package in.sujatha;

public class PetrolEngine implements IEngine{
	
	public PetrolEngine() {
		System.out.println("PetrolEngine::zero-param constructor");
	}

	@Override
	public int start() {
		System.out.println("PetrolEngine started....");
		return 1;
	}

}
