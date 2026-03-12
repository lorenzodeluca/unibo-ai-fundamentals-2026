package it.unibo.aima.missionari;

import aima.core.search.framework.SearchAgent;
import aima.core.search.framework.problem.Problem;
import aima.core.search.framework.qsearch.GraphSearch;
import aima.core.search.uninformed.BreadthFirstSearch;

public class MCDemo {
    public static void main(String[] args) {
        MCState init = new MCState(3, 3, 1);
        Problem problem = new Problem(init, new MCActionsFunction(), 
                                     new MCResultFunction(), new MCGoalTest());

        try {
            // Usiamo GraphSearch per evitare loop infiniti (fondamentale!)
            BreadthFirstSearch search = new BreadthFirstSearch(new GraphSearch());
            SearchAgent agent = new SearchAgent(problem, search);

            System.out.println("Soluzione trovata:");
            agent.getActions().forEach(System.out::println);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}