package net.ihago.money.api.commemorativecoin;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode ECodeOk = null;
    public static final ECode ECode_Act_IsOver = null;
    public static final ECode ECode_Frequency_Error = null;
    public static final ECode ECode_Invalid_Request = null;
    public static final ECode ECode_Invalid_User = null;
    public static final ECode ECode_Param_Error = null;
    public static final ECode ECode_Record_Not_Exist = null;
    public static final ECode ECode_S2s_Call_Error = null;
    public static final ECode ECode_Server_Error = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("ECodeOk", 0, 0);
        ECodeOk = r0;
        ECode r1 = new ECode("ECode_Server_Error", 1, 1000);
        ECode_Server_Error = r1;
        ECode r3 = new ECode("ECode_Frequency_Error", 2, 1001);
        ECode_Frequency_Error = r3;
        ECode r5 = new ECode("ECode_Record_Not_Exist", 3, 1002);
        ECode_Record_Not_Exist = r5;
        ECode r7 = new ECode("ECode_S2s_Call_Error", 4, 1003);
        ECode_S2s_Call_Error = r7;
        ECode r9 = new ECode("ECode_Param_Error", 5, 1004);
        ECode_Param_Error = r9;
        ECode r11 = new ECode("ECode_Act_IsOver", 6, 1005);
        ECode_Act_IsOver = r11;
        ECode r13 = new ECode("ECode_Invalid_User", 7, 1006);
        ECode_Invalid_User = r13;
        ECode r12 = new ECode("ECode_Invalid_Request", 8, 1007);
        ECode_Invalid_Request = r12;
        ECode r10 = new ECode("UNRECOGNIZED", 9, -1);
        UNRECOGNIZED = r10;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r0) {
        if (r0 == 0) goto L23;
        switch(r0) {
            case 1000: goto L21;
            case 1001: goto L19;
            case 1002: goto L17;
            case 1003: goto L15;
            case 1004: goto L13;
            case 1005: goto L11;
            case 1006: goto L9;
            case 1007: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return ECode_Invalid_Request;
    L9:
        return ECode_Invalid_User;
    L11:
        return ECode_Act_IsOver;
    L13:
        return ECode_Param_Error;
    L15:
        return ECode_S2s_Call_Error;
    L17:
        return ECode_Record_Not_Exist;
    L19:
        return ECode_Frequency_Error;
    L21:
        return ECode_Server_Error;
    L23:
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
