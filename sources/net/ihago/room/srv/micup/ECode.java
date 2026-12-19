package net.ihago.room.srv.micup;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode UNRECOGNIZED = null;
    public static final ECode kRetErrAPIError = null;
    public static final ECode kRetErrActivityEnd = null;
    public static final ECode kRetErrActivityNoPrize = null;
    public static final ECode kRetErrActivityNoTicket = null;
    public static final ECode kRetErrActivityNotStart = null;
    public static final ECode kRetErrAlreadyOut = null;
    public static final ECode kRetErrChanceMissed = null;
    public static final ECode kRetErrGameNotStart = null;
    public static final ECode kRetErrGameOver = null;
    public static final ECode kRetErrNotExist = null;
    public static final ECode kRetErrNotMatch = null;
    public static final ECode kRetErrS2SError = null;
    public static final ECode kRetErrWrongDataType = null;
    public static final ECode kRetSuccess = null;
    private final int value;

    static {
        ECode r0 = new ECode("kRetSuccess", 0, 0);
        kRetSuccess = r0;
        ECode r1 = new ECode("kRetErrChanceMissed", 1, AdError.MEDIATION_ERROR_CODE);
        kRetErrChanceMissed = r1;
        ECode r3 = new ECode("kRetErrAlreadyOut", 2, 3002);
        kRetErrAlreadyOut = r3;
        ECode r5 = new ECode("kRetErrNotMatch", 3, 3003);
        kRetErrNotMatch = r5;
        ECode r7 = new ECode("kRetErrAPIError", 4, 3004);
        kRetErrAPIError = r7;
        ECode r9 = new ECode("kRetErrS2SError", 5, 3005);
        kRetErrS2SError = r9;
        ECode r11 = new ECode("kRetErrGameOver", 6, 3006);
        kRetErrGameOver = r11;
        ECode r13 = new ECode("kRetErrNotExist", 7, 3007);
        kRetErrNotExist = r13;
        ECode r12 = new ECode("kRetErrWrongDataType", 8, 3008);
        kRetErrWrongDataType = r12;
        ECode r10 = new ECode("kRetErrGameNotStart", 9, 3009);
        kRetErrGameNotStart = r10;
        ECode r8 = new ECode("kRetErrActivityNotStart", 10, 3010);
        kRetErrActivityNotStart = r8;
        ECode r6 = new ECode("kRetErrActivityEnd", 11, 3011);
        kRetErrActivityEnd = r6;
        ECode r4 = new ECode("kRetErrActivityNoPrize", 12, 3012);
        kRetErrActivityNoPrize = r4;
        ECode r2 = new ECode("kRetErrActivityNoTicket", 13, 3013);
        kRetErrActivityNoTicket = r2;
        ECode r14 = new ECode("UNRECOGNIZED", 14, -1);
        UNRECOGNIZED = r14;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r0) {
        if (r0 == 0) goto L33;
        switch(r0) {
            case 3001: goto L31;
            case 3002: goto L29;
            case 3003: goto L27;
            case 3004: goto L25;
            case 3005: goto L23;
            case 3006: goto L21;
            case 3007: goto L19;
            case 3008: goto L17;
            case 3009: goto L15;
            case 3010: goto L13;
            case 3011: goto L11;
            case 3012: goto L9;
            case 3013: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return kRetErrActivityNoTicket;
    L9:
        return kRetErrActivityNoPrize;
    L11:
        return kRetErrActivityEnd;
    L13:
        return kRetErrActivityNotStart;
    L15:
        return kRetErrGameNotStart;
    L17:
        return kRetErrWrongDataType;
    L19:
        return kRetErrNotExist;
    L21:
        return kRetErrGameOver;
    L23:
        return kRetErrS2SError;
    L25:
        return kRetErrAPIError;
    L27:
        return kRetErrNotMatch;
    L29:
        return kRetErrAlreadyOut;
    L31:
        return kRetErrChanceMissed;
    L33:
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
