package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GameTabSource extends Enum<GameTabSource> implements WireEnum {
    private static final /* synthetic */ GameTabSource[] $VALUES = null;
    public static final ProtoAdapter<GameTabSource> ADAPTER = null;
    public static final GameTabSource EGTS_H5 = null;
    public static final GameTabSource EGTS_NONE = null;
    public static final GameTabSource EGTS_ORIGINAL = null;
    public static final GameTabSource UNRECOGNIZED = null;
    private final int value;

    static {
        GameTabSource r0 = new GameTabSource("EGTS_NONE", 0, 0);
        EGTS_NONE = r0;
        GameTabSource r1 = new GameTabSource("EGTS_ORIGINAL", 1, 1);
        EGTS_ORIGINAL = r1;
        GameTabSource r3 = new GameTabSource("EGTS_H5", 2, 2);
        EGTS_H5 = r3;
        GameTabSource r5 = new GameTabSource("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new GameTabSource[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameTabSource.class);
    }

    private GameTabSource(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameTabSource fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return EGTS_H5;
    L12:
        return EGTS_ORIGINAL;
    L14:
        return EGTS_NONE;
    }

    public static GameTabSource valueOf(String r1) {
        return (GameTabSource) Enum.valueOf(GameTabSource.class, r1);
    }

    public static GameTabSource[] values() {
        return (GameTabSource[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
