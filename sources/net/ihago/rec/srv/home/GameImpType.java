package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GameImpType extends Enum<GameImpType> implements WireEnum {
    private static final /* synthetic */ GameImpType[] $VALUES = null;
    public static final ProtoAdapter<GameImpType> ADAPTER = null;
    public static final GameImpType GameImpTypeClientGame = null;
    public static final GameImpType GameImpTypeNone = null;
    public static final GameImpType GameImpTypePkgGame = null;
    public static final GameImpType UNRECOGNIZED = null;
    private final int value;

    static {
        GameImpType r0 = new GameImpType("GameImpTypeNone", 0, 0);
        GameImpTypeNone = r0;
        GameImpType r1 = new GameImpType("GameImpTypePkgGame", 1, 1);
        GameImpTypePkgGame = r1;
        GameImpType r3 = new GameImpType("GameImpTypeClientGame", 2, 2);
        GameImpTypeClientGame = r3;
        GameImpType r5 = new GameImpType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new GameImpType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameImpType.class);
    }

    private GameImpType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameImpType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return GameImpTypeClientGame;
    L12:
        return GameImpTypePkgGame;
    L14:
        return GameImpTypeNone;
    }

    public static GameImpType valueOf(String r1) {
        return (GameImpType) Enum.valueOf(GameImpType.class, r1);
    }

    public static GameImpType[] values() {
        return (GameImpType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
