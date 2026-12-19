package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ActivityType extends Enum<ActivityType> implements WireEnum {
    private static final /* synthetic */ ActivityType[] $VALUES = null;
    public static final ProtoAdapter<ActivityType> ADAPTER = null;
    public static final ActivityType FirstRechargeActivity = null;
    public static final ActivityType LimitPack = null;
    public static final ActivityType NoneActivity = null;
    public static final ActivityType OrderBox = null;
    public static final ActivityType RealTimeRechargeActivity = null;
    public static final ActivityType UNRECOGNIZED = null;
    private final int value;

    static {
        ActivityType r0 = new ActivityType("NoneActivity", 0, 0);
        NoneActivity = r0;
        ActivityType r1 = new ActivityType("FirstRechargeActivity", 1, 1);
        FirstRechargeActivity = r1;
        ActivityType r3 = new ActivityType("RealTimeRechargeActivity", 2, 28);
        RealTimeRechargeActivity = r3;
        ActivityType r5 = new ActivityType("LimitPack", 3, 60);
        LimitPack = r5;
        ActivityType r7 = new ActivityType("OrderBox", 4, 232);
        OrderBox = r7;
        ActivityType r9 = new ActivityType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new ActivityType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(ActivityType.class);
    }

    private ActivityType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ActivityType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 28) goto L18;
        if (r1 == 60) goto L16;
        if (r1 == 232) goto L14;
        return UNRECOGNIZED;
    L14:
        return OrderBox;
    L16:
        return LimitPack;
    L18:
        return RealTimeRechargeActivity;
    L20:
        return FirstRechargeActivity;
    L22:
        return NoneActivity;
    }

    public static ActivityType valueOf(String r1) {
        return (ActivityType) Enum.valueOf(ActivityType.class, r1);
    }

    public static ActivityType[] values() {
        return (ActivityType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
