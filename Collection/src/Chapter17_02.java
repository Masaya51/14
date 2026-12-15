import common.User;
import java.util.ArrayList;

public class Chapter17_02 {
    public static void main(String[] args) {
    	// TODO User型を格納するArraylistを変数名 userList で作成してください。
		ArrayList<User> userList = new ArrayList<>();
    	/*
    	 *  TODO 以下の情報を持つインスタンスを3つ作成してください
    	 *
    	 *  -------1人目---------
    	 *  名前    ：関哲昭
    	 *  フリガナ：セキテツアキ
    	 *  電話番号：090-0090-3113
    	 *  生年月日：1974/03/21
    	 *  所在地  ：東京都
    	 *
    	 *  -------2人目---------
    	 *  名前    ：菅野玲
    	 *  フリガナ：カンノレイ
    	 *  電話番号：070-3095-3441
    	 *  生年月日：1987/01/20
    	 *  所在地  ：千葉県
    	 *
    	 *  -------3人目---------
    	 *  名前    ：岩本晃義
    	 *  フリガナ：イワモトテルヨシ
    	 *  電話番号：090-5843-8077
    	 *  生年月日：1979/11/25
    	 *  所在地  ：神奈川県
    	 *  
    	 */
		User user1 = new User("関哲昭", "セキテツアキ", "090-0090-3113", "1974/03/21", "東京都");
		User user2 = new User("菅野玲", "カンノレイ", "070-3095-3441", "1987/01/20", "千葉県");
		User user3 = new User("岩本晃義", "イワモトテルヨシ", "090-5843-8077", "1979/11/25", "神奈川県");
    	// TODO 作成したインスタンスを全てuserListに追加してください
		userList.add(user1);
		userList.add(user2);
		userList.add(user3);
    	/*
    	 *  TODO userListの情報を全て出力してください。(拡張for文を使用する事)
    	 *
    	 * ※ 以下のように表示されれば正解
    	 * 関哲昭,セキテツアキ,090-0090-3113,1974/03/21,東京都
		 * 菅野玲,カンノレイ,070-3095-3441,1987/01/20,千葉県
		 * 岩本晃義,イワモトテルヨシ,090-5843-8077,1979/11/25,神奈川県
    	 */
		for (User user : userList) {
			System.out.println(
				user.getName() + ","
				+ user.getKana() + ","
				+ user.getBirthday() + ","
				+ user.getBloodType() + ","
				+ user.getTel()
				);
		}
    	
    }
}