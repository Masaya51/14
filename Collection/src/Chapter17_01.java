import java.util.ArrayList;

public class Chapter17_01 {
    public static void main(String[] args) {
    	// TODO String型を格納するArraylistを変数名 sports で作成してください。
		ArrayList<String> sports = new ArrayList<String>();
    	/*
    	 *  TODO に以下の文字列を追加してください
    	 *  ・テニス
    	 *  ・サッカー
    	 *  ・バスケ
    	 *  ・野球
    	 */
		sports.add("テニス");
		sports.add("サッカー");
		sports.add("バスケ");
		sports.add("野球");
    	// TODO sportsの中身を全て出力してください(拡張for文を使用する事)
		for (String sport : sports) {
			System.out.println(sport);
		}
    }
}