
import common.User;
import common.UserUtill;
import java.util.ArrayList;

public class Chapter17_03 {
    public static void main(String[] args) {	
    	//※ この問題はcommonパッケージのUserUtilクラスをよく読んでから解いてください。
    	// TODO UserUtilクラスのgetUserListメソッドを使用してユーザのリストを取得してください
		ArrayList<User> userList = UserUtill.getUserList();

    	// TODO ユーザのリストから、血液型がA型 のユーザのみ名前、カナ、血液型を出力してください
		for (User user : userList) {
			if ("A".equals(user.getBloodType())) {
				System.out.println(
					user.getName() +
					user.getKana() +
					user.getBloodType()
				);
			}
		}
    }
}