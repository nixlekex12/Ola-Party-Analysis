package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GameStatus extends Enum<GameStatus> implements WireEnum {
    private static final /* synthetic */ GameStatus[] $VALUES = null;
    public static final ProtoAdapter<GameStatus> ADAPTER = null;
    public static final GameStatus GAME_STATUS_NONE = null;
    public static final GameStatus GAME_STATUS_NOT_PLAYING = null;
    public static final GameStatus GAME_STATUS_PLAYING = null;
    public static final GameStatus UNRECOGNIZED = null;
    private final int value;

    static {
        GameStatus r0 = new GameStatus("GAME_STATUS_NONE", 0, 0);
        GAME_STATUS_NONE = r0;
        GameStatus r1 = new GameStatus("GAME_STATUS_PLAYING", 1, 1);
        GAME_STATUS_PLAYING = r1;
        GameStatus r3 = new GameStatus("GAME_STATUS_NOT_PLAYING", 2, 2);
        GAME_STATUS_NOT_PLAYING = r3;
        GameStatus r5 = new GameStatus("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new GameStatus[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameStatus.class);
    }

    private GameStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameStatus fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return GAME_STATUS_NOT_PLAYING;
    L12:
        return GAME_STATUS_PLAYING;
    L14:
        return GAME_STATUS_NONE;
    }

    public static GameStatus valueOf(String r1) {
        return (GameStatus) Enum.valueOf(GameStatus.class, r1);
    }

    public static GameStatus[] values() {
        return (GameStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
