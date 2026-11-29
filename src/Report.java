import java.io.*;

public class Report {
    private Metrics m;

    public Report(Metrics m) {
        this.m = m;
    }

    public void getReport() {
        try {
            PrintWriter pw = new PrintWriter(new FileOutputStream("TRADES_REPORT.txt"));

            pw.println("------ TRADES REPORT  ------");
            pw.println("");
            pw.println("Total PNL: $" + String.format("%.2f", m.getTotalPnl()));
            pw.println("Winrate: " + String.format("%.1f", (m.getWinRate() * 100)) + "%"); // We multiply by 100 here
                                                                                           // because in "Metrics.java"
                                                                                           // the expectancy formula
                                                                                           // needs "raw %"
            pw.println("Average Win Value: $" + String.format("%.2f", m.getAvgGain()));
            pw.println("Average Loss Value: $-" + String.format("%.2f", (m.getAvgLoss() * -1)));
            pw.println("Expectancy: $" + String.format("%.2f", m.getExpectancy()));
            pw.println("----------------------------");
            pw.println("---- ADDITIONAL METRICS ----");
            pw.println("Maximum Drawdown: $-" + String.format("%.2f", (m.getMaxDrawdown() * -1)));
            pw.println("Best winrate by time: " + m.getTimeWinRate());
            pw.close();
        } catch (IOException e) {
            IO.println("IO Exception Error.");
        }
    }
}
