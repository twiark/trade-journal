import java.util.ArrayList;
import java.time.*;

public class Metrics { // This class takes in a trade object and calculates the metrics based on the
                       // trades you took, which we will later write in a report using Report.java

    private ArrayList<Trade> trades;

    public Metrics(ArrayList<Trade> trades) {
        this.trades = trades;
    }

    public double getTotalPnl() { // The profit or loss after your trades
        double pnl = 0.0;
        for (int i = 0; i < trades.size(); i++) {
            pnl += trades.get(i).getPnl();
        }
        return pnl;
    }

    public double getWinRate() { // % Of trades you win
        double wins = 0;
        int losses = 0;
        for (int i = 0; i < trades.size(); i++) {
            if (trades.get(i).getPnl() > 0) {
                wins++;
            } else if (trades.get(i).getPnl() <= 0) {
                losses++;
            }
        }

        double tot = wins + losses;

        if (tot != 0) {
            double winrate = wins / tot;
            return winrate;
        } else {
            return 0.0;
        }

    }

    public double getAvgGain() { // Average gain value
        int wins = 0;
        double positivePnl = 0;
        for (int i = 0; i < trades.size(); i++) {
            if (trades.get(i).getPnl() > 0) {
                wins++;
                positivePnl += trades.get(i).getPnl();
            }
        }

        if (wins != 0) {
            double avgGain = positivePnl / wins;

            return avgGain;
        } else {
            return 0.0;
        }

    }

    public double getAvgLoss() { // Average loss value
        int losses = 0;
        double negativePnl = 0;

        for (int i = 0; i < trades.size(); i++) {
            if (trades.get(i).getPnl() <= 0) {
                losses++;
                negativePnl += trades.get(i).getPnl();
            }
        }

        if (losses != 0) {
            double avgLoss = negativePnl / losses;

            return avgLoss;
        } else {
            return 0.0;
        }

    }

    public double getExpectancy() { // How much you can expect to make on a trade given your past data
        double expec = this.getWinRate() * this.getAvgGain() + (1 - this.getWinRate()) * this.getAvgLoss();
        return expec;
    }

    public double getMaxDrawdown() { // Drawdown is the largest amount your PNL has decreased after a peak
        double peak = 0;
        double accumulated = 0;
        double maxDrawdown = 0;
        for (int i = 0; i < trades.size(); i++) {
            accumulated += trades.get(i).getPnl();
            if (accumulated > peak) {
                peak = accumulated;
            }
            if (maxDrawdown > accumulated - peak) {
                maxDrawdown = accumulated - peak;
            }
        }
        return maxDrawdown;
    }

    public String getTimeWinRate() { // Returns the time period you had better results in your trades
        int earlyWins = 0; // Wins before 11 AM
        int middleWins = 0; // Wins between 11 AM and 2 PM
        int lateWins = 0; // Wins after 2 PM

        double earlyTrades = 0;
        double middleTrades = 0;
        double lateTrades = 0;

        double earlyWinRate = 0;
        double middleWinRate = 0;
        double lateWinRate = 0;

        LocalTime eleven = LocalTime.of(11, 00); // 11 AM
        LocalTime two = LocalTime.of(14, 00); // 2 PM
        for (int i = 0; i < trades.size(); i++) {
            if (trades.get(i).getPnl() > 0) {
                LocalTime t = trades.get(i).getTime();
                if (t.isBefore(eleven)) {
                    earlyWins++;
                } else if (t.equals(eleven) || (t.isAfter(eleven) && t.isBefore(two))) {
                    middleWins++;
                } else if (t.equals(two) || t.isAfter(two)) {
                    lateWins++;
                }
            }
        }

        for (int i = 0; i < trades.size(); i++) {
            LocalTime t = trades.get(i).getTime();
            if (t.isBefore(eleven)) {
                earlyTrades++;
            } else if (t.equals(eleven) || (t.isAfter(eleven) && t.isBefore(two))) {
                middleTrades++;
            } else if (t.equals(two) || t.isAfter(two)) {
                lateTrades++;
            }
        }

        if (earlyTrades != 0) {
            earlyWinRate = earlyWins / earlyTrades;
        }

        if (middleTrades != 0) {
            middleWinRate = middleWins / middleTrades;
        }

        if (lateTrades != 0) {
            lateWinRate = lateWins / lateTrades;
        }

        if (this.getWinRate() > 0) {
            if (earlyWinRate > middleWinRate) {
                if (earlyWinRate > lateWinRate) {
                    return "Your best trading session was in the morning, before 11 AM, with "
                            + String.format("%.1f", earlyWinRate * 100)
                            + "% win rate.";
                } else {
                    return "Your best trading session was later in the day, after 2 PM, with "
                            + String.format("%.1f", lateWinRate * 100)
                            + "% win rate.";
                }
            } else if (middleWinRate > lateWinRate) {
                return "Your best trading session was in the middle of the day, between 11 AM and 2 PM with "
                        + String.format("%.1f", middleWinRate * 100) + "% win rate.";
            } else {
                return "Your best trading session was later in the day, after 2 PM, with "
                        + String.format("%.1f", lateWinRate * 100)
                        + "% win rate.";
            }
        } else {
            return "No wins registered in the CSV file";
        }
    }
}
