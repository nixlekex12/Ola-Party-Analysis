package net.ihago.diamond.srv.share;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode EDiamondIncrLimit = null;
    public static final ECode EDiamondTotalLimit = null;
    public static final ECode ENotGrayUser = null;
    public static final ECode EOK = null;
    public static final ECode ETaskFinished = null;
    public static final ECode ETaskNotFound = null;
    public static final ECode ETaskNotOnShelf = null;
    public static final ECode ETaskTypeNotFound = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("EOK", 0, 0);
        EOK = r0;
        ECode r1 = new ECode("ENotGrayUser", 1, 1000);
        ENotGrayUser = r1;
        ECode r3 = new ECode("ETaskNotOnShelf", 2, 1001);
        ETaskNotOnShelf = r3;
        ECode r5 = new ECode("ETaskNotFound", 3, 1002);
        ETaskNotFound = r5;
        ECode r7 = new ECode("EDiamondTotalLimit", 4, 1003);
        EDiamondTotalLimit = r7;
        ECode r9 = new ECode("ETaskTypeNotFound", 5, 1004);
        ETaskTypeNotFound = r9;
        ECode r11 = new ECode("EDiamondIncrLimit", 6, 1005);
        EDiamondIncrLimit = r11;
        ECode r13 = new ECode("ETaskFinished", 7, 1006);
        ETaskFinished = r13;
        ECode r12 = new ECode("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r12;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r0) {
        if (r0 == 0) goto L21;
        switch(r0) {
            case 1000: goto L19;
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
        return ETaskFinished;
    L9:
        return EDiamondIncrLimit;
    L11:
        return ETaskTypeNotFound;
    L13:
        return EDiamondTotalLimit;
    L15:
        return ETaskNotFound;
    L17:
        return ETaskNotOnShelf;
    L19:
        return ENotGrayUser;
    L21:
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
