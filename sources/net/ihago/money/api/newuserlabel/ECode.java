package net.ihago.money.api.newuserlabel;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode ECodeOk = null;
    public static final ECode ECode_Invalid_Request = null;
    public static final ECode ECode_Invalid_User = null;
    public static final ECode ECode_Param_Invalid = null;
    public static final ECode ECode_Request_Freq = null;
    public static final ECode ECode_Server_Err = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("ECodeOk", 0, 0);
        ECodeOk = r0;
        ECode r1 = new ECode("ECode_Server_Err", 1, 3000);
        ECode_Server_Err = r1;
        ECode r3 = new ECode("ECode_Invalid_User", 2, AdError.MEDIATION_ERROR_CODE);
        ECode_Invalid_User = r3;
        ECode r5 = new ECode("ECode_Param_Invalid", 3, 3002);
        ECode_Param_Invalid = r5;
        ECode r7 = new ECode("ECode_Invalid_Request", 4, 3003);
        ECode_Invalid_Request = r7;
        ECode r9 = new ECode("ECode_Request_Freq", 5, 3004);
        ECode_Request_Freq = r9;
        ECode r11 = new ECode("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r0) {
        if (r0 == 0) goto L17;
        switch(r0) {
            case 3000: goto L15;
            case 3001: goto L13;
            case 3002: goto L11;
            case 3003: goto L9;
            case 3004: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return ECode_Request_Freq;
    L9:
        return ECode_Invalid_Request;
    L11:
        return ECode_Param_Invalid;
    L13:
        return ECode_Invalid_User;
    L15:
        return ECode_Server_Err;
    L17:
        return ECodeOk;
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
