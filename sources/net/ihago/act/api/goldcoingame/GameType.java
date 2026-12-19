package net.ihago.act.api.goldcoingame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum GameType extends Enum<GameType> implements WireEnum {
    private static final /* synthetic */ GameType[] $VALUES = null;
    public static final ProtoAdapter<GameType> ADAPTER = null;
    public static final GameType UNRECOGNIZED = null;
    public static final GameType k1V1 = null;
    public static final GameType kMP = null;
    public static final GameType kNoneType = null;
    private final int value;

    static {
        GameType r0 = new GameType("kNoneType", 0, 0);
        kNoneType = r0;
        GameType r1 = new GameType("k1V1", 1, 1);
        k1V1 = r1;
        GameType r3 = new GameType("kMP", 2, 4);
        kMP = r3;
        GameType r5 = new GameType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new GameType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameType.class);
    }

    private GameType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 4) goto L10;
        return UNRECOGNIZED;
    L10:
        return kMP;
    L12:
        return k1V1;
    L14:
        return kNoneType;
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
