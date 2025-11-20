package kadai_018;

abstract public class Kato_Chapter18 {
	//フィールド
	public String familyName = "加藤";    //性
	public String givenName;              //名（子クラスに入れる）
	public String address = "東京都中野区◯×"; //住所
	
	//共通の紹介を出力するメソッド
	public void commonIntroduce() {
		System.out.println("名前は" + familyName + givenName + "です");
		System.out.println("住所は" + address + "です");
	}
	
	//個別の紹介（抽象メソッド）
	public abstract void eachIntroduce();
	
	//紹介を実行するメソッド
	public void execIntroduce() {
		commonIntroduce();   //共通
		eachIntroduce();     //個別部分
		System.out.println(); //空行
	}
    public abstract void setGivenName();

}
