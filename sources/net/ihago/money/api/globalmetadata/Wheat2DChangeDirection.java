package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Wheat2DChangeDirection extends Enum<Wheat2DChangeDirection> implements WireEnum {
    private static final /* synthetic */ Wheat2DChangeDirection[] $VALUES = null;
    public static final ProtoAdapter<Wheat2DChangeDirection> ADAPTER = null;
    public static final Wheat2DChangeDirection UNRECOGNIZED = null;
    public static final Wheat2DChangeDirection Wheat2DChangeDirectionNone = null;
    public static final Wheat2DChangeDirection Wheat2DChangeDirectionPortrait = null;
    public static final Wheat2DChangeDirection Wheat2DChangeDirectionTransverse = null;
    private final int value;

    static {
        Wheat2DChangeDirection r0 = new Wheat2DChangeDirection("Wheat2DChangeDirectionNone", 0, 0);
        Wheat2DChangeDirectionNone = r0;
        Wheat2DChangeDirection r1 = new Wheat2DChangeDirection("Wheat2DChangeDirectionPortrait", 1, 1);
        Wheat2DChangeDirectionPortrait = r1;
        Wheat2DChangeDirection r3 = new Wheat2DChangeDirection("Wheat2DChangeDirectionTransverse", 2, 2);
        Wheat2DChangeDirectionTransverse = r3;
        Wheat2DChangeDirection r5 = new Wheat2DChangeDirection("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new Wheat2DChangeDirection[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(Wheat2DChangeDirection.class);
    }

    private Wheat2DChangeDirection(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Wheat2DChangeDirection fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return Wheat2DChangeDirectionTransverse;
    L12:
        return Wheat2DChangeDirectionPortrait;
    L14:
        return Wheat2DChangeDirectionNone;
    }

    public static Wheat2DChangeDirection valueOf(String r1) {
        return (Wheat2DChangeDirection) Enum.valueOf(Wheat2DChangeDirection.class, r1);
    }

    public static Wheat2DChangeDirection[] values() {
        return (Wheat2DChangeDirection[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
