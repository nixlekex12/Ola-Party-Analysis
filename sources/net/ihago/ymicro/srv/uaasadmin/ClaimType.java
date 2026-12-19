package net.ihago.ymicro.srv.uaasadmin;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ClaimType extends Enum<ClaimType> implements WireEnum {
    private static final /* synthetic */ ClaimType[] $VALUES = null;
    public static final ProtoAdapter<ClaimType> ADAPTER = null;
    public static final ClaimType UNRECOGNIZED = null;
    public static final ClaimType kCTDefault = null;
    public static final ClaimType kCTMobileChangebound = null;
    public static final ClaimType kCTThirdpartyChangebound = null;
    public static final ClaimType kCTUnknown = null;
    private final int value;

    static {
        ClaimType r0 = new ClaimType("kCTDefault", 0, 0);
        kCTDefault = r0;
        ClaimType r1 = new ClaimType("kCTMobileChangebound", 1, 1);
        kCTMobileChangebound = r1;
        ClaimType r3 = new ClaimType("kCTThirdpartyChangebound", 2, 2);
        kCTThirdpartyChangebound = r3;
        ClaimType r5 = new ClaimType("kCTUnknown", 3, -1);
        kCTUnknown = r5;
        ClaimType r7 = new ClaimType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ClaimType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ClaimType.class);
    }

    private ClaimType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ClaimType fromValue(int r1) {
        if (r1 == (-1)) goto L18;
        if (r1 == 0) goto L16;
        if (r1 == 1) goto L14;
        if (r1 == 2) goto L12;
        return UNRECOGNIZED;
    L12:
        return kCTThirdpartyChangebound;
    L14:
        return kCTMobileChangebound;
    L16:
        return kCTDefault;
    L18:
        return kCTUnknown;
    }

    public static ClaimType valueOf(String r1) {
        return (ClaimType) Enum.valueOf(ClaimType.class, r1);
    }

    public static ClaimType[] values() {
        return (ClaimType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
