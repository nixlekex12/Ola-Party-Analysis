package net.ihago.money.api.privilegemall;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECurrencyType extends Enum<ECurrencyType> implements WireEnum {
    private static final /* synthetic */ ECurrencyType[] $VALUES = null;
    public static final ProtoAdapter<ECurrencyType> ADAPTER = null;
    public static final ECurrencyType ECurrencyTypeDiamond = null;
    public static final ECurrencyType ECurrencyTypeNone = null;
    public static final ECurrencyType ECurrencyTypePoint = null;
    public static final ECurrencyType ECurrencyTypeTicket = null;
    public static final ECurrencyType UNRECOGNIZED = null;
    private final int value;

    static {
        ECurrencyType r0 = new ECurrencyType("ECurrencyTypeNone", 0, 0);
        ECurrencyTypeNone = r0;
        ECurrencyType r1 = new ECurrencyType("ECurrencyTypeTicket", 1, 1);
        ECurrencyTypeTicket = r1;
        ECurrencyType r3 = new ECurrencyType("ECurrencyTypeDiamond", 2, 1805);
        ECurrencyTypeDiamond = r3;
        ECurrencyType r5 = new ECurrencyType("ECurrencyTypePoint", 3, 1824);
        ECurrencyTypePoint = r5;
        ECurrencyType r7 = new ECurrencyType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ECurrencyType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECurrencyType.class);
    }

    private ECurrencyType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECurrencyType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 1805) goto L14;
        if (r1 == 1824) goto L12;
        return UNRECOGNIZED;
    L12:
        return ECurrencyTypePoint;
    L14:
        return ECurrencyTypeDiamond;
    L16:
        return ECurrencyTypeTicket;
    L18:
        return ECurrencyTypeNone;
    }

    public static ECurrencyType valueOf(String r1) {
        return (ECurrencyType) Enum.valueOf(ECurrencyType.class, r1);
    }

    public static ECurrencyType[] values() {
        return (ECurrencyType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
