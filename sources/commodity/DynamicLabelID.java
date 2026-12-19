package commodity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum DynamicLabelID extends Enum<DynamicLabelID> implements WireEnum {
    private static final /* synthetic */ DynamicLabelID[] $VALUES = null;
    public static final ProtoAdapter<DynamicLabelID> ADAPTER = null;
    public static final DynamicLabelID DynamicLabelDiscount = null;
    public static final DynamicLabelID DynamicLabelIDNone = null;
    public static final DynamicLabelID DynamicLabelNew = null;
    public static final DynamicLabelID UNRECOGNIZED = null;
    private final int value;

    static {
        DynamicLabelID r0 = new DynamicLabelID("DynamicLabelIDNone", 0, 0);
        DynamicLabelIDNone = r0;
        DynamicLabelID r1 = new DynamicLabelID("DynamicLabelNew", 1, 1);
        DynamicLabelNew = r1;
        DynamicLabelID r3 = new DynamicLabelID("DynamicLabelDiscount", 2, 2);
        DynamicLabelDiscount = r3;
        DynamicLabelID r5 = new DynamicLabelID("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new DynamicLabelID[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(DynamicLabelID.class);
    }

    private DynamicLabelID(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static DynamicLabelID fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return DynamicLabelDiscount;
    L12:
        return DynamicLabelNew;
    L14:
        return DynamicLabelIDNone;
    }

    public static DynamicLabelID valueOf(String r1) {
        return (DynamicLabelID) Enum.valueOf(DynamicLabelID.class, r1);
    }

    public static DynamicLabelID[] values() {
        return (DynamicLabelID[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
