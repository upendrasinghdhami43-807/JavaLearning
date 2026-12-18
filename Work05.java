public class Work05 {
	String brand;
	String model;
	int year;

	public Work05() {
		brand = "Unknown";
		model = "Unknown";
		year = 2024;
	}

    //create car obj
    Work05 Work05 = new Work05();
    {
        System.out.println(Work05.brand);
         System.out.println(Work05.model);
          System.out.println(Work05.year);
    }

    //parameterized constructor
    public class Car{
        String brand;
        String model;
        int year;

        public Car(String b, String m, int y)
        {
            brand =b;
            model=m;
            year=y;
        }
    }

    //create Objects
     Work05 car1= new Car("Honda ", "HH1", 2022)
     Work05 car2= new Car("  ", "  ", 0)

    public static void main(String[] args)
    {

    }
}
