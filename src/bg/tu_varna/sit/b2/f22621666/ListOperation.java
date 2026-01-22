package bg.tu_varna.sit.b2.f22621666;

import java.util.Map;

public class ListOperation implements Operation {
    @Override
    public void execute(String[] args, Map<String, Grammar> grammars) {
        System.out.println("Available grammars:");
        for (String id : grammars.keySet()) {
            System.out.println(id);
            }
    }
}
