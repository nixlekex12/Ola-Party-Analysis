package net.ihago.channel.srv.teamBattle;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GameMode extends Enum<GameMode> implements WireEnum {
    private static final /* synthetic */ GameMode[] $VALUES = null;
    public static final ProtoAdapter<GameMode> ADAPTER = null;
    public static final GameMode GameModeIndie = null;
    public static final GameMode GameModeNone = null;
    public static final GameMode GameModePk = null;
    public static final GameMode GameModeTeam = null;
    public static final GameMode GameModeTwoVsTwo = null;
    public static final GameMode UNRECOGNIZED = null;
    private final int value;

    static {
        GameMode r0 = new GameMode("GameModeNone", 0, 0);
        GameModeNone = r0;
        GameMode r1 = new GameMode("GameModePk", 1, 1);
        GameModePk = r1;
        GameMode r3 = new GameMode("GameModeTeam", 2, 4);
        GameModeTeam = r3;
        GameMode r5 = new GameMode("GameModeTwoVsTwo", 3, 7);
        GameModeTwoVsTwo = r5;
        GameMode r8 = new GameMode("GameModeIndie", 4, 6);
        GameModeIndie = r8;
        GameMode r10 = new GameMode("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r10;
        $VALUES = new GameMode[]{r0, r1, r3, r5, r8, r10};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameMode.class);
    }

    private GameMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameMode fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 6) goto L16;
        if (r1 == 7) goto L14;
        return UNRECOGNIZED;
    L14:
        return GameModeTwoVsTwo;
    L16:
        return GameModeIndie;
    L18:
        return GameModeTeam;
    L20:
        return GameModePk;
    L22:
        return GameModeNone;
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
