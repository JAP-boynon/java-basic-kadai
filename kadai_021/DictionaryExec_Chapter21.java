package kadai_021;

public class DictionaryExec_Chapter21 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ

		//辞書クラスのインスタンス
		Dictionary_Chapter21 dict = new Dictionary_Chapter21();

		///調べたい英単語
		String[] words = { "apple", "banana", "grape", "orange" };

		//繰り返し処理
		for (int i = 0; i < words.length; i++) {
			dict.search(words[i]);
		}
	}
}
