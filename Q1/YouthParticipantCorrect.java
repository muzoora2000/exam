public class YouthParticipantCorrect {
    private static int totalRegisteredYouths = 0;

    public YouthParticipantCorrect() {
        totalRegisteredYouths++;
    }

    public static void printProgramSummary() {
        System.out.println("Total registered youths: " + totalRegisteredYouths);
    }

    public static void main(String[] args) {
        new YouthParticipantCorrect();
        new YouthParticipantCorrect();
        printProgramSummary();
    }
}
