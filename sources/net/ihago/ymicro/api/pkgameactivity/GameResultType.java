package net.ihago.ymicro.api.pkgameactivity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GameResultType extends Enum<GameResultType> implements WireEnum {
    private static final /* synthetic */ GameResultType[] $VALUES = null;
    public static final ProtoAdapter<GameResultType> ADAPTER = null;
    public static final GameResultType EGRT_DRAW = null;
    public static final GameResultType EGRT_LOSE = null;
    public static final GameResultType EGRT_NONE = null;
    public static final GameResultType EGRT_WIN = null;
    public static final GameResultType UNRECOGNIZED = null;
    private final int value;

    static {
        GameResultType r0 = new GameResultType("EGRT_NONE", 0, 0);
        EGRT_NONE = r0;
        GameResultType r1 = new GameResultType("EGRT_WIN", 1, 1);
        EGRT_WIN = r1;
        GameResultType r3 = new GameResultType("EGRT_DRAW", 2, 2);
        EGRT_DRAW = r3;
        GameResultType r5 = new GameResultType("EGRT_LOSE", 3, 3);
        EGRT_LOSE = r5;
        GameResultType r7 = new GameResultType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new GameResultType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameResultType.class);
    }

    private GameResultType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameResultType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return EGRT_LOSE;
    L14:
        return EGRT_DRAW;
    L16:
        return EGRT_WIN;
    L18:
        return EGRT_NONE;
    }

    public static GameResultType valueOf(String r1) {
        return (GameResultType) Enum.valueOf(GameResultType.class, r1);
    }

    public static GameResultType[] values() {
        return (GameResultType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
