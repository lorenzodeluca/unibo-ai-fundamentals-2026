package it.unibo.aima.missionari;

import aima.core.agent.Action;
import aima.core.agent.impl.DynamicAction;
import aima.core.search.framework.problem.ActionsFunction;
import java.util.HashSet;
import java.util.Set;

public class MCActionsFunction implements ActionsFunction {
    public static final Action M1 = new DynamicAction("1M");
    public static final Action C1 = new DynamicAction("1C");
    public static final Action M1C1 = new DynamicAction("1M1C");
    public static final Action M2 = new DynamicAction("2M");
    public static final Action C2 = new DynamicAction("2C");

    @Override
    public Set<Action> actions(Object state) {
        Set<Action> actions = new HashSet<>();
        actions.add(M1); actions.add(C1); actions.add(M1C1);
        actions.add(M2); actions.add(C2);
        return actions;
    }
}