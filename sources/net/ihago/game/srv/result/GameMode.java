package net.ihago.game.srv.result;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GameMode extends Enum<GameMode> implements WireEnum {
    private static final /* synthetic */ GameMode[] $VALUES = null;
    public static final ProtoAdapter<GameMode> ADAPTER = null;
    public static final GameMode EGM_MULTIPLAYER = null;
    public static final GameMode EGM_NONE = null;
    public static final GameMode EGM_PK = null;
    public static final GameMode UNRECOGNIZED = null;
    private final int value;

    static {
        GameMode r0 = new GameMode("EGM_NONE", 0, 0);
        EGM_NONE = r0;
        GameMode r1 = new GameMode("EGM_PK", 1, 1);
        EGM_PK = r1;
        GameMode r3 = new GameMode("EGM_MULTIPLAYER", 2, 2);
        EGM_MULTIPLAYER = r3;
        GameMode r5 = new GameMode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new GameMode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameMode.class);
    }

    private GameMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameMode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return EGM_MULTIPLAYER;
    L12:
        return EGM_PK;
    L14:
        return EGM_NONE;
    }

    public static GameMode valueOf(String r1) {
        return (GameMode) Enum.valueOf(GameMode.class, r1);
    }

    public static GameMode[] values() {
        return (GameMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
