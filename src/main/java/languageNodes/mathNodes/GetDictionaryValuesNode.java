package languageNodes.mathNodes;

import nodes.DataType;
import nodes.MathNode;
import nodes.NodePin;

public class GetDictionaryValuesNode extends MathNode {
    private final NodePin[] pins = new NodePin[2];
    public GetDictionaryValuesNode()
    {
        pins[0] = new NodePin(this, "Dictionary", false, DataType.Dictionary);
        pins[1] = new NodePin(this, "Values", true, DataType.AnyCollection);
    }
    @Override
    public NodePin[] getPins() {
        return pins;
    }

    @Override
    public String getName() {
        return "Get Dictionary Values";
    }
}
