package commodity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum LabelType extends Enum<LabelType> implements WireEnum {
    private static final /* synthetic */ LabelType[] $VALUES = null;
    public static final ProtoAdapter<LabelType> ADAPTER = null;
    public static final LabelType LabelTypeDynamic = null;
    public static final LabelType LabelTypeNone = null;
    public static final LabelType LabelTypeStatic = null;
    public static final LabelType UNRECOGNIZED = null;
    private final int value;

    static {
        LabelType r0 = new LabelType("LabelTypeNone", 0, 0);
        LabelTypeNone = r0;
        LabelType r1 = new LabelType("LabelTypeStatic", 1, 1);
        LabelTypeStatic = r1;
        LabelType r3 = new LabelType("LabelTypeDynamic", 2, 2);
        LabelTypeDynamic = r3;
        LabelType r5 = new LabelType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new LabelType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(LabelType.class);
    }

    private LabelType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static LabelType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return LabelTypeDynamic;
    L12:
        return LabelTypeStatic;
    L14:
        return LabelTypeNone;
    }

    public static LabelType valueOf(String r1) {
        return (LabelType) Enum.valueOf(LabelType.class, r1);
    }

    public static LabelType[] values() {
        return (LabelType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
