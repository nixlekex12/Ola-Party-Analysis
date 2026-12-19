package net.ihago.act.api.goldcoingame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum GameResult extends Enum<GameResult> implements WireEnum {
    private static final /* synthetic */ GameResult[] $VALUES = null;
    public static final ProtoAdapter<GameResult> ADAPTER = null;
    public static final GameResult UNRECOGNIZED = null;
    public static final GameResult kLose = null;
    public static final GameResult kNone = null;
    public static final GameResult kTie = null;
    public static final GameResult kWin = null;
    private final int value;

    static {
        GameResult r0 = new GameResult("kNone", 0, 0);
        kNone = r0;
        GameResult r1 = new GameResult("kWin", 1, 1);
        kWin = r1;
        GameResult r3 = new GameResult("kLose", 2, 2);
        kLose = r3;
        GameResult r5 = new GameResult("kTie", 3, 3);
        kTie = r5;
        GameResult r7 = new GameResult("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new GameResult[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameResult.class);
    }

    private GameResult(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameResult fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kTie;
    L14:
        return kLose;
    L16:
        return kWin;
    L18:
        return kNone;
    }

    public static GameResult valueOf(String r1) {
        return (GameResult) Enum.valueOf(GameResult.class, r1);
    }

    public static GameResult[] values() {
        return (GameResult[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
