package languageNodes.mathNodes;

import nodes.DataType;
import nodes.MathNode;
import nodes.NodePin;

public class GetDictionaryKeysNode extends MathNode {
    private final NodePin[] pins = new NodePin[2];
    public GetDictionaryKeysNode()
    {
        pins[0] = new NodePin(this, "Dictionary", false, DataType.Dictionary);
        pins[1] = new NodePin(this, "Keys", true, DataType.AnyCollection);
    }
    @Override
    public NodePin[] getPins() {
        return pins;
    }

    @Override
    public String getName() {
        return "Get Dictionary Keys";
    }
}
