package net.ihago.money.api.throwthunder;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode ECode_Has_Not_Permission = null;
    public static final ECode ECode_Mic_User_NotEnough = null;
    public static final ECode ECode_Mic_User_Stand_Up = null;
    public static final ECode ECode_OK = null;
    public static final ECode ECode_On_Game = null;
    public static final ECode ECode_Open_Calculator_Fail = null;
    public static final ECode ECode_Param_Invalid = null;
    public static final ECode ECode_Room_Cannot_Open = null;
    public static final ECode ECode_Room_Switch_Cp = null;
    public static final ECode ECode_Server_Error = null;
    public static final ECode ECode_User_Invalid = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("ECode_OK", 0, 0);
        ECode_OK = r0;
        ECode r1 = new ECode("ECode_Param_Invalid", 1, 3000);
        ECode_Param_Invalid = r1;
        ECode r3 = new ECode("ECode_User_Invalid", 2, AdError.MEDIATION_ERROR_CODE);
        ECode_User_Invalid = r3;
        ECode r5 = new ECode("ECode_Server_Error", 3, 3002);
        ECode_Server_Error = r5;
        ECode r7 = new ECode("ECode_Mic_User_NotEnough", 4, 4000);
        ECode_Mic_User_NotEnough = r7;
        ECode r9 = new ECode("ECode_Mic_User_Stand_Up", 5, 4001);
        ECode_Mic_User_Stand_Up = r9;
        ECode r11 = new ECode("ECode_Has_Not_Permission", 6, 4002);
        ECode_Has_Not_Permission = r11;
        ECode r13 = new ECode("ECode_Open_Calculator_Fail", 7, 4003);
        ECode_Open_Calculator_Fail = r13;
        ECode r12 = new ECode("ECode_On_Game", 8, 4004);
        ECode_On_Game = r12;
        ECode r10 = new ECode("ECode_Room_Cannot_Open", 9, 4005);
        ECode_Room_Cannot_Open = r10;
        ECode r8 = new ECode("ECode_Room_Switch_Cp", 10, 4006);
        ECode_Room_Switch_Cp = r8;
        ECode r6 = new ECode("UNRECOGNIZED", 11, -1);
        UNRECOGNIZED = r6;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r0) {
        if (r0 == 0) goto L28;
        switch(r0) {
            case 3000: goto L26;
            case 3001: goto L24;
            case 3002: goto L22;
            default: goto L4;
        };
    L4:
        switch(r0) {
            case 4000: goto L20;
            case 4001: goto L18;
            case 4002: goto L16;
            case 4003: goto L14;
            case 4004: goto L12;
            case 4005: goto L10;
            case 4006: goto L8;
            default: goto L6;
        };
    L6:
        return UNRECOGNIZED;
    L8:
        return ECode_Room_Switch_Cp;
    L10:
        return ECode_Room_Cannot_Open;
    L12:
        return ECode_On_Game;
    L14:
        return ECode_Open_Calculator_Fail;
    L16:
        return ECode_Has_Not_Permission;
    L18:
        return ECode_Mic_User_Stand_Up;
    L20:
        return ECode_Mic_User_NotEnough;
    L22:
        return ECode_Server_Error;
    L24:
        return ECode_User_Invalid;
    L26:
        return ECode_Param_Invalid;
    L28:
        return ECode_OK;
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
