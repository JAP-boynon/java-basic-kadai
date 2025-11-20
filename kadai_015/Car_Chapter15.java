package kadai_015;

public class Car_Chapter15 {
		
	//フィールド
	//1速から５速までのギアを表す。初期値は１
	private int gear = 1;
	
	//ギアチェンジ後の速度を表す。初期値は時速１０ｋｍ
	private int speed = 10;
	
	//ギアの値により速度を変えるメソッド
	public void changeGear(int afterGear) {
		
		//ギアを切り替えたメッセージを表示
		System.out.println("ギア" + gear + "から" + afterGear + "に切り替えました");
		
		//ギアを新しい値に更新
		gear = afterGear;
		
		//ギアに応じて速度を決める
		if (gear == 1) {
			speed = 10;
		} else if (gear == 2) {
			speed = 20;
		} else if (gear == 3) {
			speed = 30;
		} else if (gear == 4) {
			speed = 40;
		} else if (gear == 5) {
			speed = 50;
		} else {
			//1〜５以外のギアの場合
			speed = 10;
		}
	}
	//ギアチェンジ後の速度を表示するメソッド
	public void run() {
		System.out.println("速度は時速" + speed + "kmです");
	}

}
