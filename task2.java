public class task2 {
	public static void main(String[] args){
		String word = (args.length == 0 ? "" : args[0]);
		if (word.startsWith("A") || word.startsWith("a")){
			System.out.println("Все верно");

		}else {
			System.out.println("Не верно");
		}
	}
}