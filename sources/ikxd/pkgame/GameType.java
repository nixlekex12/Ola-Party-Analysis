package ikxd.pkgame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum GameType extends Enum<GameType> implements WireEnum {
    private static final /* synthetic */ GameType[] $VALUES = null;
    public static final ProtoAdapter<GameType> ADAPTER = null;
    public static final GameType UNRECOGNIZED = null;
    public static final GameType k_game_type_coco = null;
    public static final GameType k_game_type_h5 = null;
    public static final GameType k_game_type_native = null;
    public static final GameType k_game_type_none = null;
    private final int value;

    static {
        GameType r0 = new GameType("k_game_type_none", 0, 0);
        k_game_type_none = r0;
        GameType r1 = new GameType("k_game_type_h5", 1, 1);
        k_game_type_h5 = r1;
        GameType r3 = new GameType("k_game_type_coco", 2, 2);
        k_game_type_coco = r3;
        GameType r5 = new GameType("k_game_type_native", 3, 3);
        k_game_type_native = r5;
        GameType r7 = new GameType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new GameType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameType.class);
    }

    private GameType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return k_game_type_native;
    L14:
        return k_game_type_coco;
    L16:
        return k_game_type_h5;
    L18:
        return k_game_type_none;
    }

    public static GameType valueOf(String r1) {
        return (GameType) Enum.valueOf(GameType.class, r1);
    }

    public static GameType[] values() {
        return (GameType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
