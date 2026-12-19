package net.ihago.money.api.floatingmsg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ReplaceElementType extends Enum<ReplaceElementType> implements WireEnum {
    private static final /* synthetic */ ReplaceElementType[] $VALUES = null;
    public static final ProtoAdapter<ReplaceElementType> ADAPTER = null;
    public static final ReplaceElementType Img = null;
    public static final ReplaceElementType Text = null;
    public static final ReplaceElementType UNRECOGNIZED = null;
    private final int value;

    static {
        ReplaceElementType r0 = new ReplaceElementType("Text", 0, 0);
        Text = r0;
        ReplaceElementType r1 = new ReplaceElementType("Img", 1, 1);
        Img = r1;
        ReplaceElementType r3 = new ReplaceElementType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ReplaceElementType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ReplaceElementType.class);
    }

    private ReplaceElementType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ReplaceElementType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return Img;
    L10:
        return Text;
    }

    public static ReplaceElementType valueOf(String r1) {
        return (ReplaceElementType) Enum.valueOf(ReplaceElementType.class, r1);
    }

    public static ReplaceElementType[] values() {
        return (ReplaceElementType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
