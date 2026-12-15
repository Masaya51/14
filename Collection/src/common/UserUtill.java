
package common;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class UserUtill {

	/**
	 * fileの中のuser.csvを読み込んで、
	 * ArrayList<User>の形に変換して返す
	 * @return ユーザ情報一覧
	 */
	public static ArrayList<User> getUserList() {
		ArrayList<User> userList = new ArrayList<>();
		try (Scanner scanner = new Scanner(new File("file/user.csv"))) {
			while(scanner.hasNext()) {
				String line = scanner.nextLine();
				String[] input = line.split(",");
				User user = new User(input[0],input[1],input[2],input[3],input[4]);
				userList.add(user);
			}
		} catch (FileNotFoundException e) {
			System.out.println("ファイルが見つかりません");
		}
		return userList;
	}

}
