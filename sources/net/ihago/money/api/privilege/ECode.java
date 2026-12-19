package net.ihago.money.api.privilege;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode FORBIDDEN = null;
    public static final ECode FREQUENTLY = null;
    public static final ECode OK = null;
    public static final ECode PARAM_ERR = null;
    public static final ECode PrivilegeNotExist = null;
    public static final ECode SEQ_REPEATED = null;
    public static final ECode SRV_ERR = null;
    public static final ECode UNAUTHORIZED = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("OK", 0, 0);
        OK = r0;
        ECode r1 = new ECode("SRV_ERR", 1, 1000);
        SRV_ERR = r1;
        ECode r3 = new ECode("PARAM_ERR", 2, 1001);
        PARAM_ERR = r3;
        ECode r5 = new ECode("UNAUTHORIZED", 3, 1002);
        UNAUTHORIZED = r5;
        ECode r7 = new ECode("FORBIDDEN", 4, 1003);
        FORBIDDEN = r7;
        ECode r9 = new ECode("FREQUENTLY", 5, 1004);
        FREQUENTLY = r9;
        ECode r11 = new ECode("SEQ_REPEATED", 6, 1005);
        SEQ_REPEATED = r11;
        ECode r13 = new ECode("PrivilegeNotExist", 7, AdError.SERVER_ERROR_CODE);
        PrivilegeNotExist = r13;
        ECode r12 = new ECode("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r12;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L23;
        if (r1 == 2000) goto L21;
        switch(r1) {
            case 1000: goto L19;
            case 1001: goto L17;
            case 1002: goto L15;
            case 1003: goto L13;
            case 1004: goto L11;
            case 1005: goto L9;
            default: goto L7;
        };
    L7:
        return UNRECOGNIZED;
    L9:
        return SEQ_REPEATED;
    L11:
        return FREQUENTLY;
    L13:
        return FORBIDDEN;
    L15:
        return UNAUTHORIZED;
    L17:
        return PARAM_ERR;
    L19:
        return SRV_ERR;
    L21:
        return PrivilegeNotExist;
    L23:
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
