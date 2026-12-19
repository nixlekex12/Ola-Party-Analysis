package net.ihago.money.api.partylive;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode MYSQL_ERROR = null;
    public static final ECode OK = null;
    public static final ECode PARAM_ERR = null;
    public static final ECode REDIS_ERROR = null;
    public static final ECode SERVER_ERROR = null;
    public static final ECode UNAUTHORIZED = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("OK", 0, 0);
        OK = r0;
        ECode r1 = new ECode("SERVER_ERROR", 1, 1000);
        SERVER_ERROR = r1;
        ECode r3 = new ECode("PARAM_ERR", 2, 1002);
        PARAM_ERR = r3;
        ECode r5 = new ECode("UNAUTHORIZED", 3, 1003);
        UNAUTHORIZED = r5;
        ECode r7 = new ECode("MYSQL_ERROR", 4, AdError.INTERNAL_ERROR_CODE);
        MYSQL_ERROR = r7;
        ECode r9 = new ECode("REDIS_ERROR", 5, AdError.CACHE_ERROR_CODE);
        REDIS_ERROR = r9;
        ECode r11 = new ECode("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1000) goto L24;
        if (r1 == 1002) goto L22;
        if (r1 == 1003) goto L20;
        if (r1 == 2001) goto L18;
        if (r1 == 2002) goto L16;
        return UNRECOGNIZED;
    L16:
        return REDIS_ERROR;
    L18:
        return MYSQL_ERROR;
    L20:
        return UNAUTHORIZED;
    L22:
        return PARAM_ERR;
    L24:
        return SERVER_ERROR;
    L26:
        return OK;
    }

    public static ECode valueOf(String r1) {
        return (ECode) Enum.valueOf(ECode.class, r1);
    }

    public static ECode[] values() {
        return (ECode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
