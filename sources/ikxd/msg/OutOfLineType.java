package ikxd.msg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum OutOfLineType extends Enum<OutOfLineType> implements WireEnum {
    private static final /* synthetic */ OutOfLineType[] $VALUES = null;
    public static final ProtoAdapter<OutOfLineType> ADAPTER = null;
    public static final OutOfLineType UNRECOGNIZED = null;
    public static final OutOfLineType kOutOfLineTypeDefault = null;
    private final int value;

    static {
        OutOfLineType r0 = new OutOfLineType("kOutOfLineTypeDefault", 0, 0);
        kOutOfLineTypeDefault = r0;
        OutOfLineType r1 = new OutOfLineType("UNRECOGNIZED", 1, -1);
        UNRECOGNIZED = r1;
        $VALUES = new OutOfLineType[]{r0, r1};
        ADAPTER = ProtoAdapter.newEnumAdapter(OutOfLineType.class);
    }

    private OutOfLineType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static OutOfLineType fromValue(int r0) {
        if (r0 == 0) goto L6;
        return UNRECOGNIZED;
    L6:
        return kOutOfLineTypeDefault;
    }

    public static OutOfLineType valueOf(String r1) {
        return (OutOfLineType) Enum.valueOf(OutOfLineType.class, r1);
    }

    public static OutOfLineType[] values() {
        return (OutOfLineType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
