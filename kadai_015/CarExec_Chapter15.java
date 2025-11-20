package kadai_015;

public class CarExec_Chapter15 {

	public static void main(String[] args) {
		//車クラスのインスタンスを作成
		Car_Chapter15 car = new Car_Chapter15();
		
		//ギアを３にチェンジ
		car.changeGear(3);
		
		//ギアチェンジ後の速度を表示
		car.run();
	}

}
