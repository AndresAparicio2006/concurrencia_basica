package concurrencia;

public class MiHilo extends Thread{

	public void run() {
		System.out.println("Hola desde mi hilo");
	}
	
    public static void main (String[] args) {
    MiHilo hilo = new MiHilo();
    hilo.run();
    
    }
	
	
}
