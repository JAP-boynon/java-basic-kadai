package kadai_028;

import java.util.HashMap;
import java.util.Scanner;

public class Jyanken_Chapter28 {
	//自分の手で入力するメソッド
	public String getMyChoice() {
		Scanner scanner = new Scanner(System.in);
		String myChoice;

		while (true) {
			System.out.println("自分のじゃんけんの手を入力しましょう");
			System.out.println("グーはrockのrを入力しましょう");
			System.out.println("チョキはscissoesのsを入力しましょう");
			System.out.println("パーはpaperのpを入力しましょう");

			myChoice = scanner.next();

			if (myChoice.equals("r") || myChoice.equals("s") || myChoice.equals("p")) {
				return myChoice;
			} else {
				System.out.println("正しい手ではありません。もう一度入力してください。");
			}
		}
	}

	//相手の手をランダムで選びメソッド
	public String getRandom() {
		String[] hands = { "r", "s", "p" };
		int index = (int) Math.floor(Math.random() * 3);
		return hands[index];
	}

	//勝敗判定するメソッド
	public void playGame(String my, String enemy) {
		HashMap<String, String> map = new HashMap<>();
		map.put("r", "グー");
		map.put("s", "チョキ");
		map.put("p", "パー");

		System.out.println("自分の手は" + map.get(my) + ", 対戦相手の手は" + map.get(enemy));

		//あいこ判定
		if (my.equals(enemy)) {
			System.out.println("あいこです");
			return;

		}
		//勝ち判定
		if ((my.equals("r") && enemy.equals("s")) ||
				(my.equals("s") && enemy.equals("p")) ||
				(my.equals("p") && enemy.equals("r"))) {
			System.out.println("自分の勝ちです");
		} else {
			System.out.println("自分の負けです");
		}
	}

}
