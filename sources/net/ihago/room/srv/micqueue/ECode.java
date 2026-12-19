package net.ihago.room.srv.micqueue;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode UNRECOGNIZED = null;
    public static final ECode kRetErrQueueAlreadyExist = null;
    public static final ECode kRetErrQueueLimit = null;
    public static final ECode kRetErrQueueNotPermit = null;
    public static final ECode kRetErrQueueOnSeat = null;
    public static final ECode kRetSuccess = null;
    private final int value;

    static {
        ECode r0 = new ECode("kRetSuccess", 0, 0);
        kRetSuccess = r0;
        ECode r1 = new ECode("kRetErrQueueAlreadyExist", 1, 4000);
        kRetErrQueueAlreadyExist = r1;
        ECode r3 = new ECode("kRetErrQueueLimit", 2, 4001);
        kRetErrQueueLimit = r3;
        ECode r5 = new ECode("kRetErrQueueNotPermit", 3, 4002);
        kRetErrQueueNotPermit = r5;
        ECode r7 = new ECode("kRetErrQueueOnSeat", 4, 4003);
        kRetErrQueueOnSeat = r7;
        ECode r9 = new ECode("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r0) {
        if (r0 == 0) goto L15;
        switch(r0) {
            case 4000: goto L13;
            case 4001: goto L11;
            case 4002: goto L9;
            case 4003: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return kRetErrQueueOnSeat;
    L9:
        return kRetErrQueueNotPermit;
    L11:
        return kRetErrQueueLimit;
    L13:
        return kRetErrQueueAlreadyExist;
    L15:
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
