package kadai_028;

public class JyankenExec_Chapter28 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ

		Jyanken_Chapter28 j = new Jyanken_Chapter28();
		String my = j.getMyChoice(); //入力
		String enemy = j.getRandom();//ランダム
		j.playGame(my, enemy); //判定

	}

}
