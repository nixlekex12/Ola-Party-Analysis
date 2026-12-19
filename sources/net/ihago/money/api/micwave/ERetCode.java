package net.ihago.money.api.micwave;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ERetCode extends Enum<ERetCode> implements WireEnum {
    private static final /* synthetic */ ERetCode[] $VALUES = null;
    public static final ProtoAdapter<ERetCode> ADAPTER = null;
    public static final ERetCode DUPLICATE_SEQ_ID = null;
    public static final ERetCode INVALID_MICWAVE_ID = null;
    public static final ERetCode INVALID_REQ = null;
    public static final ERetCode NOT_OPEN = null;
    public static final ERetCode RET_NONE = null;
    public static final ERetCode SERVER_ERROR = null;
    public static final ERetCode TOO_FREQUENTLY = null;
    public static final ERetCode UNRECOGNIZED = null;
    private final int value;

    static {
        ERetCode r0 = new ERetCode("RET_NONE", 0, 0);
        RET_NONE = r0;
        ERetCode r1 = new ERetCode("NOT_OPEN", 1, 10001);
        NOT_OPEN = r1;
        ERetCode r3 = new ERetCode("TOO_FREQUENTLY", 2, 10002);
        TOO_FREQUENTLY = r3;
        ERetCode r5 = new ERetCode("INVALID_REQ", 3, 10003);
        INVALID_REQ = r5;
        ERetCode r7 = new ERetCode("INVALID_MICWAVE_ID", 4, 10004);
        INVALID_MICWAVE_ID = r7;
        ERetCode r9 = new ERetCode("DUPLICATE_SEQ_ID", 5, 10005);
        DUPLICATE_SEQ_ID = r9;
        ERetCode r11 = new ERetCode("SERVER_ERROR", 6, 10010);
        SERVER_ERROR = r11;
        ERetCode r13 = new ERetCode("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new ERetCode[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(ERetCode.class);
    }

    private ERetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ERetCode fromValue(int r1) {
        if (r1 == 0) goto L21;
        if (r1 == 10010) goto L19;
        switch(r1) {
            case 10001: goto L17;
            case 10002: goto L15;
            case 10003: goto L13;
            case 10004: goto L11;
            case 10005: goto L9;
            default: goto L7;
        };
    L7:
        return UNRECOGNIZED;
    L9:
        return DUPLICATE_SEQ_ID;
    L11:
        return INVALID_MICWAVE_ID;
    L13:
        return INVALID_REQ;
    L15:
        return TOO_FREQUENTLY;
    L17:
        return NOT_OPEN;
    L19:
        return SERVER_ERROR;
    L21:
        return RET_NONE;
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
