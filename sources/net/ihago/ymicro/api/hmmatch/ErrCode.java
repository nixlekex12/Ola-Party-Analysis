package net.ihago.ymicro.api.hmmatch;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ErrCode extends Enum<ErrCode> implements WireEnum {
    private static final /* synthetic */ ErrCode[] $VALUES = null;
    public static final ProtoAdapter<ErrCode> ADAPTER = null;
    public static final ErrCode ERRCODE_HIT_SENSITIVE = null;
    public static final ErrCode ERRCODE_MATCH_OTHERS = null;
    public static final ErrCode ERRCODE_NOTHING_MATCHED = null;
    public static final ErrCode ERRCODE_NOT_ENOUGH_MONEY = null;
    public static final ErrCode ERRCODE_NOT_ENOUGH_REMAINING_TIMES = null;
    public static final ErrCode ERRCODE_TOO_FREQUENTLY = null;
    public static final ErrCode ERRCODE_UNSPECIFIED = null;
    public static final ErrCode UNRECOGNIZED = null;
    private final int value;

    static {
        ErrCode r0 = new ErrCode("ERRCODE_UNSPECIFIED", 0, 0);
        ERRCODE_UNSPECIFIED = r0;
        ErrCode r1 = new ErrCode("ERRCODE_TOO_FREQUENTLY", 1, 1);
        ERRCODE_TOO_FREQUENTLY = r1;
        ErrCode r3 = new ErrCode("ERRCODE_NOT_ENOUGH_REMAINING_TIMES", 2, 20000);
        ERRCODE_NOT_ENOUGH_REMAINING_TIMES = r3;
        ErrCode r5 = new ErrCode("ERRCODE_NOTHING_MATCHED", 3, 20001);
        ERRCODE_NOTHING_MATCHED = r5;
        ErrCode r7 = new ErrCode("ERRCODE_HIT_SENSITIVE", 4, 20002);
        ERRCODE_HIT_SENSITIVE = r7;
        ErrCode r9 = new ErrCode("ERRCODE_MATCH_OTHERS", 5, 20003);
        ERRCODE_MATCH_OTHERS = r9;
        ErrCode r11 = new ErrCode("ERRCODE_NOT_ENOUGH_MONEY", 6, 30000);
        ERRCODE_NOT_ENOUGH_MONEY = r11;
        ErrCode r13 = new ErrCode("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new ErrCode[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(ErrCode.class);
    }

    private ErrCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ErrCode fromValue(int r1) {
        if (r1 == 0) goto L23;
        if (r1 == 1) goto L21;
        if (r1 == 30000) goto L19;
        switch(r1) {
            case 20000: goto L17;
            case 20001: goto L15;
            case 20002: goto L13;
            case 20003: goto L11;
            default: goto L9;
        };
    L9:
        return UNRECOGNIZED;
    L11:
        return ERRCODE_MATCH_OTHERS;
    L13:
        return ERRCODE_HIT_SENSITIVE;
    L15:
        return ERRCODE_NOTHING_MATCHED;
    L17:
        return ERRCODE_NOT_ENOUGH_REMAINING_TIMES;
    L19:
        return ERRCODE_NOT_ENOUGH_MONEY;
    L21:
        return ERRCODE_TOO_FREQUENTLY;
    L23:
        return ERRCODE_UNSPECIFIED;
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
