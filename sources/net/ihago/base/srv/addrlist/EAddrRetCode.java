package net.ihago.base.srv.addrlist;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EAddrRetCode extends Enum<EAddrRetCode> implements WireEnum {
    private static final /* synthetic */ EAddrRetCode[] $VALUES = null;
    public static final ProtoAdapter<EAddrRetCode> ADAPTER = null;
    public static final EAddrRetCode UNRECOGNIZED = null;
    public static final EAddrRetCode kAddrRetCodeDBErr = null;
    public static final EAddrRetCode kAddrRetCodeSuccess = null;
    private final int value;

    static {
        EAddrRetCode r0 = new EAddrRetCode("kAddrRetCodeSuccess", 0, 0);
        kAddrRetCodeSuccess = r0;
        EAddrRetCode r1 = new EAddrRetCode("kAddrRetCodeDBErr", 1, 2);
        kAddrRetCodeDBErr = r1;
        EAddrRetCode r3 = new EAddrRetCode("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EAddrRetCode[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EAddrRetCode.class);
    }

    private EAddrRetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EAddrRetCode fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 2) goto L8;
        return UNRECOGNIZED;
    L8:
        return kAddrRetCodeDBErr;
    L10:
        return kAddrRetCodeSuccess;
    }

    public static EAddrRetCode valueOf(String r1) {
        return (EAddrRetCode) Enum.valueOf(EAddrRetCode.class, r1);
    }

    public static EAddrRetCode[] values() {
        return (EAddrRetCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
