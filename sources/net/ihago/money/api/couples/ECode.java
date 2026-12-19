package net.ihago.money.api.couples;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode ECodeOk = null;
    public static final ECode ECode_CpNum_Limit = null;
    public static final ECode ECode_Every_Day_Hug = null;
    public static final ECode ECode_Gift_Or_Diamond_Not_Enough = null;
    public static final ECode ECode_Invalid_Declaration = null;
    public static final ECode ECode_Invalid_User = null;
    public static final ECode ECode_Is_Cp = null;
    public static final ECode ECode_Logic_Err = null;
    public static final ECode ECode_My_CP_Limit = null;
    public static final ECode ECode_Not_Over_Age = null;
    public static final ECode ECode_Other_Apply = null;
    public static final ECode ECode_Other_CP_Limit = null;
    public static final ECode ECode_Param_Invalid = null;
    public static final ECode ECode_Price_Not_Match = null;
    public static final ECode ECode_Req_Frequent = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("ECodeOk", 0, 0);
        ECodeOk = r0;
        ECode r1 = new ECode("ECode_Logic_Err", 1, 3000);
        ECode_Logic_Err = r1;
        ECode r3 = new ECode("ECode_Invalid_User", 2, AdError.MEDIATION_ERROR_CODE);
        ECode_Invalid_User = r3;
        ECode r5 = new ECode("ECode_Every_Day_Hug", 3, 3002);
        ECode_Every_Day_Hug = r5;
        ECode r7 = new ECode("ECode_Invalid_Declaration", 4, 3003);
        ECode_Invalid_Declaration = r7;
        ECode r9 = new ECode("ECode_CpNum_Limit", 5, 3004);
        ECode_CpNum_Limit = r9;
        ECode r11 = new ECode("ECode_Not_Over_Age", 6, 3005);
        ECode_Not_Over_Age = r11;
        ECode r13 = new ECode("ECode_Param_Invalid", 7, 3006);
        ECode_Param_Invalid = r13;
        ECode r12 = new ECode("ECode_Gift_Or_Diamond_Not_Enough", 8, 3007);
        ECode_Gift_Or_Diamond_Not_Enough = r12;
        ECode r10 = new ECode("ECode_Is_Cp", 9, 3008);
        ECode_Is_Cp = r10;
        ECode r8 = new ECode("ECode_Price_Not_Match", 10, 3009);
        ECode_Price_Not_Match = r8;
        ECode r6 = new ECode("ECode_Req_Frequent", 11, 3010);
        ECode_Req_Frequent = r6;
        ECode r4 = new ECode("ECode_My_CP_Limit", 12, 3011);
        ECode_My_CP_Limit = r4;
        ECode r2 = new ECode("ECode_Other_CP_Limit", 13, 3012);
        ECode_Other_CP_Limit = r2;
        ECode r14 = new ECode("ECode_Other_Apply", 14, 3013);
        ECode_Other_Apply = r14;
        ECode r15 = new ECode("UNRECOGNIZED", 15, -1);
        UNRECOGNIZED = r15;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r0) {
        if (r0 == 0) goto L35;
        switch(r0) {
            case 3000: goto L33;
            case 3001: goto L31;
            case 3002: goto L29;
            case 3003: goto L27;
            case 3004: goto L25;
            case 3005: goto L23;
            case 3006: goto L21;
            case 3007: goto L19;
            case 3008: goto L17;
            case 3009: goto L15;
            case 3010: goto L13;
            case 3011: goto L11;
            case 3012: goto L9;
            case 3013: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return ECode_Other_Apply;
    L9:
        return ECode_Other_CP_Limit;
    L11:
        return ECode_My_CP_Limit;
    L13:
        return ECode_Req_Frequent;
    L15:
        return ECode_Price_Not_Match;
    L17:
        return ECode_Is_Cp;
    L19:
        return ECode_Gift_Or_Diamond_Not_Enough;
    L21:
        return ECode_Param_Invalid;
    L23:
        return ECode_Not_Over_Age;
    L25:
        return ECode_CpNum_Limit;
    L27:
        return ECode_Invalid_Declaration;
    L29:
        return ECode_Every_Day_Hug;
    L31:
        return ECode_Invalid_User;
    L33:
        return ECode_Logic_Err;
    L35:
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
