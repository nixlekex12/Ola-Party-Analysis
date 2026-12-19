package ikxd.pkgame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum GameMode extends Enum<GameMode> implements WireEnum {
    private static final /* synthetic */ GameMode[] $VALUES = null;
    public static final ProtoAdapter<GameMode> ADAPTER = null;
    public static final GameMode UNRECOGNIZED = null;
    public static final GameMode k_game_mode_cooperation = null;
    public static final GameMode k_game_mode_none = null;
    public static final GameMode k_game_mode_pk = null;
    public static final GameMode k_game_mode_same_screen = null;
    public static final GameMode k_game_mode_single = null;
    public static final GameMode k_game_mode_team = null;
    private final int value;

    static {
        GameMode r0 = new GameMode("k_game_mode_none", 0, 0);
        k_game_mode_none = r0;
        GameMode r1 = new GameMode("k_game_mode_pk", 1, 1);
        k_game_mode_pk = r1;
        GameMode r3 = new GameMode("k_game_mode_same_screen", 2, 2);
        k_game_mode_same_screen = r3;
        GameMode r5 = new GameMode("k_game_mode_single", 3, 3);
        k_game_mode_single = r5;
        GameMode r7 = new GameMode("k_game_mode_team", 4, 4);
        k_game_mode_team = r7;
        GameMode r9 = new GameMode("k_game_mode_cooperation", 5, 5);
        k_game_mode_cooperation = r9;
        GameMode r11 = new GameMode("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new GameMode[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameMode.class);
    }

    private GameMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameMode fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return k_game_mode_cooperation;
    L18:
        return k_game_mode_team;
    L20:
        return k_game_mode_single;
    L22:
        return k_game_mode_same_screen;
    L24:
        return k_game_mode_pk;
    L26:
        return k_game_mode_none;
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
