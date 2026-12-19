package net.ihago.act.api.goldcoingame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum DoubleProcessState extends Enum<DoubleProcessState> implements WireEnum {
    private static final /* synthetic */ DoubleProcessState[] $VALUES = null;
    public static final ProtoAdapter<DoubleProcessState> ADAPTER = null;
    public static final DoubleProcessState UNRECOGNIZED = null;
    public static final DoubleProcessState kDouble = null;
    public static final DoubleProcessState kNoneState = null;
    public static final DoubleProcessState kOver = null;
    public static final DoubleProcessState kWaitGame = null;
    public static final DoubleProcessState kWaitPlayer = null;
    private final int value;

    static {
        DoubleProcessState r0 = new DoubleProcessState("kNoneState", 0, 0);
        kNoneState = r0;
        DoubleProcessState r1 = new DoubleProcessState("kDouble", 1, 1);
        kDouble = r1;
        DoubleProcessState r3 = new DoubleProcessState("kOver", 2, 2);
        kOver = r3;
        DoubleProcessState r5 = new DoubleProcessState("kWaitGame", 3, 3);
        kWaitGame = r5;
        DoubleProcessState r7 = new DoubleProcessState("kWaitPlayer", 4, 4);
        kWaitPlayer = r7;
        DoubleProcessState r9 = new DoubleProcessState("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new DoubleProcessState[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(DoubleProcessState.class);
    }

    private DoubleProcessState(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static DoubleProcessState fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return kWaitPlayer;
    L16:
        return kWaitGame;
    L18:
        return kOver;
    L20:
        return kDouble;
    L22:
        return kNoneState;
    }

    public static DoubleProcessState valueOf(String r1) {
        return (DoubleProcessState) Enum.valueOf(DoubleProcessState.class, r1);
    }

    public static DoubleProcessState[] values() {
        return (DoubleProcessState[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
