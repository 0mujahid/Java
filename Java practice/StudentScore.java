import java.io.IOException;

class StudentScores {
    public static void main(String[] args) {
        try {
            readScores(false);  // Passing false → file doesn't exist
        } catch (IOException e) {
            System.out.println("An Exception occurred!");
        }

        int[] scores = {85, 90, 120}; // Scores array
        for (int s : scores) {
            if (s < 0 || s > 100) {
                throw new RuntimeException("Invalid score: " + s);
            }
        }

        System.out.println("All scores are valid!");
    }

    public static void readScores(boolean fileExists) throws IOException {
        if (!fileExists) {
            throw new IOException("File not found!");
        }
        System.out.println("File read successfully.");
    }
}
