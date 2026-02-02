class WeatherAnalyzer {

    String cityName;
    int weekNo;
    int temp[] = new int[5];

    public void setDetails(String cityName, int weekNo) {
        this.cityName = cityName;
        this.weekNo = weekNo;
    }

    public void setTemperature(int t1, int t2, int t3, int t4, int t5) {
        this.temp[0] = t1;
        this.temp[1] = t2;
        this.temp[2] = t3;
        this.temp[3] = t4;
        this.temp[4] = t5;
    }

    public void hottestDay() {
        int max = temp[0];

        for(int i = 1; i < temp.length; i++) {
            if(temp[i] > max)
                max = temp[i];
        }

        System.out.println("City: " + cityName);
        System.out.println("Week No: " + weekNo);
        System.out.println("Hottest Temperature = " + max);
    }
}

public class Main1 {
    public static void main(String[] args) {

        WeatherAnalyzer w = new WeatherAnalyzer();

        w.setDetails("Pune", 1);
        w.setTemperature(30, 34, 28, 36, 32);
        w.hottestDay();
    }
}
