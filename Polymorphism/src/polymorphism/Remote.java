package polymorphism;

public class Remote {
	void turnOn() {
		System.out.println(" Turned on............");
	}
	
}
	class TvRemote extends Remote{
		@Override
		void turnOn() {
			System.out.println(" Tv Turned on.....");
		}
		 
	}
    class AcRemote extends Remote{
    	@Override
    	void turnOn() {
    		System.out.println(" Ac turned on............");
    	}
    }
     class Test{
     public static void main(String[] args) {
    	 Remote remote = new Remote();
    	 remote.turnOn();
    	 
     }
		
	}


