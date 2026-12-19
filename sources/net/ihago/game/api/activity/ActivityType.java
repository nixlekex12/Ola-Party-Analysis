package net.ihago.game.api.activity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ActivityType extends Enum<ActivityType> implements WireEnum {
    private static final /* synthetic */ ActivityType[] $VALUES = null;
    public static final ProtoAdapter<ActivityType> ADAPTER = null;
    public static final ActivityType LIMITED_ACTIVITY = null;
    public static final ActivityType UNRECOGNIZED = null;
    private final int value;

    static {
        ActivityType r0 = new ActivityType("LIMITED_ACTIVITY", 0, 0);
        LIMITED_ACTIVITY = r0;
        ActivityType r1 = new ActivityType("UNRECOGNIZED", 1, -1);
        UNRECOGNIZED = r1;
        $VALUES = new ActivityType[]{r0, r1};
        ADAPTER = ProtoAdapter.newEnumAdapter(ActivityType.class);
    }

    private ActivityType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ActivityType fromValue(int r0) {
        if (r0 == 0) goto L6;
        return UNRECOGNIZED;
    L6:
        return LIMITED_ACTIVITY;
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
