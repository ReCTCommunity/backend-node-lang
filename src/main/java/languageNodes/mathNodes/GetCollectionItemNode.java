package languageNodes.mathNodes;

import nodes.DataType;
import nodes.MathNode;
import nodes.NodePin;

public class GetCollectionItemNode extends MathNode {
    private final NodePin[] pins = new NodePin[3];
    public GetCollectionItemNode()
    {
        pins[0] = new NodePin(this, "Collection", false, DataType.Any);
        pins[1] = new NodePin(this, "Index", false, DataType.Int);
        pins[2] = new NodePin(this, "Item", true, DataType.Any);
    }
    @Override
    public NodePin[] getPins() {
        return pins;
    }

    @Override
    public String getName() {
        return "Get Collection Item";
    }
}
