package net.ihago.room.api.rrec;

import com.huawei.hms.android.HwBuildEx;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode ECODE_MATCHING = null;
    public static final ECode ECODE_MATCH_CANCELED = null;
    public static final ECode ECODE_MATCH_LIMIT = null;
    public static final ECode ECODE_MATCH_TIMEOUT = null;
    public static final ECode ECODE_Stop_Write = null;
    public static final ECode EDatabaseReadFailure = null;
    public static final ECode EDatabaseWriteFailure = null;
    public static final ECode EInvalidInput = null;
    public static final ECode ENotEnough = null;
    public static final ECode ENotFound = null;
    public static final ECode ENotFountRadioRoom = null;
    public static final ECode EOK = null;
    public static final ECode EUnaffectedDeletion = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("EOK", 0, 0);
        EOK = r0;
        ECode r1 = new ECode("ENotFound", 1, 1);
        ENotFound = r1;
        ECode r3 = new ECode("ENotEnough", 2, 2);
        ENotEnough = r3;
        ECode r5 = new ECode("ENotFountRadioRoom", 3, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        ENotFountRadioRoom = r5;
        ECode r7 = new ECode("EInvalidInput", 4, 10001);
        EInvalidInput = r7;
        ECode r9 = new ECode("EUnaffectedDeletion", 5, 10002);
        EUnaffectedDeletion = r9;
        ECode r11 = new ECode("EDatabaseWriteFailure", 6, 10004);
        EDatabaseWriteFailure = r11;
        ECode r13 = new ECode("EDatabaseReadFailure", 7, 10005);
        EDatabaseReadFailure = r13;
        ECode r12 = new ECode("ECODE_MATCHING", 8, 10101);
        ECODE_MATCHING = r12;
        ECode r10 = new ECode("ECODE_MATCH_TIMEOUT", 9, 10102);
        ECODE_MATCH_TIMEOUT = r10;
        ECode r8 = new ECode("ECODE_MATCH_CANCELED", 10, 10103);
        ECODE_MATCH_CANCELED = r8;
        ECode r6 = new ECode("ECODE_MATCH_LIMIT", 11, 10105);
        ECODE_MATCH_LIMIT = r6;
        ECode r4 = new ECode("ECODE_Stop_Write", 12, 10200);
        ECODE_Stop_Write = r4;
        ECode r2 = new ECode("UNRECOGNIZED", 13, -1);
        UNRECOGNIZED = r2;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L44;
        if (r1 == 1) goto L42;
        if (r1 == 2) goto L40;
        if (r1 == 10004) goto L38;
        if (r1 == 10005) goto L36;
        if (r1 == 10105) goto L34;
        if (r1 == 10200) goto L32;
        switch(r1) {
            case 10000: goto L30;
            case 10001: goto L28;
            case 10002: goto L26;
            default: goto L16;
        };
    L16:
        switch(r1) {
            case 10101: goto L24;
            case 10102: goto L22;
            case 10103: goto L20;
            default: goto L18;
        };
    L18:
        return UNRECOGNIZED;
    L20:
        return ECODE_MATCH_CANCELED;
    L22:
        return ECODE_MATCH_TIMEOUT;
    L24:
        return ECODE_MATCHING;
    L26:
        return EUnaffectedDeletion;
    L28:
        return EInvalidInput;
    L30:
        return ENotFountRadioRoom;
    L32:
        return ECODE_Stop_Write;
    L34:
        return ECODE_MATCH_LIMIT;
    L36:
        return EDatabaseReadFailure;
    L38:
        return EDatabaseWriteFailure;
    L40:
        return ENotEnough;
    L42:
        return ENotFound;
    L44:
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
