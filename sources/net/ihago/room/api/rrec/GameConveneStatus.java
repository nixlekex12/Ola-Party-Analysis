package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GameConveneStatus extends Enum<GameConveneStatus> implements WireEnum {
    private static final /* synthetic */ GameConveneStatus[] $VALUES = null;
    public static final ProtoAdapter<GameConveneStatus> ADAPTER = null;
    public static final GameConveneStatus GAME_CONVENE_STATUS_CONVENING = null;
    public static final GameConveneStatus GAME_CONVENE_STATUS_NONE = null;
    public static final GameConveneStatus GAME_CONVENE_STATUS_NOT_CONVENE = null;
    public static final GameConveneStatus UNRECOGNIZED = null;
    private final int value;

    static {
        GameConveneStatus r0 = new GameConveneStatus("GAME_CONVENE_STATUS_NONE", 0, 0);
        GAME_CONVENE_STATUS_NONE = r0;
        GameConveneStatus r1 = new GameConveneStatus("GAME_CONVENE_STATUS_NOT_CONVENE", 1, 1);
        GAME_CONVENE_STATUS_NOT_CONVENE = r1;
        GameConveneStatus r3 = new GameConveneStatus("GAME_CONVENE_STATUS_CONVENING", 2, 2);
        GAME_CONVENE_STATUS_CONVENING = r3;
        GameConveneStatus r5 = new GameConveneStatus("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new GameConveneStatus[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameConveneStatus.class);
    }

    private GameConveneStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameConveneStatus fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return GAME_CONVENE_STATUS_CONVENING;
    L12:
        return GAME_CONVENE_STATUS_NOT_CONVENE;
    L14:
        return GAME_CONVENE_STATUS_NONE;
    }

    public static GameConveneStatus valueOf(String r1) {
        return (GameConveneStatus) Enum.valueOf(GameConveneStatus.class, r1);
    }

    public static GameConveneStatus[] values() {
        return (GameConveneStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
