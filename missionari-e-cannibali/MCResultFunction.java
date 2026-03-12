import aima.core.agent.Action;
import aima.core.search.framework.problem.ResultFunction;

public class MCResultFunction implements ResultFunction {
    @Override
    public Object result(Object s, Action a) {
        MCState curr = (MCState) s;
        int delta = (curr.b == 1) ? -1 : 1;
        int nm = curr.m, nc = curr.c, nb = 1 - curr.b;

        if (a.equals(MCActionsFunction.M1)) nm += delta;
        else if (a.equals(MCActionsFunction.C1)) nc += delta;
        else if (a.equals(MCActionsFunction.M1C1)) { nm += delta; nc += delta; }
        else if (a.equals(MCActionsFunction.M2)) nm += 2 * delta;
        else if (a.equals(MCActionsFunction.C2)) nc += 2 * delta;

        MCState newState = new MCState(nm, nc, nb);
        return newState.isValid() ? newState : curr;
    }
}