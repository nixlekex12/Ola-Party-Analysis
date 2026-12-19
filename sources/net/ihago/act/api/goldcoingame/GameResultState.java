package net.ihago.act.api.goldcoingame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum GameResultState extends Enum<GameResultState> implements WireEnum {
    private static final /* synthetic */ GameResultState[] $VALUES = null;
    public static final ProtoAdapter<GameResultState> ADAPTER = null;
    public static final GameResultState UNRECOGNIZED = null;
    public static final GameResultState kStateNotEngouhNoAward = null;
    public static final GameResultState kStateNotEnoughCanAward = null;
    public static final GameResultState kStateOk = null;
    public static final GameResultState kStateReachLimit = null;
    private final int value;

    static {
        GameResultState r0 = new GameResultState("kStateOk", 0, 0);
        kStateOk = r0;
        GameResultState r1 = new GameResultState("kStateReachLimit", 1, 1);
        kStateReachLimit = r1;
        GameResultState r3 = new GameResultState("kStateNotEnoughCanAward", 2, 2);
        kStateNotEnoughCanAward = r3;
        GameResultState r5 = new GameResultState("kStateNotEngouhNoAward", 3, 3);
        kStateNotEngouhNoAward = r5;
        GameResultState r7 = new GameResultState("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new GameResultState[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameResultState.class);
    }

    private GameResultState(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameResultState fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kStateNotEngouhNoAward;
    L14:
        return kStateNotEnoughCanAward;
    L16:
        return kStateReachLimit;
    L18:
        return kStateOk;
    }

    public static GameResultState valueOf(String r1) {
        return (GameResultState) Enum.valueOf(GameResultState.class, r1);
    }

    public static GameResultState[] values() {
        return (GameResultState[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
