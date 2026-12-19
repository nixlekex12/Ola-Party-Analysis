package net.ihago.base.api.accessrecords;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ERetCode extends Enum<ERetCode> implements WireEnum {
    private static final /* synthetic */ ERetCode[] $VALUES = null;
    public static final ProtoAdapter<ERetCode> ADAPTER = null;
    public static final ERetCode UNRECOGNIZED = null;
    public static final ERetCode kRetDaoErr = null;
    public static final ERetCode kRetNotMatchAB = null;
    public static final ERetCode kRetOK = null;
    private final int value;

    static {
        ERetCode r0 = new ERetCode("kRetOK", 0, 0);
        kRetOK = r0;
        ERetCode r1 = new ERetCode("kRetDaoErr", 1, AdError.INTERNAL_ERROR_CODE);
        kRetDaoErr = r1;
        ERetCode r3 = new ERetCode("kRetNotMatchAB", 2, AdError.CACHE_ERROR_CODE);
        kRetNotMatchAB = r3;
        ERetCode r5 = new ERetCode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ERetCode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ERetCode.class);
    }

    private ERetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ERetCode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 2001) goto L12;
        if (r1 == 2002) goto L10;
        return UNRECOGNIZED;
    L10:
        return kRetNotMatchAB;
    L12:
        return kRetDaoErr;
    L14:
        return kRetOK;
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
