
public class PetApp {

	public static void main(String[] args) {
		
		Pet pochi = new Pet("ポチ");
		Pet mike = new Pet("ミケ");
		Pet num = new Pet();
		Pet hana = new Pet("ハナ",3);
		Pet momo = new Pet("モモ",2,"うさぎ");
		
		System.out.println("ペットを登録しました(未設定)");
		
		pochi.showInfo();
		mike.showInfo();
		num.showInfo();
		hana.showInfo();
		momo.showInfo();
	}

}
