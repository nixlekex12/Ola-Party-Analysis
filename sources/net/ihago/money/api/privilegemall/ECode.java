package net.ihago.money.api.privilegemall;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode ECodeAccessDenial = null;
    public static final ECode ECodeAccountFrozen = null;
    public static final ECode ECodeActIsOver = null;
    public static final ECode ECodeBalanceNotEnough = null;
    public static final ECode ECodeFrequenceError = null;
    public static final ECode ECodeOk = null;
    public static final ECode ECodeOutOfLimit = null;
    public static final ECode ECodeParamError = null;
    public static final ECode ECodeProhibitToBuyNobleCard = null;
    public static final ECode ECodeRecordNotExist = null;
    public static final ECode ECodeS2sCallError = null;
    public static final ECode ECodeSequenceRepeat = null;
    public static final ECode ECodeServerError = null;
    public static final ECode ECodeSignError = null;
    public static final ECode ECodeStockNotEnough = null;
    public static final ECode ECodeVersionNotMatch = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("ECodeOk", 0, 0);
        ECodeOk = r0;
        ECode r1 = new ECode("ECodeServerError", 1, 1000);
        ECodeServerError = r1;
        ECode r3 = new ECode("ECodeFrequenceError", 2, 1001);
        ECodeFrequenceError = r3;
        ECode r5 = new ECode("ECodeRecordNotExist", 3, 1002);
        ECodeRecordNotExist = r5;
        ECode r7 = new ECode("ECodeS2sCallError", 4, 1003);
        ECodeS2sCallError = r7;
        ECode r9 = new ECode("ECodeParamError", 5, 1004);
        ECodeParamError = r9;
        ECode r11 = new ECode("ECodeActIsOver", 6, 1005);
        ECodeActIsOver = r11;
        ECode r13 = new ECode("ECodeSignError", 7, 1006);
        ECodeSignError = r13;
        ECode r12 = new ECode("ECodeAccessDenial", 8, 1007);
        ECodeAccessDenial = r12;
        ECode r10 = new ECode("ECodeBalanceNotEnough", 9, AdError.MEDIATION_ERROR_CODE);
        ECodeBalanceNotEnough = r10;
        ECode r8 = new ECode("ECodeStockNotEnough", 10, 3002);
        ECodeStockNotEnough = r8;
        ECode r6 = new ECode("ECodeOutOfLimit", 11, 3003);
        ECodeOutOfLimit = r6;
        ECode r4 = new ECode("ECodeSequenceRepeat", 12, 3004);
        ECodeSequenceRepeat = r4;
        ECode r2 = new ECode("ECodeAccountFrozen", 13, 3005);
        ECodeAccountFrozen = r2;
        ECode r14 = new ECode("ECodeProhibitToBuyNobleCard", 14, 3006);
        ECodeProhibitToBuyNobleCard = r14;
        ECode r15 = new ECode("ECodeVersionNotMatch", 15, 3100);
        ECodeVersionNotMatch = r15;
        ECode r16 = new ECode("UNRECOGNIZED", 16, -1);
        UNRECOGNIZED = r16;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L40;
        if (r1 == 3100) goto L38;
        switch(r1) {
            case 1000: goto L36;
            case 1001: goto L34;
            case 1002: goto L32;
            case 1003: goto L30;
            case 1004: goto L28;
            case 1005: goto L26;
            case 1006: goto L24;
            case 1007: goto L22;
            default: goto L6;
        };
    L6:
        switch(r1) {
            case 3001: goto L20;
            case 3002: goto L18;
            case 3003: goto L16;
            case 3004: goto L14;
            case 3005: goto L12;
            case 3006: goto L10;
            default: goto L8;
        };
    L8:
        return UNRECOGNIZED;
    L10:
        return ECodeProhibitToBuyNobleCard;
    L12:
        return ECodeAccountFrozen;
    L14:
        return ECodeSequenceRepeat;
    L16:
        return ECodeOutOfLimit;
    L18:
        return ECodeStockNotEnough;
    L20:
        return ECodeBalanceNotEnough;
    L22:
        return ECodeAccessDenial;
    L24:
        return ECodeSignError;
    L26:
        return ECodeActIsOver;
    L28:
        return ECodeParamError;
    L30:
        return ECodeS2sCallError;
    L32:
        return ECodeRecordNotExist;
    L34:
        return ECodeFrequenceError;
    L36:
        return ECodeServerError;
    L38:
        return ECodeVersionNotMatch;
    L40:
        return ECodeOk;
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
