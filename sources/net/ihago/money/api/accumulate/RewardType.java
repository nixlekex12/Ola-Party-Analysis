package net.ihago.money.api.accumulate;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RewardType extends Enum<RewardType> implements WireEnum {
    private static final /* synthetic */ RewardType[] $VALUES = null;
    public static final ProtoAdapter<RewardType> ADAPTER = null;
    public static final RewardType COUPON = null;
    public static final RewardType DIAMOND = null;
    public static final RewardType NONE = null;
    public static final RewardType PROPS = null;
    public static final RewardType UNRECOGNIZED = null;
    private final int value;

    static {
        RewardType r0 = new RewardType("NONE", 0, 0);
        NONE = r0;
        RewardType r1 = new RewardType("DIAMOND", 1, 1);
        DIAMOND = r1;
        RewardType r3 = new RewardType("PROPS", 2, 2);
        PROPS = r3;
        RewardType r5 = new RewardType("COUPON", 3, 3);
        COUPON = r5;
        RewardType r7 = new RewardType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new RewardType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(RewardType.class);
    }

    private RewardType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RewardType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return COUPON;
    L14:
        return PROPS;
    L16:
        return DIAMOND;
    L18:
        return NONE;
    }

    public static RewardType valueOf(String r1) {
        return (RewardType) Enum.valueOf(RewardType.class, r1);
    }

    public static RewardType[] values() {
        return (RewardType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
