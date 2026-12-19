package net.ihago.room.srv.makefriend;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode UNRECOGNIZED = null;
    public static final ECode kRetErrGameNotStart = null;
    public static final ECode kRetErrGameOver = null;
    public static final ECode kRetErrNotExist = null;
    public static final ECode kRetErrQueueAlreadyExist = null;
    public static final ECode kRetErrQueueLimit = null;
    public static final ECode kRetErrQueueNotPermit = null;
    public static final ECode kRetErrQueueOnSeat = null;
    public static final ECode kRetErrWrongStatus = null;
    public static final ECode kRetSuccess = null;
    private final int value;

    static {
        ECode r0 = new ECode("kRetSuccess", 0, 0);
        kRetSuccess = r0;
        ECode r1 = new ECode("kRetErrGameOver", 1, AdError.MEDIATION_ERROR_CODE);
        kRetErrGameOver = r1;
        ECode r3 = new ECode("kRetErrNotExist", 2, 3002);
        kRetErrNotExist = r3;
        ECode r5 = new ECode("kRetErrGameNotStart", 3, 3003);
        kRetErrGameNotStart = r5;
        ECode r7 = new ECode("kRetErrWrongStatus", 4, 3004);
        kRetErrWrongStatus = r7;
        ECode r9 = new ECode("kRetErrQueueAlreadyExist", 5, 4000);
        kRetErrQueueAlreadyExist = r9;
        ECode r11 = new ECode("kRetErrQueueLimit", 6, 4001);
        kRetErrQueueLimit = r11;
        ECode r13 = new ECode("kRetErrQueueNotPermit", 7, 4002);
        kRetErrQueueNotPermit = r13;
        ECode r12 = new ECode("kRetErrQueueOnSeat", 8, 4003);
        kRetErrQueueOnSeat = r12;
        ECode r10 = new ECode("UNRECOGNIZED", 9, -1);
        UNRECOGNIZED = r10;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r0) {
        if (r0 == 0) goto L24;
        switch(r0) {
            case 3001: goto L22;
            case 3002: goto L20;
            case 3003: goto L18;
            case 3004: goto L16;
            default: goto L4;
        };
    L4:
        switch(r0) {
            case 4000: goto L14;
            case 4001: goto L12;
            case 4002: goto L10;
            case 4003: goto L8;
            default: goto L6;
        };
    L6:
        return UNRECOGNIZED;
    L8:
        return kRetErrQueueOnSeat;
    L10:
        return kRetErrQueueNotPermit;
    L12:
        return kRetErrQueueLimit;
    L14:
        return kRetErrQueueAlreadyExist;
    L16:
        return kRetErrWrongStatus;
    L18:
        return kRetErrGameNotStart;
    L20:
        return kRetErrNotExist;
    L22:
        return kRetErrGameOver;
    L24:
        return kRetSuccess;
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
