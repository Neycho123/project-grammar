package bg.tu_varna.sit.b2.f22621666;

import java.util.HashMap;
import java.util.Map;

public class OperationRegistry {

    private static final Map<String, Operation> operations = new HashMap<>();

    static {

        operations.put("list", new ListOperation());
        operations.put("open", new OpenOperation());
        operations.put("print", new PrintOperation());
        operations.put("save", new SaveOperation());
        operations.put("addRule", new AddRuleOperation());
        operations.put("removeRule", new RemoveRuleOperation());
        operations.put("union", new UnionOperation());
        operations.put("concat", new ConcatOperation());
        operations.put("chomsky", new ChomskyOperation());
        operations.put("cyk", new CykOperation());
        operations.put("iter", new IterOperation());
        operations.put("empty", new EmptyOperation());
        operations.put("chomskify", new ChomskifyOperation());
    }

    public static Map<String, Operation> getOperations() {
        return operations;
    }

}
