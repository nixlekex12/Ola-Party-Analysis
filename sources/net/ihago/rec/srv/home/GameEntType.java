package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GameEntType extends Enum<GameEntType> implements WireEnum {
    private static final /* synthetic */ GameEntType[] $VALUES = null;
    public static final ProtoAdapter<GameEntType> ADAPTER = null;
    public static final GameEntType GameEntTypeNone = null;
    public static final GameEntType GameEntTypeSameScreen = null;
    public static final GameEntType GameEntTypeSingle = null;
    public static final GameEntType UNRECOGNIZED = null;
    private final int value;

    static {
        GameEntType r0 = new GameEntType("GameEntTypeNone", 0, 0);
        GameEntTypeNone = r0;
        GameEntType r1 = new GameEntType("GameEntTypeSingle", 1, 1);
        GameEntTypeSingle = r1;
        GameEntType r3 = new GameEntType("GameEntTypeSameScreen", 2, 2);
        GameEntTypeSameScreen = r3;
        GameEntType r5 = new GameEntType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new GameEntType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameEntType.class);
    }

    private GameEntType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameEntType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return GameEntTypeSameScreen;
    L12:
        return GameEntTypeSingle;
    L14:
        return GameEntTypeNone;
    }

    public static GameEntType valueOf(String r1) {
        return (GameEntType) Enum.valueOf(GameEntType.class, r1);
    }

    public static GameEntType[] values() {
        return (GameEntType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
