package net.ihago.money.api.spinach;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NotPaidType extends Enum<NotPaidType> implements WireEnum {
    private static final /* synthetic */ NotPaidType[] $VALUES = null;
    public static final ProtoAdapter<NotPaidType> ADAPTER = null;
    public static final NotPaidType NotPaidTypeFreeze = null;
    public static final NotPaidType NotPaidTypeNoEnoughMoney = null;
    public static final NotPaidType NotPaidTypeNone = null;
    public static final NotPaidType NotPaidTypePaidFail = null;
    public static final NotPaidType UNRECOGNIZED = null;
    private final int value;

    static {
        NotPaidType r0 = new NotPaidType("NotPaidTypeNone", 0, 0);
        NotPaidTypeNone = r0;
        NotPaidType r1 = new NotPaidType("NotPaidTypeNoEnoughMoney", 1, 1);
        NotPaidTypeNoEnoughMoney = r1;
        NotPaidType r3 = new NotPaidType("NotPaidTypePaidFail", 2, 2);
        NotPaidTypePaidFail = r3;
        NotPaidType r5 = new NotPaidType("NotPaidTypeFreeze", 3, 3);
        NotPaidTypeFreeze = r5;
        NotPaidType r7 = new NotPaidType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new NotPaidType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(NotPaidType.class);
    }

    private NotPaidType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NotPaidType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return NotPaidTypeFreeze;
    L14:
        return NotPaidTypePaidFail;
    L16:
        return NotPaidTypeNoEnoughMoney;
    L18:
        return NotPaidTypeNone;
    }

    public static NotPaidType valueOf(String r1) {
        return (NotPaidType) Enum.valueOf(NotPaidType.class, r1);
    }

    public static NotPaidType[] values() {
        return (NotPaidType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
