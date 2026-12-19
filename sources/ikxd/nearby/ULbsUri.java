package ikxd.nearby;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ULbsUri extends Enum<ULbsUri> implements WireEnum {
    private static final /* synthetic */ ULbsUri[] $VALUES = null;
    public static final ProtoAdapter<ULbsUri> ADAPTER = null;
    public static final ULbsUri UNRECOGNIZED = null;
    public static final ULbsUri kUriULbsGetNearbyUsersReq = null;
    public static final ULbsUri kUriULbsGetNearbyUsersRes = null;
    public static final ULbsUri kUriULbsReportLocationReq = null;
    public static final ULbsUri kUriULbsReportLocationRes = null;
    public static final ULbsUri kUriULbsUriNone = null;
    private final int value;

    static {
        ULbsUri r0 = new ULbsUri("kUriULbsUriNone", 0, 0);
        kUriULbsUriNone = r0;
        ULbsUri r1 = new ULbsUri("kUriULbsReportLocationReq", 1, 1);
        kUriULbsReportLocationReq = r1;
        ULbsUri r3 = new ULbsUri("kUriULbsReportLocationRes", 2, 2);
        kUriULbsReportLocationRes = r3;
        ULbsUri r5 = new ULbsUri("kUriULbsGetNearbyUsersReq", 3, 3);
        kUriULbsGetNearbyUsersReq = r5;
        ULbsUri r7 = new ULbsUri("kUriULbsGetNearbyUsersRes", 4, 4);
        kUriULbsGetNearbyUsersRes = r7;
        ULbsUri r9 = new ULbsUri("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new ULbsUri[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(ULbsUri.class);
    }

    private ULbsUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ULbsUri fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return kUriULbsGetNearbyUsersRes;
    L16:
        return kUriULbsGetNearbyUsersReq;
    L18:
        return kUriULbsReportLocationRes;
    L20:
        return kUriULbsReportLocationReq;
    L22:
        return kUriULbsUriNone;
    }

    public static ULbsUri valueOf(String r1) {
        return (ULbsUri) Enum.valueOf(ULbsUri.class, r1);
    }

    public static ULbsUri[] values() {
        return (ULbsUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
