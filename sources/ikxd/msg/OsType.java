package ikxd.msg;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum OsType extends Enum<OsType> implements WireEnum {
    private static final /* synthetic */ OsType[] $VALUES = null;
    public static final ProtoAdapter<OsType> ADAPTER = null;
    public static final OsType ANDROID = null;
    public static final OsType BOTH = null;
    public static final OsType IOS = null;
    public static final OsType UNKNOWN = null;
    public static final OsType UNRECOGNIZED = null;
    private final int value;

    static {
        OsType r0 = new OsType(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, 0);
        UNKNOWN = r0;
        OsType r1 = new OsType("ANDROID", 1, 1);
        ANDROID = r1;
        OsType r3 = new OsType("IOS", 2, 2);
        IOS = r3;
        OsType r5 = new OsType("BOTH", 3, 3);
        BOTH = r5;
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
        return BOTH;
    L14:
        return IOS;
    L16:
        return ANDROID;
    L18:
        return UNKNOWN;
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
