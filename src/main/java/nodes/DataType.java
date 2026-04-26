package nodes;

import imgui.ImColor;

public enum DataType {
    Bool("#e8a95d", false, true),
    String("#8ae065", false, true),
    Int("#6567e0", false, true),
    Float("#65a7e0", false, true),

    Variable("#65a7e0", false, false),

    BoolCollection("#e69c43", true, false),
    StringCollection("#63c439", true, false),
    IntCollection("#3335ab", true, false),
    FloatCollection("#286da8", true, false),

    Any("#b342f5", false, false),
    AnyCollection("#b342f5", true, false),

    Dictionary("#cafa87", false, false);

    //Type("#0fb800", false),
    //TypeCollection("#0fb800", true);

    public final int PinColor;
    public final boolean IsCollection;
    public final boolean CanBeLiteral;
    DataType(String pinColor, boolean isCollection, boolean canBeLiteral)
    {
        PinColor = ImColor.rgbToColor(pinColor);
        IsCollection = isCollection;
        CanBeLiteral = canBeLiteral;
    }
}
