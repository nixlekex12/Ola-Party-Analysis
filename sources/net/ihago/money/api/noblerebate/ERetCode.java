package net.ihago.money.api.noblerebate;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ERetCode extends Enum<ERetCode> implements WireEnum {
    private static final /* synthetic */ ERetCode[] $VALUES = null;
    public static final ProtoAdapter<ERetCode> ADAPTER = null;
    public static final ERetCode RET_CODE_OK = null;
    public static final ERetCode RET_CODE_PARAM_ERR = null;
    public static final ERetCode RET_CODE_SERVER_ERR = null;
    public static final ERetCode UNRECOGNIZED = null;
    private final int value;

    static {
        ERetCode r0 = new ERetCode("RET_CODE_OK", 0, 0);
        RET_CODE_OK = r0;
        ERetCode r1 = new ERetCode("RET_CODE_PARAM_ERR", 1, 1000);
        RET_CODE_PARAM_ERR = r1;
        ERetCode r3 = new ERetCode("RET_CODE_SERVER_ERR", 2, AdError.SERVER_ERROR_CODE);
        RET_CODE_SERVER_ERR = r3;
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
        if (r1 == 1000) goto L12;
        if (r1 == 2000) goto L10;
        return UNRECOGNIZED;
    L10:
        return RET_CODE_SERVER_ERR;
    L12:
        return RET_CODE_PARAM_ERR;
    L14:
        return RET_CODE_OK;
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
