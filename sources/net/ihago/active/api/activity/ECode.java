package net.ihago.active.api.activity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode EExceededLimit = null;
    public static final ECode EExceededPackLimit = null;
    public static final ECode EInvalidOper = null;
    public static final ECode EItemExceededLimit = null;
    public static final ECode EItemNotFound = null;
    public static final ECode EOK = null;
    public static final ECode EPropNotFound = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("EOK", 0, 0);
        EOK = r0;
        ECode r1 = new ECode("EPropNotFound", 1, 1);
        EPropNotFound = r1;
        ECode r3 = new ECode("EExceededLimit", 2, 2);
        EExceededLimit = r3;
        ECode r5 = new ECode("EExceededPackLimit", 3, 3);
        EExceededPackLimit = r5;
        ECode r7 = new ECode("EItemNotFound", 4, 10);
        EItemNotFound = r7;
        ECode r9 = new ECode("EItemExceededLimit", 5, 11);
        EItemExceededLimit = r9;
        ECode r11 = new ECode("EInvalidOper", 6, 500);
        EInvalidOper = r11;
        ECode r13 = new ECode("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L30;
        if (r1 == 1) goto L28;
        if (r1 == 2) goto L26;
        if (r1 == 3) goto L24;
        if (r1 == 10) goto L22;
        if (r1 == 11) goto L20;
        if (r1 == 500) goto L18;
        return UNRECOGNIZED;
    L18:
        return EInvalidOper;
    L20:
        return EItemExceededLimit;
    L22:
        return EItemNotFound;
    L24:
        return EExceededPackLimit;
    L26:
        return EExceededLimit;
    L28:
        return EPropNotFound;
    L30:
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
