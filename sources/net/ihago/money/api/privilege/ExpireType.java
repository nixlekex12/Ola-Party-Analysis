package net.ihago.money.api.privilege;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ExpireType extends Enum<ExpireType> implements WireEnum {
    private static final /* synthetic */ ExpireType[] $VALUES = null;
    public static final ProtoAdapter<ExpireType> ADAPTER = null;
    public static final ExpireType ExpireTypeAcc = null;
    public static final ExpireType ExpireTypeDaily = null;
    public static final ExpireType ExpireTypeGeneral = null;
    public static final ExpireType ExpireTypeNone = null;
    public static final ExpireType UNRECOGNIZED = null;
    private final int value;

    static {
        ExpireType r0 = new ExpireType("ExpireTypeNone", 0, 0);
        ExpireTypeNone = r0;
        ExpireType r1 = new ExpireType("ExpireTypeGeneral", 1, 1);
        ExpireTypeGeneral = r1;
        ExpireType r3 = new ExpireType("ExpireTypeDaily", 2, 2);
        ExpireTypeDaily = r3;
        ExpireType r5 = new ExpireType("ExpireTypeAcc", 3, 3);
        ExpireTypeAcc = r5;
        ExpireType r7 = new ExpireType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ExpireType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ExpireType.class);
    }

    private ExpireType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ExpireType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return ExpireTypeAcc;
    L14:
        return ExpireTypeDaily;
    L16:
        return ExpireTypeGeneral;
    L18:
        return ExpireTypeNone;
    }

    public static ExpireType valueOf(String r1) {
        return (ExpireType) Enum.valueOf(ExpireType.class, r1);
    }

    public static ExpireType[] values() {
        return (ExpireType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
