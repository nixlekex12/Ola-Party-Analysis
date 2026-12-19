package net.ihago.money.api.busitask;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EBssType extends Enum<EBssType> implements WireEnum {
    private static final /* synthetic */ EBssType[] $VALUES = null;
    public static final ProtoAdapter<EBssType> ADAPTER = null;
    public static final EBssType BSS_TYPE_LV_OWNER_REWARD = null;
    public static final EBssType BSS_TYPE_LV_POOL_AWARD = null;
    public static final EBssType BSS_TYPE_NOE = null;
    public static final EBssType UNRECOGNIZED = null;
    private final int value;

    static {
        EBssType r0 = new EBssType("BSS_TYPE_NOE", 0, 0);
        BSS_TYPE_NOE = r0;
        EBssType r1 = new EBssType("BSS_TYPE_LV_POOL_AWARD", 1, 1);
        BSS_TYPE_LV_POOL_AWARD = r1;
        EBssType r3 = new EBssType("BSS_TYPE_LV_OWNER_REWARD", 2, 2);
        BSS_TYPE_LV_OWNER_REWARD = r3;
        EBssType r5 = new EBssType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EBssType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EBssType.class);
    }

    private EBssType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EBssType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return BSS_TYPE_LV_OWNER_REWARD;
    L12:
        return BSS_TYPE_LV_POOL_AWARD;
    L14:
        return BSS_TYPE_NOE;
    }

    public static EBssType valueOf(String r1) {
        return (EBssType) Enum.valueOf(EBssType.class, r1);
    }

    public static EBssType[] values() {
        return (EBssType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
