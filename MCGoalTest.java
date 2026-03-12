package it.unibo.aima.missionari;

import aima.core.search.framework.problem.GoalTest;

public class MCGoalTest implements GoalTest {
    @Override
    public boolean isGoalState(Object state) {
        MCState s = (MCState) state;
        return s.m == 0 && s.c == 0 && s.b == 0;
    }
}