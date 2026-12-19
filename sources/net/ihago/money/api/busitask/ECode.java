package net.ihago.money.api.busitask;

import com.huawei.hms.android.HwBuildEx;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode HAS_NO_RIGHT = null;
    public static final ECode IN_BLACK_LIST = null;
    public static final ECode OK = null;
    public static final ECode PARAM_ERR = null;
    public static final ECode ROOM_NOT_EXIST = null;
    public static final ECode ROOM_NOT_IN_WHITE_LIST = null;
    public static final ECode SEQ_REPEATED = null;
    public static final ECode SERVER_ERR = null;
    public static final ECode SERVER_WILL_STOP = null;
    public static final ECode TOO_FREQUENTLY = null;
    public static final ECode UNRECOGNIZED = null;
    public static final ECode USER_AREA_NOT_SUPPORT = null;
    private final int value;

    static {
        ECode r0 = new ECode("OK", 0, 0);
        OK = r0;
        ECode r1 = new ECode("SERVER_ERR", 1, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        SERVER_ERR = r1;
        ECode r3 = new ECode("TOO_FREQUENTLY", 2, 10001);
        TOO_FREQUENTLY = r3;
        ECode r5 = new ECode("SEQ_REPEATED", 3, 10002);
        SEQ_REPEATED = r5;
        ECode r7 = new ECode("SERVER_WILL_STOP", 4, 10003);
        SERVER_WILL_STOP = r7;
        ECode r9 = new ECode("IN_BLACK_LIST", 5, 10004);
        IN_BLACK_LIST = r9;
        ECode r11 = new ECode("PARAM_ERR", 6, 10005);
        PARAM_ERR = r11;
        ECode r13 = new ECode("HAS_NO_RIGHT", 7, 10006);
        HAS_NO_RIGHT = r13;
        ECode r12 = new ECode("USER_AREA_NOT_SUPPORT", 8, 10007);
        USER_AREA_NOT_SUPPORT = r12;
        ECode r10 = new ECode("ROOM_NOT_EXIST", 9, 10008);
        ROOM_NOT_EXIST = r10;
        ECode r8 = new ECode("ROOM_NOT_IN_WHITE_LIST", 10, 10009);
        ROOM_NOT_IN_WHITE_LIST = r8;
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
        if (r0 == 0) goto L27;
        switch(r0) {
            case 10000: goto L25;
            case 10001: goto L23;
            case 10002: goto L21;
            case 10003: goto L19;
            case 10004: goto L17;
            case 10005: goto L15;
            case 10006: goto L13;
            case 10007: goto L11;
            case 10008: goto L9;
            case 10009: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return ROOM_NOT_IN_WHITE_LIST;
    L9:
        return ROOM_NOT_EXIST;
    L11:
        return USER_AREA_NOT_SUPPORT;
    L13:
        return HAS_NO_RIGHT;
    L15:
        return PARAM_ERR;
    L17:
        return IN_BLACK_LIST;
    L19:
        return SERVER_WILL_STOP;
    L21:
        return SEQ_REPEATED;
    L23:
        return TOO_FREQUENTLY;
    L25:
        return SERVER_ERR;
    L27:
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
