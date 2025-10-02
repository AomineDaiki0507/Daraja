public class Daraja {
	public static void main(String [] args) {
		int san = 2;
		int Daraja = 9;
		int res = 1;
		if(Daraja <= 10){
			for(int i = 1;i<=Daraja;i++){
				res = san*res;
			}
			System.out.println(res);
		}
	}
}