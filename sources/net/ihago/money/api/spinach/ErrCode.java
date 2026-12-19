package net.ihago.money.api.spinach;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ErrCode extends Enum<ErrCode> implements WireEnum {
    private static final /* synthetic */ ErrCode[] $VALUES = null;
    public static final ProtoAdapter<ErrCode> ADAPTER = null;
    public static final ErrCode Already = null;
    public static final ErrCode AlreadyClose = null;
    public static final ErrCode AlreadyTodayMaxCost = null;
    public static final ErrCode FullMember = null;
    public static final ErrCode HaveNotJoin = null;
    public static final ErrCode NoEnoughMoney = null;
    public static final ErrCode NotExist = null;
    public static final ErrCode NotFinish = null;
    public static final ErrCode NotLocalRegion = null;
    public static final ErrCode PayFreeze = null;
    public static final ErrCode RecordIDNotMatch = null;
    public static final ErrCode ResultCanNotClose = null;
    public static final ErrCode SUCCESS = null;
    public static final ErrCode StateNotMatch = null;
    public static final ErrCode SvrErr = null;
    public static final ErrCode UNRECOGNIZED = null;
    private final int value;

    static {
        ErrCode r0 = new ErrCode("SUCCESS", 0, 0);
        SUCCESS = r0;
        ErrCode r1 = new ErrCode("StateNotMatch", 1, 1);
        StateNotMatch = r1;
        ErrCode r3 = new ErrCode("FullMember", 2, 2);
        FullMember = r3;
        ErrCode r5 = new ErrCode("Already", 3, 3);
        Already = r5;
        ErrCode r7 = new ErrCode("NotFinish", 4, 4);
        NotFinish = r7;
        ErrCode r9 = new ErrCode("RecordIDNotMatch", 5, 5);
        RecordIDNotMatch = r9;
        ErrCode r11 = new ErrCode("HaveNotJoin", 6, 6);
        HaveNotJoin = r11;
        ErrCode r13 = new ErrCode("NoEnoughMoney", 7, 7);
        NoEnoughMoney = r13;
        ErrCode r15 = new ErrCode("AlreadyTodayMaxCost", 8, 8);
        AlreadyTodayMaxCost = r15;
        ErrCode r14 = new ErrCode("ResultCanNotClose", 9, 9);
        ResultCanNotClose = r14;
        ErrCode r12 = new ErrCode("AlreadyClose", 10, 10);
        AlreadyClose = r12;
        ErrCode r10 = new ErrCode("PayFreeze", 11, 3039);
        PayFreeze = r10;
        ErrCode r4 = new ErrCode("NotExist", 12, 404);
        NotExist = r4;
        ErrCode r2 = new ErrCode("SvrErr", 13, 502);
        SvrErr = r2;
        ErrCode r6 = new ErrCode("NotLocalRegion", 14, 10001);
        NotLocalRegion = r6;
        ErrCode r8 = new ErrCode("UNRECOGNIZED", 15, -1);
        UNRECOGNIZED = r8;
        $VALUES = new ErrCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r4, r2, r6, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(ErrCode.class);
    }

    private ErrCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ErrCode fromValue(int r1) {
        if (r1 == 404) goto L42;
        if (r1 == 502) goto L40;
        if (r1 == 3039) goto L38;
        if (r1 == 10001) goto L36;
        switch(r1) {
            case 0: goto L34;
            case 1: goto L32;
            case 2: goto L30;
            case 3: goto L28;
            case 4: goto L26;
            case 5: goto L24;
            case 6: goto L22;
            case 7: goto L20;
            case 8: goto L18;
            case 9: goto L16;
            case 10: goto L14;
            default: goto L12;
        };
    L12:
        return UNRECOGNIZED;
    L14:
        return AlreadyClose;
    L16:
        return ResultCanNotClose;
    L18:
        return AlreadyTodayMaxCost;
    L20:
        return NoEnoughMoney;
    L22:
        return HaveNotJoin;
    L24:
        return RecordIDNotMatch;
    L26:
        return NotFinish;
    L28:
        return Already;
    L30:
        return FullMember;
    L32:
        return StateNotMatch;
    L34:
        return SUCCESS;
    L36:
        return NotLocalRegion;
    L38:
        return PayFreeze;
    L40:
        return SvrErr;
    L42:
        return NotExist;
    }

    public static ErrCode valueOf(String r1) {
        return (ErrCode) Enum.valueOf(ErrCode.class, r1);
    }

    public static ErrCode[] values() {
        return (ErrCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
