public class task5 {
	public static void main(String[] args){
		String text = (args.length == 0 ? "" : args[0]);
		String new_text = text.trim();
		System.out.println(new_text);
		System.out.println(new_text.length());
	}
}