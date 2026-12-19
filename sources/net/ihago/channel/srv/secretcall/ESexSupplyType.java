package net.ihago.channel.srv.secretcall;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ESexSupplyType extends Enum<ESexSupplyType> implements WireEnum {
    private static final /* synthetic */ ESexSupplyType[] $VALUES = null;
    public static final ProtoAdapter<ESexSupplyType> ADAPTER = null;
    public static final ESexSupplyType SEX_SUPPLY_ALL = null;
    public static final ESexSupplyType SEX_SUPPLY_NONE = null;
    public static final ESexSupplyType UNRECOGNIZED = null;
    private final int value;

    static {
        ESexSupplyType r0 = new ESexSupplyType("SEX_SUPPLY_NONE", 0, 0);
        SEX_SUPPLY_NONE = r0;
        ESexSupplyType r1 = new ESexSupplyType("SEX_SUPPLY_ALL", 1, 10);
        SEX_SUPPLY_ALL = r1;
        ESexSupplyType r3 = new ESexSupplyType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ESexSupplyType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ESexSupplyType.class);
    }

    private ESexSupplyType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ESexSupplyType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 10) goto L8;
        return UNRECOGNIZED;
    L8:
        return SEX_SUPPLY_ALL;
    L10:
        return SEX_SUPPLY_NONE;
    }

    public static ESexSupplyType valueOf(String r1) {
        return (ESexSupplyType) Enum.valueOf(ESexSupplyType.class, r1);
    }

    public static ESexSupplyType[] values() {
        return (ESexSupplyType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
