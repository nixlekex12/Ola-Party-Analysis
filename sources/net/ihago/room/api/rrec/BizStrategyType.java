package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum BizStrategyType extends Enum<BizStrategyType> implements WireEnum {
    private static final /* synthetic */ BizStrategyType[] $VALUES = null;
    public static final ProtoAdapter<BizStrategyType> ADAPTER = null;
    public static final BizStrategyType MULTIVIDEO_LOCATION_AGE = null;
    public static final BizStrategyType NONE = null;
    public static final BizStrategyType UNRECOGNIZED = null;
    private final int value;

    static {
        BizStrategyType r0 = new BizStrategyType("NONE", 0, 0);
        NONE = r0;
        BizStrategyType r1 = new BizStrategyType("MULTIVIDEO_LOCATION_AGE", 1, 1);
        MULTIVIDEO_LOCATION_AGE = r1;
        BizStrategyType r3 = new BizStrategyType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new BizStrategyType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(BizStrategyType.class);
    }

    private BizStrategyType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BizStrategyType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return MULTIVIDEO_LOCATION_AGE;
    L10:
        return NONE;
    }

    public static BizStrategyType valueOf(String r1) {
        return (BizStrategyType) Enum.valueOf(BizStrategyType.class, r1);
    }

    public static BizStrategyType[] values() {
        return (BizStrategyType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
