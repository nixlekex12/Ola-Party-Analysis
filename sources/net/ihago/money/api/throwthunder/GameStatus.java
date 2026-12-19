package net.ihago.money.api.throwthunder;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GameStatus extends Enum<GameStatus> implements WireEnum {
    private static final /* synthetic */ GameStatus[] $VALUES = null;
    public static final ProtoAdapter<GameStatus> ADAPTER = null;
    public static final GameStatus ForceGameOver = null;
    public static final GameStatus GameNone = null;
    public static final GameStatus GameOver = null;
    public static final GameStatus GamePrgChange = null;
    public static final GameStatus GameStart = null;
    public static final GameStatus ReadyGame = null;
    public static final GameStatus RefreshTime = null;
    public static final GameStatus UNRECOGNIZED = null;
    private final int value;

    static {
        GameStatus r0 = new GameStatus("GameNone", 0, 0);
        GameNone = r0;
        GameStatus r1 = new GameStatus("GameStart", 1, 1);
        GameStart = r1;
        GameStatus r3 = new GameStatus("GamePrgChange", 2, 2);
        GamePrgChange = r3;
        GameStatus r5 = new GameStatus("GameOver", 3, 3);
        GameOver = r5;
        GameStatus r7 = new GameStatus("ForceGameOver", 4, 4);
        ForceGameOver = r7;
        GameStatus r9 = new GameStatus("RefreshTime", 5, 5);
        RefreshTime = r9;
        GameStatus r11 = new GameStatus("ReadyGame", 6, 6);
        ReadyGame = r11;
        GameStatus r13 = new GameStatus("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new GameStatus[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameStatus.class);
    }

    private GameStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameStatus fromValue(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return ReadyGame;
    L8:
        return RefreshTime;
    L10:
        return ForceGameOver;
    L12:
        return GameOver;
    L14:
        return GamePrgChange;
    L16:
        return GameStart;
    L18:
        return GameNone;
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
