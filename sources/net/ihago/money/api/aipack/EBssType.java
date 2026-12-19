package net.ihago.money.api.aipack;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EBssType extends Enum<EBssType> implements WireEnum {
    private static final /* synthetic */ EBssType[] $VALUES = null;
    public static final ProtoAdapter<EBssType> ADAPTER = null;
    public static final EBssType BSS_TYPE_AI_PACK_DEDUCT = null;
    public static final EBssType BSS_TYPE_AI_PACK_REWARD = null;
    public static final EBssType BSS_TYPE_NONE = null;
    public static final EBssType UNRECOGNIZED = null;
    private final int value;

    static {
        EBssType r0 = new EBssType("BSS_TYPE_NONE", 0, 0);
        BSS_TYPE_NONE = r0;
        EBssType r1 = new EBssType("BSS_TYPE_AI_PACK_REWARD", 1, 1);
        BSS_TYPE_AI_PACK_REWARD = r1;
        EBssType r3 = new EBssType("BSS_TYPE_AI_PACK_DEDUCT", 2, 2);
        BSS_TYPE_AI_PACK_DEDUCT = r3;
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
        return BSS_TYPE_AI_PACK_DEDUCT;
    L12:
        return BSS_TYPE_AI_PACK_REWARD;
    L14:
        return BSS_TYPE_NONE;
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
