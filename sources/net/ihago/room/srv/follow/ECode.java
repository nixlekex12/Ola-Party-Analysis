package net.ihago.room.srv.follow;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode EOK = null;
    public static final ECode ErrCrossAppFollow = null;
    public static final ECode ErrDBInternalError = null;
    public static final ECode ErrInBlackList = null;
    public static final ECode ErrMaxFollowExceed = null;
    public static final ECode ErrNotAllowed = null;
    public static final ECode ErrNotifyExceedOneDayLimit = null;
    public static final ECode ErrNotifyExceedOneShowLimit = null;
    public static final ECode ErrNotifyTooBusy = null;
    public static final ECode ErrOperationTooBusy = null;
    public static final ECode ErrParamInvalid = null;
    public static final ECode ErrS2SError = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("EOK", 0, 0);
        EOK = r0;
        ECode r1 = new ECode("ErrMaxFollowExceed", 1, AdError.MEDIATION_ERROR_CODE);
        ErrMaxFollowExceed = r1;
        ECode r3 = new ECode("ErrDBInternalError", 2, 3002);
        ErrDBInternalError = r3;
        ECode r5 = new ECode("ErrParamInvalid", 3, 3003);
        ErrParamInvalid = r5;
        ECode r7 = new ECode("ErrS2SError", 4, 3004);
        ErrS2SError = r7;
        ECode r9 = new ECode("ErrNotAllowed", 5, 3005);
        ErrNotAllowed = r9;
        ECode r11 = new ECode("ErrNotifyExceedOneShowLimit", 6, 3006);
        ErrNotifyExceedOneShowLimit = r11;
        ECode r13 = new ECode("ErrNotifyExceedOneDayLimit", 7, 3007);
        ErrNotifyExceedOneDayLimit = r13;
        ECode r12 = new ECode("ErrNotifyTooBusy", 8, 3008);
        ErrNotifyTooBusy = r12;
        ECode r10 = new ECode("ErrInBlackList", 9, 3009);
        ErrInBlackList = r10;
        ECode r8 = new ECode("ErrOperationTooBusy", 10, 3010);
        ErrOperationTooBusy = r8;
        ECode r6 = new ECode("ErrCrossAppFollow", 11, 3011);
        ErrCrossAppFollow = r6;
        ECode r4 = new ECode("UNRECOGNIZED", 12, -1);
        UNRECOGNIZED = r4;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r0) {
        if (r0 == 0) goto L29;
        switch(r0) {
            case 3001: goto L27;
            case 3002: goto L25;
            case 3003: goto L23;
            case 3004: goto L21;
            case 3005: goto L19;
            case 3006: goto L17;
            case 3007: goto L15;
            case 3008: goto L13;
            case 3009: goto L11;
            case 3010: goto L9;
            case 3011: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return ErrCrossAppFollow;
    L9:
        return ErrOperationTooBusy;
    L11:
        return ErrInBlackList;
    L13:
        return ErrNotifyTooBusy;
    L15:
        return ErrNotifyExceedOneDayLimit;
    L17:
        return ErrNotifyExceedOneShowLimit;
    L19:
        return ErrNotAllowed;
    L21:
        return ErrS2SError;
    L23:
        return ErrParamInvalid;
    L25:
        return ErrDBInternalError;
    L27:
        return ErrMaxFollowExceed;
    L29:
        return EOK;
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
