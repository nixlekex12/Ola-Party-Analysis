package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ExpandPkgType extends Enum<ExpandPkgType> implements WireEnum {
    private static final /* synthetic */ ExpandPkgType[] $VALUES = null;
    public static final ProtoAdapter<ExpandPkgType> ADAPTER = null;
    public static final ExpandPkgType ExpDefault = null;
    public static final ExpandPkgType ExpEtc2 = null;
    public static final ExpandPkgType ExpNone = null;
    public static final ExpandPkgType UNRECOGNIZED = null;
    private final int value;

    static {
        ExpandPkgType r0 = new ExpandPkgType("ExpNone", 0, 0);
        ExpNone = r0;
        ExpandPkgType r1 = new ExpandPkgType("ExpDefault", 1, 2);
        ExpDefault = r1;
        ExpandPkgType r3 = new ExpandPkgType("ExpEtc2", 2, 3);
        ExpEtc2 = r3;
        ExpandPkgType r6 = new ExpandPkgType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r6;
        $VALUES = new ExpandPkgType[]{r0, r1, r3, r6};
        ADAPTER = ProtoAdapter.newEnumAdapter(ExpandPkgType.class);
    }

    private ExpandPkgType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ExpandPkgType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 2) goto L12;
        if (r1 == 3) goto L10;
        return UNRECOGNIZED;
    L10:
        return ExpEtc2;
    L12:
        return ExpDefault;
    L14:
        return ExpNone;
    }

    public static ExpandPkgType valueOf(String r1) {
        return (ExpandPkgType) Enum.valueOf(ExpandPkgType.class, r1);
    }

    public static ExpandPkgType[] values() {
        return (ExpandPkgType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
