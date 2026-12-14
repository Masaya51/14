public class Chapter16_01 {
	public static void main(String[] args) {
		//TODO: このプログラムを実行するとNullPointerExceptionが発生します。
		//      例外処理を行って「例外処理が発生しました」と表示されるように修正してください。
		try {
			String str = null; // [null]を文字列とした場合は「４」と表示される。
			System.out.println(str.length());
		} catch (Exception e) {
			System.out.println("例外処理が発生しました");
		}
		
		
		
	}
}
