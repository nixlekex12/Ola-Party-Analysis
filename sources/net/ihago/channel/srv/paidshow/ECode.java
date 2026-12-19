package net.ihago.channel.srv.paidshow;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode IS_NOT_PAID_SHOW = null;
    public static final ECode MONEY_LOW = null;
    public static final ECode OK = null;
    public static final ECode TICKET_PRICE_DIFFERENT = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("OK", 0, 0);
        OK = r0;
        ECode r1 = new ECode("MONEY_LOW", 1, 1000);
        MONEY_LOW = r1;
        ECode r3 = new ECode("TICKET_PRICE_DIFFERENT", 2, 1001);
        TICKET_PRICE_DIFFERENT = r3;
        ECode r5 = new ECode("IS_NOT_PAID_SHOW", 3, 1002);
        IS_NOT_PAID_SHOW = r5;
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
            case 1000: goto L11;
            case 1001: goto L9;
            case 1002: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return IS_NOT_PAID_SHOW;
    L9:
        return TICKET_PRICE_DIFFERENT;
    L11:
        return MONEY_LOW;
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
