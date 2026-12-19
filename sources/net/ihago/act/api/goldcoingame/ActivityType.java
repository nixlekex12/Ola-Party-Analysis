package net.ihago.act.api.goldcoingame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ActivityType extends Enum<ActivityType> implements WireEnum {
    private static final /* synthetic */ ActivityType[] $VALUES = null;
    public static final ProtoAdapter<ActivityType> ADAPTER = null;
    public static final ActivityType Game = null;
    public static final ActivityType H5 = null;
    public static final ActivityType UNRECOGNIZED = null;
    private final int value;

    static {
        ActivityType r0 = new ActivityType("H5", 0, 0);
        H5 = r0;
        ActivityType r1 = new ActivityType("Game", 1, 1);
        Game = r1;
        ActivityType r3 = new ActivityType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ActivityType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ActivityType.class);
    }

    private ActivityType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ActivityType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return Game;
    L10:
        return H5;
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
