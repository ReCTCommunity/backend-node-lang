package languageNodes.mathNodes;

import nodes.DataType;
import nodes.MathNode;
import nodes.NodePin;

public class EqualsNode extends MathNode {
    private final NodePin[] pins = new NodePin[3];
    public EqualsNode()
    {
        pins[0] = new NodePin(this, "A", false, DataType.Any);
        pins[1] = new NodePin(this, "B", false, DataType.Any);
        pins[2] = new NodePin(this, "Result", true, DataType.Bool);
    }
    @Override
    public NodePin[] getPins() {
        return pins;
    }

    @Override
    public String getName() {
        return "Equals";
    }
}
