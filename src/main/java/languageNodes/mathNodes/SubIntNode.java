package languageNodes.mathNodes;

import nodes.DataType;
import nodes.MathNode;
import nodes.NodePin;

public class SubIntNode extends MathNode {
    private final NodePin[] pins = new NodePin[3];
    public SubIntNode()
    {
        pins[0] = new NodePin(this, "A", false, DataType.Int);
        pins[1] = new NodePin(this, "B", false, DataType.Int);
        pins[2] = new NodePin(this, "Result", true, DataType.Int);
    }

    @Override
    public NodePin[] getPins() {
        return pins;
    }

    @Override
    public String getName() {
        return "Subtract Int";
    }
}
