import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Scanner;

public class Chapter16_02 {
	public static void main(String[] args) {
		// コンソールに入力された内容をファイルに出力するという処理を作成します。
		System.out.println("日記をつけます。");
		System.out.println("本日のコメントを入力してください");
		System.out.println("終了するときは end と入力してください。");
		Scanner sc = new Scanner(System.in);
		
		/*TODO: 調べながら入力された値をファイルに出力してください。
		*      ※ 複数行登録したら改行して、書き込みできるようにしてください。 
		*      出力ファイル名 :diary.txt
		*      出力場所      :任意の場所（どこでもOK）
		*/
		Path path = Paths.get("diary.txt");
		System.out.println("保存先: " + path.toAbsolutePath());
		try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.CREATE, StandardOpenOption.APPEND)){
			// CREATEはファイルが存在しないとき新しく[path]で指定されているものを作る。APPENDは書き換えるのではなく追加していく(日記のため)
			while(true){
				String input = sc.nextLine();
				if (input.equalsIgnoreCase("end")) {
					break;
				}
				writer.write(input);
				writer.newLine();
			}
			System.out.println("保存しました。");
		} catch (IOException e) {
			System.out.println("ファイルへの書き込みが失敗しました。");
			System.out.println(e.getMessage());
		}
		
		
	}
}
