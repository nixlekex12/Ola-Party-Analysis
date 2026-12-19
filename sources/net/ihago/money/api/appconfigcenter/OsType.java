package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum OsType extends Enum<OsType> implements WireEnum {
    private static final /* synthetic */ OsType[] $VALUES = null;
    public static final ProtoAdapter<OsType> ADAPTER = null;
    public static final OsType All = null;
    public static final OsType Android = null;
    public static final OsType Ios = null;
    public static final OsType Other = null;
    public static final OsType UNRECOGNIZED = null;
    private final int value;

    static {
        OsType r0 = new OsType("All", 0, 0);
        All = r0;
        OsType r1 = new OsType("Android", 1, 1);
        Android = r1;
        OsType r3 = new OsType("Ios", 2, 2);
        Ios = r3;
        OsType r5 = new OsType("Other", 3, 3);
        Other = r5;
        OsType r7 = new OsType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new OsType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(OsType.class);
    }

    private OsType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static OsType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return Other;
    L14:
        return Ios;
    L16:
        return Android;
    L18:
        return All;
    }

    public static OsType valueOf(String r1) {
        return (OsType) Enum.valueOf(OsType.class, r1);
    }

    public static OsType[] values() {
        return (OsType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
