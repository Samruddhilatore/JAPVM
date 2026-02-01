class MCQTest {

    private int students = 20;
    private int questions = 20;

    int[] key = {1,2,3,4,1,2,3,4,1,2,3,4,1,2,3,4,1,2,3,4};

    int[][] answers = {
        {1,2,3,1,1,2,3,4,1,2,2,4,1,2,3,3,1,2,3,4},
        {1,1,3,4,3,2,4,2,1,1,3,4,2,2,4,4,1,2,3,2},
        {1,2,3,4,1,1,2,4,2,2,1,4,1,2,3,2,1,3,3,4},
        {1,2,2,4,1,2,3,4,1,1,3,4,2,2,3,4,1,2,4,3},
        {1,2,3,2,1,2,3,2,1,2,4,4,3,2,3,4,1,2,3,4},
        {1,1,3,4,1,2,4,4,4,2,3,4,1,2,3,4,2,2,3,1},
        {1,2,3,4,1,2,3,4,4,1,3,4,1,2,3,4,1,2,3,4},
        {1,2,3,4,2,2,3,3,3,2,3,1,1,2,4,4,1,1,3,4},
        {1,2,3,4,1,2,3,3,1,2,3,4,1,2,2,4,1,2,3,2},
        {2,2,3,4,1,2,3,4,1,2,4,4,1,2,3,4,1,1,3,4},
        {2,2,3,4,1,2,3,1,4,2,3,4,1,1,3,4,1,2,4,4},
        {1,2,4,4,1,2,3,4,1,2,3,1,2,2,3,4,1,2,3,2},
        {1,2,3,4,1,2,4,4,2,2,3,4,1,2,3,4,1,2,3,4},
        {1,2,3,4,1,2,3,4,3,2,3,4,1,2,3,4,1,2,3,4},
        {1,2,3,4,1,2,3,4,1,2,3,2,1,2,3,4,1,2,3,1},
        {1,2,3,2,1,2,3,4,1,1,3,4,1,2,3,4,1,2,2,4},
        {1,2,3,4,1,2,2,4,2,2,3,4,1,2,3,4,1,2,3,2},
        {2,2,3,4,1,2,3,4,1,2,3,4,1,2,3,4,1,2,4,1},
        {1,2,3,2,1,2,3,4,1,1,3,4,1,2,3,4,1,2,2,4},
        {1,2,3,4,1,2,3,4,1,2,1,4,1,2,3,4,1,2,3,4},
};

    int[] marks = new int[students];

    void calculateResult() {
        System.out.println("RESULT");
        for(int i = 0; i < students; i++) {
            int score = 0;
            for(int j = 0; j < questions; j++) {
                if(answers[i][j] == key[j]) {
                    score++;
                }
            }
            marks[i] = score;
            System.out.println("Student " + (i+1) + " : " + score + "/20 "+  getStatus(score));
        }
    }

    static String getStatus(int marks) {

    if(marks > 15)
        return "Selected";
    else
        return "Not Selected";
    }

    static void highestMarks() {
        int highest = marks[0];
        int topper = 1;
        for(int i = 1; i < students; i++) {
            if(marks[i] > highest) {
                highest = marks[i];
                topper = i+1;
            }
        }
         System.out.println("Topper: Student " + topper);
        System.out.println("Highest Marks: " + highest);
    }

    public static void main(String[] args) {
        MCQTest obj = new MCQTest();
        obj.calculateResult();
        obj.highestMarks();
    }
}
