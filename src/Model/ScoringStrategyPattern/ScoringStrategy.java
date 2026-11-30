package Model.ScoringStrategyPattern;

import Model.Session.Statistic;

public interface ScoringStrategy {
    int calculateFinalScore(Statistic statistic);
}
