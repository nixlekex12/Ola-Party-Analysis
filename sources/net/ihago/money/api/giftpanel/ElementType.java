package net.ihago.money.api.giftpanel;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ElementType extends Enum<ElementType> implements WireEnum {
    private static final /* synthetic */ ElementType[] $VALUES = null;
    public static final ProtoAdapter<ElementType> ADAPTER = null;
    public static final ElementType Img = null;
    public static final ElementType Text = null;
    public static final ElementType UNRECOGNIZED = null;
    private final int value;

    static {
        ElementType r0 = new ElementType("Text", 0, 0);
        Text = r0;
        ElementType r1 = new ElementType("Img", 1, 1);
        Img = r1;
        ElementType r3 = new ElementType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ElementType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ElementType.class);
    }

    private ElementType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ElementType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return Img;
    L10:
        return Text;
    }

    public static ElementType valueOf(String r1) {
        return (ElementType) Enum.valueOf(ElementType.class, r1);
    }

    public static ElementType[] values() {
        return (ElementType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
