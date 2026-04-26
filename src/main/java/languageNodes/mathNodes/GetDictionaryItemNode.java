package languageNodes.mathNodes;

import nodes.DataType;
import nodes.MathNode;
import nodes.NodePin;

public class GetDictionaryItemNode extends MathNode {
    private final NodePin[] pins = new NodePin[3];
    public GetDictionaryItemNode()
    {
        pins[0] = new NodePin(this, "Dictionary", false, DataType.Dictionary);
        pins[1] = new NodePin(this, "Key", false, DataType.Any);
        pins[2] = new NodePin(this, "Value", true, DataType.Any);
    }
    @Override
    public NodePin[] getPins() {
        return pins;
    }

    @Override
    public String getName() {
        return "Get Dictionary Item";
    }
}
