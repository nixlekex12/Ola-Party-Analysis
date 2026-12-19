package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum DisbandType extends Enum<DisbandType> implements WireEnum {
    private static final /* synthetic */ DisbandType[] $VALUES = null;
    public static final ProtoAdapter<DisbandType> ADAPTER = null;
    public static final DisbandType DT_FAMILY_APPLY = null;
    public static final DisbandType DT_FAMILY_MANUAL = null;
    public static final DisbandType DT_FAMILY_WEED_OUT = null;
    public static final DisbandType DT_NONE = null;
    public static final DisbandType UNRECOGNIZED = null;
    private final int value;

    static {
        DisbandType r0 = new DisbandType("DT_NONE", 0, 0);
        DT_NONE = r0;
        DisbandType r1 = new DisbandType("DT_FAMILY_APPLY", 1, 1);
        DT_FAMILY_APPLY = r1;
        DisbandType r3 = new DisbandType("DT_FAMILY_MANUAL", 2, 2);
        DT_FAMILY_MANUAL = r3;
        DisbandType r5 = new DisbandType("DT_FAMILY_WEED_OUT", 3, 3);
        DT_FAMILY_WEED_OUT = r5;
        DisbandType r7 = new DisbandType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new DisbandType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(DisbandType.class);
    }

    private DisbandType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static DisbandType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return DT_FAMILY_WEED_OUT;
    L14:
        return DT_FAMILY_MANUAL;
    L16:
        return DT_FAMILY_APPLY;
    L18:
        return DT_NONE;
    }

    public static DisbandType valueOf(String r1) {
        return (DisbandType) Enum.valueOf(DisbandType.class, r1);
    }

    public static DisbandType[] values() {
        return (DisbandType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
