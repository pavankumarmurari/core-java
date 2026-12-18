package Svpcet;

	class E{
		void run() {
			System.out.println("running");
		}
	}
	class  F extends E{
		void stop() {
			System.out.println("stopped");
		}
	}
	class C extends F{
		void dance() {
			System.out.println("dance");
		}
	}
	public class MultiLevel{
		public static void main(String[] args) {
			C c=new C();
			c.run();
			c.stop();
			c.dance();
		}
	}
