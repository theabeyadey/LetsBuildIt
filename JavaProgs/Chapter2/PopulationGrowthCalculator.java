public class PopulationGrowthCalculator {
	public static void main(String[] args) {
		
        float currentWorldPoplulation = 8.34f;
        float annualWorldGrowthRate = 0.85f;

        float oneYearWorldPopulation = currentWorldPoplulation + (currentWorldPoplulation * (annualWorldGrowthRate / 100));

        float twoYearWorldPopulation = oneYearWorldPopulation + (oneYearWorldPopulation * (annualWorldGrowthRate / 100));

        float threeYearWorldPopulation = twoYearWorldPopulation + (twoYearWorldPopulation * (annualWorldGrowthRate / 100));

        float fourYearWorldPopulation = threeYearWorldPopulation + (threeYearWorldPopulation * (annualWorldGrowthRate / 100));

        float fiveYearWorldPopulation = fourYearWorldPopulation + (fourYearWorldPopulation * (annualWorldGrowthRate / 100));

        System.out.println("Estimated year one world population is " + oneYearWorldPopulation + " billion");

        System.out.println("Estimated year two world population is " + twoYearWorldPopulation + " billion");

        System.out.println("Estimated year three world population is " + threeYearWorldPopulation + " billion");

        System.out.println("Estimated year four world population is " + fourYearWorldPopulation + " billion");

        System.out.println("Estimated year five world population is " + fiveYearWorldPopulation + " billion");

        System.out.println(); System.out.println();


        for (int yearCounter = 1; yearCounter < 6; yearCounter++) {      
            float yearWorldPopulation = currentWorldPoplulation + (currentWorldPoplulation * (annualWorldGrowthRate / 100));

            currentWorldPoplulation = yearWorldPopulation;

            System.out.println("Estimated year " + yearCounter + " world population is " + yearWorldPopulation + " billion");
        }

	}


}
