package net.ihago.money.api.truthordare;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ERetCode extends Enum<ERetCode> implements WireEnum {
    private static final /* synthetic */ ERetCode[] $VALUES = null;
    public static final ProtoAdapter<ERetCode> ADAPTER = null;
    public static final ERetCode RET_ALREADY_START = null;
    public static final ERetCode RET_CONFLICT = null;
    public static final ERetCode RET_INVALID_REQ = null;
    public static final ERetCode RET_NOT_AUTH = null;
    public static final ERetCode RET_NOT_OWNER = null;
    public static final ERetCode RET_OK = null;
    public static final ERetCode RET_PEOPLE_NOT_ENOUGH = null;
    public static final ERetCode RET_SERVER_ERR = null;
    public static final ERetCode RET_TOO_FREQUENCY = null;
    public static final ERetCode UNRECOGNIZED = null;
    private final int value;

    static {
        ERetCode r0 = new ERetCode("RET_OK", 0, 0);
        RET_OK = r0;
        ERetCode r1 = new ERetCode("RET_NOT_AUTH", 1, 10001);
        RET_NOT_AUTH = r1;
        ERetCode r3 = new ERetCode("RET_CONFLICT", 2, 10002);
        RET_CONFLICT = r3;
        ERetCode r5 = new ERetCode("RET_TOO_FREQUENCY", 3, 10003);
        RET_TOO_FREQUENCY = r5;
        ERetCode r7 = new ERetCode("RET_PEOPLE_NOT_ENOUGH", 4, 10004);
        RET_PEOPLE_NOT_ENOUGH = r7;
        ERetCode r9 = new ERetCode("RET_INVALID_REQ", 5, 10005);
        RET_INVALID_REQ = r9;
        ERetCode r11 = new ERetCode("RET_SERVER_ERR", 6, 10006);
        RET_SERVER_ERR = r11;
        ERetCode r13 = new ERetCode("RET_ALREADY_START", 7, 10007);
        RET_ALREADY_START = r13;
        ERetCode r12 = new ERetCode("RET_NOT_OWNER", 8, 10008);
        RET_NOT_OWNER = r12;
        ERetCode r10 = new ERetCode("UNRECOGNIZED", 9, -1);
        UNRECOGNIZED = r10;
        $VALUES = new ERetCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10};
        ADAPTER = ProtoAdapter.newEnumAdapter(ERetCode.class);
    }

    private ERetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ERetCode fromValue(int r0) {
        if (r0 == 0) goto L23;
        switch(r0) {
            case 10001: goto L21;
            case 10002: goto L19;
            case 10003: goto L17;
            case 10004: goto L15;
            case 10005: goto L13;
            case 10006: goto L11;
            case 10007: goto L9;
            case 10008: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return RET_NOT_OWNER;
    L9:
        return RET_ALREADY_START;
    L11:
        return RET_SERVER_ERR;
    L13:
        return RET_INVALID_REQ;
    L15:
        return RET_PEOPLE_NOT_ENOUGH;
    L17:
        return RET_TOO_FREQUENCY;
    L19:
        return RET_CONFLICT;
    L21:
        return RET_NOT_AUTH;
    L23:
        return RET_OK;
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
