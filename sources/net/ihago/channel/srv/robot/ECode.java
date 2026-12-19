package net.ihago.channel.srv.robot;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode ADD_ROBOT_DUPLICATED = null;
    public static final ECode MANAGER_ROBOT_TIMING_JOB_OVER_LIMIT = null;
    public static final ECode NO_AUTHORIZATION = null;
    public static final ECode OK = null;
    public static final ECode ROBOT_INS_NOT_FOUND = null;
    public static final ECode ROBOT_OVER_LIMIT = null;
    public static final ECode ROBOT_TEMPLATE_ID_DUPLICATED = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("OK", 0, 0);
        OK = r0;
        ECode r1 = new ECode("ADD_ROBOT_DUPLICATED", 1, 1001);
        ADD_ROBOT_DUPLICATED = r1;
        ECode r3 = new ECode("ROBOT_TEMPLATE_ID_DUPLICATED", 2, 1002);
        ROBOT_TEMPLATE_ID_DUPLICATED = r3;
        ECode r5 = new ECode("ROBOT_INS_NOT_FOUND", 3, 1003);
        ROBOT_INS_NOT_FOUND = r5;
        ECode r7 = new ECode("NO_AUTHORIZATION", 4, 1004);
        NO_AUTHORIZATION = r7;
        ECode r9 = new ECode("ROBOT_OVER_LIMIT", 5, 1005);
        ROBOT_OVER_LIMIT = r9;
        ECode r11 = new ECode("MANAGER_ROBOT_TIMING_JOB_OVER_LIMIT", 6, 1006);
        MANAGER_ROBOT_TIMING_JOB_OVER_LIMIT = r11;
        ECode r13 = new ECode("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r0) {
        if (r0 == 0) goto L19;
        switch(r0) {
            case 1001: goto L17;
            case 1002: goto L15;
            case 1003: goto L13;
            case 1004: goto L11;
            case 1005: goto L9;
            case 1006: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return MANAGER_ROBOT_TIMING_JOB_OVER_LIMIT;
    L9:
        return ROBOT_OVER_LIMIT;
    L11:
        return NO_AUTHORIZATION;
    L13:
        return ROBOT_INS_NOT_FOUND;
    L15:
        return ROBOT_TEMPLATE_ID_DUPLICATED;
    L17:
        return ADD_ROBOT_DUPLICATED;
    L19:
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
