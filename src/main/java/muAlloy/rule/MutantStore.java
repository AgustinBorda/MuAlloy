package muAlloy.rule;

import java.util.ArrayList;
import java.util.List;

public class MutantStore {

    private final List<String> mutants;
    private final List<String> killingExpressions;
    private static MutantStore instance;

    private MutantStore() {
        mutants = new ArrayList<>();
        killingExpressions = new ArrayList<>();
        instance = this;
    }

    public static MutantStore getInstance() {
        if(instance == null) {
            return new MutantStore();
        }
        return instance;
    }

    public void addMutant(String mutant, String killExpression) {
        mutants.add(mutant);
        killingExpressions.add(killExpression);
    }

    public List<String> getKillingExpressions() {
        return killingExpressions;
    }

    public List<String> getMutants() {
        return mutants;
    }


}
