
import common.Food;
import common.FoodUtill;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class Chapter17_04 {
    public static void main(String[] args) {
    	// TODO FoodUtillクラスのgetFoodListメソッドを使用して料理一覧を取得してください
		ArrayList<Food> food = FoodUtill.getFoodList();
    	/*
    	 *  TODO 料理一覧の中からランダムに3品選んで、
    	 *  選んだ料理名3つと合計の値段を出力してください。
    	 *  ※ 同じ料理が2回以上表示されてはいけません 
    	 *  例）
    	 *  焼きそば
    	 *  カレー
    	 *  ナポリタン
    	 *  合計金額は1650円です
    	 */
		Random random = new Random();
		Set<Integer> selectIndex = new HashSet();
		// 同じ番号がもう一度出ると同じ人を重複して選んでしまうので、選んだ番号を HashSet に記録
		
		while (selectIndex.size() < 3 && selectIndex.size() < food.size()) { 
			int index = random.nextInt(food.size());
			// indexにfoodの要素の数の中でランダムに数値を入れる。

			// まだ選ばれていない場合出力を行う。
			if (selectIndex.add(index)) {
				// foodのリストからランダムなリストの値をFoodを使って取得。
				Food foodSelect = food.get(index);
				System.out.println(
					foodSelect.getName() + ","
					+ foodSelect.getPrice()
				);
			}
		}

    }
}