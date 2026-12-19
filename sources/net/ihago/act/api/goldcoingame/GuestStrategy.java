package net.ihago.act.api.goldcoingame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum GuestStrategy extends Enum<GuestStrategy> implements WireEnum {
    private static final /* synthetic */ GuestStrategy[] $VALUES = null;
    public static final ProtoAdapter<GuestStrategy> ADAPTER = null;
    public static final GuestStrategy StrategyA = null;
    public static final GuestStrategy StrategyNone = null;
    public static final GuestStrategy UNRECOGNIZED = null;
    private final int value;

    static {
        GuestStrategy r0 = new GuestStrategy("StrategyNone", 0, 0);
        StrategyNone = r0;
        GuestStrategy r1 = new GuestStrategy("StrategyA", 1, 1);
        StrategyA = r1;
        GuestStrategy r3 = new GuestStrategy("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new GuestStrategy[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(GuestStrategy.class);
    }

    private GuestStrategy(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GuestStrategy fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return StrategyA;
    L10:
        return StrategyNone;
    }

    public static GuestStrategy valueOf(String r1) {
        return (GuestStrategy) Enum.valueOf(GuestStrategy.class, r1);
    }

    public static GuestStrategy[] values() {
        return (GuestStrategy[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
