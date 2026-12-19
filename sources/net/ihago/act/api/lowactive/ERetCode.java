package net.ihago.act.api.lowactive;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ERetCode extends Enum<ERetCode> implements WireEnum {
    private static final /* synthetic */ ERetCode[] $VALUES = null;
    public static final ProtoAdapter<ERetCode> ADAPTER = null;
    public static final ERetCode UNRECOGNIZED = null;
    public static final ERetCode kRetRedisFail = null;
    public static final ERetCode kRetSuccess = null;
    private final int value;

    static {
        ERetCode r0 = new ERetCode("kRetSuccess", 0, 0);
        kRetSuccess = r0;
        ERetCode r1 = new ERetCode("kRetRedisFail", 1, AdError.INTERNAL_ERROR_CODE);
        kRetRedisFail = r1;
        ERetCode r3 = new ERetCode("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ERetCode[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ERetCode.class);
    }

    private ERetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ERetCode fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 2001) goto L8;
        return UNRECOGNIZED;
    L8:
        return kRetRedisFail;
    L10:
        return kRetSuccess;
    }

    public static ERetCode valueOf(String r1) {
        return (ERetCode) Enum.valueOf(ERetCode.class, r1);
    }

    public static ERetCode[] values() {
        return (ERetCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
