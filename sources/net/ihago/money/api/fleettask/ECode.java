package net.ihago.money.api.fleettask;

import com.facebook.ads.AdError;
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
    public static final ECode ECode_Join_Other = null;
    public static final ECode ECode_One_Create = null;
    public static final ECode ECode_One_Disband = null;
    public static final ECode ECode_Param_Error = null;
    public static final ECode ECode_Record_Not_Exist = null;
    public static final ECode ECode_S2s_Call_Error = null;
    public static final ECode ECode_Server_Error = null;
    public static final ECode ECode_Team_Audit = null;
    public static final ECode ECode_Team_Is_Full = null;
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
        ECode r10 = new ECode("ECode_Team_Is_Full", 9, AdError.SERVER_ERROR_CODE);
        ECode_Team_Is_Full = r10;
        ECode r8 = new ECode("ECode_Team_Audit", 10, AdError.INTERNAL_ERROR_CODE);
        ECode_Team_Audit = r8;
        ECode r6 = new ECode("ECode_One_Disband", 11, AdError.CACHE_ERROR_CODE);
        ECode_One_Disband = r6;
        ECode r4 = new ECode("ECode_One_Create", 12, AdError.INTERNAL_ERROR_2003);
        ECode_One_Create = r4;
        ECode r2 = new ECode("ECode_Join_Other", 13, AdError.INTERNAL_ERROR_2004);
        ECode_Join_Other = r2;
        ECode r14 = new ECode("UNRECOGNIZED", 14, -1);
        UNRECOGNIZED = r14;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r0) {
        if (r0 == 0) goto L34;
        switch(r0) {
            case 1000: goto L32;
            case 1001: goto L30;
            case 1002: goto L28;
            case 1003: goto L26;
            case 1004: goto L24;
            case 1005: goto L22;
            case 1006: goto L20;
            case 1007: goto L18;
            default: goto L4;
        };
    L4:
        switch(r0) {
            case 2000: goto L16;
            case 2001: goto L14;
            case 2002: goto L12;
            case 2003: goto L10;
            case 2004: goto L8;
            default: goto L6;
        };
    L6:
        return UNRECOGNIZED;
    L8:
        return ECode_Join_Other;
    L10:
        return ECode_One_Create;
    L12:
        return ECode_One_Disband;
    L14:
        return ECode_Team_Audit;
    L16:
        return ECode_Team_Is_Full;
    L18:
        return ECode_Invalid_Request;
    L20:
        return ECode_Invalid_User;
    L22:
        return ECode_Act_IsOver;
    L24:
        return ECode_Param_Error;
    L26:
        return ECode_S2s_Call_Error;
    L28:
        return ECode_Record_Not_Exist;
    L30:
        return ECode_Frequency_Error;
    L32:
        return ECode_Server_Error;
    L34:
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
