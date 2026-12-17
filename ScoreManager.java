//Created by: Member 3 (Gamification / score file)
//Tested by:Veronica 

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

// Saves real quiz results to scores.txt and reads them back for the leaderboard.
// File line format:  username,correct,total,percentage,points,date
public class ScoreManager {

    public static final String FILE_NAME = "scores.txt";

    // One line of the score file
    public static class ScoreRecord {
        public final String username;
        public final int correct;
        public final int total;
        public final double percentage;
        public final int points;
        public final String date;

        public ScoreRecord(String username, int correct, int total,
                           double percentage, int points, String date) {
            this.username = username;
            this.correct = correct;
            this.total = total;
            this.percentage = percentage;
            this.points = points;
            this.date = date;
        }
    }

    // Append one result to the file. Returns false if it could not be saved.
    public static boolean saveScore(String username, int correct, int total,
                                    double percentage, int points) {

        String name = username.replace(",", " ").trim();
        String date = LocalDateTime.now()
            .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

        String line = name + "," + correct + "," + total + ","
            + String.format(Locale.US, "%.1f", percentage) + ","
            + points + "," + date + System.lineSeparator();

        try {
            Files.write(Paths.get(FILE_NAME),
                line.getBytes(StandardCharsets.UTF_8),
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    // Read every saved result (bad lines are skipped)
    public static List<ScoreRecord> loadScores() {

        List<ScoreRecord> list = new ArrayList<>();
        Path path = Paths.get(FILE_NAME);

        if (!Files.exists(path)) {
            return list;
        }

        try {
            for (String line : Files.readAllLines(path, StandardCharsets.UTF_8)) {
                String[] p = line.split(",");
                if (p.length < 6) {
                    continue;
                }
                try {
                    list.add(new ScoreRecord(p[0],
                        Integer.parseInt(p[1].trim()),
                        Integer.parseInt(p[2].trim()),
                        Double.parseDouble(p[3].trim()),
                        Integer.parseInt(p[4].trim()),
                        p[5]));
                } catch (NumberFormatException ignored) {
                    // skip a damaged line
                }
            }
        } catch (IOException e) {
            // return what we have
        }
        return list;
    }

    // Best results first (points, then percentage)
    public static List<ScoreRecord> getTopScores(int limit) {

        List<ScoreRecord> all = loadScores();

        all.sort((a, b) -> {
            if (b.points != a.points) {
                return Integer.compare(b.points, a.points);
            }
            return Double.compare(b.percentage, a.percentage);
        });

        return all.size() > limit ? all.subList(0, limit) : all;
    }

    // Best points the user has ever got (0 if none)
    public static int getBestPoints(String username) {

        int best = 0;
        for (ScoreRecord r : loadScores()) {
            if (r.username.equalsIgnoreCase(username.trim())) {
                best = Math.max(best, r.points);
            }
        }
        return best;
    }

    // Leaderboard as plain text for a text area / dialog
    public static String getLeaderboardText(int limit) {

        List<ScoreRecord> top = getTopScores(limit);

        if (top.isEmpty()) {
            return "No scores yet. Be the first!";
        }

        StringBuilder sb = new StringBuilder();
        int rank = 1;
        for (ScoreRecord r : top) {
            sb.append(rank++).append(". ")
              .append(r.username).append("  -  ")
              .append(r.points).append(" pts  (")
              .append(String.format(Locale.US, "%.0f", r.percentage))
              .append("%)\n");
        }
        return sb.toString();
    }
}
