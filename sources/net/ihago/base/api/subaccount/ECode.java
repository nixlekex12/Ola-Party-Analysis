package net.ihago.base.api.subaccount;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ECode ACCOUNT_SUBBED = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode OK = null;
    public static final ECode SUB_ACCOUNT_BANNED = null;
    public static final ECode SUB_ACCOUNT_NOT_EXISTS = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("OK", 0, 0);
        OK = r0;
        ECode r1 = new ECode("SUB_ACCOUNT_BANNED", 1, 1001);
        SUB_ACCOUNT_BANNED = r1;
        ECode r3 = new ECode("SUB_ACCOUNT_NOT_EXISTS", 2, 1002);
        SUB_ACCOUNT_NOT_EXISTS = r3;
        ECode r5 = new ECode("ACCOUNT_SUBBED", 3, 1003);
        ACCOUNT_SUBBED = r5;
        ECode r7 = new ECode("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r0) {
        if (r0 == 0) goto L13;
        switch(r0) {
            case 1001: goto L11;
            case 1002: goto L9;
            case 1003: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return ACCOUNT_SUBBED;
    L9:
        return SUB_ACCOUNT_NOT_EXISTS;
    L11:
        return SUB_ACCOUNT_BANNED;
    L13:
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
