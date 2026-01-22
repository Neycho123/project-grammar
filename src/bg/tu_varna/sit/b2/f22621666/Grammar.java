package bg.tu_varna.sit.b2.f22621666;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Grammar implements Serializable {
    private final ArrayList<String> rules;
    private final String startSymbol;

    public Grammar(ArrayList<String> rules, String startSymbol)
    {
        this.rules = rules;
        this.startSymbol = startSymbol;
    }

    public List<String> getRules()
    {
        return rules;
    }

    public String getStartSymbol()
    {
        return startSymbol;
    }
}
