public class Work02 {
	public static void main(String[] args) {
		Box b1 = new Box();
		b1.height = 10;
		b1.width = 5;
		b1.length = 2;

		System.out.println("Volume = " + b1.calculateVolume());
	}
}

class Box {
	double height;
	double width;
	double length;

	double calculateVolume() {
		return height * width * length;
	}
}
