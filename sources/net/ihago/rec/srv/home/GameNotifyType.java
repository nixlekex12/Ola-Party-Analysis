package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GameNotifyType extends Enum<GameNotifyType> implements WireEnum {
    private static final /* synthetic */ GameNotifyType[] $VALUES = null;
    public static final ProtoAdapter<GameNotifyType> ADAPTER = null;
    public static final GameNotifyType EGNT_HINT = null;
    public static final GameNotifyType EGNT_NONE = null;
    public static final GameNotifyType EGNT_POP = null;
    public static final GameNotifyType UNRECOGNIZED = null;
    private final int value;

    static {
        GameNotifyType r0 = new GameNotifyType("EGNT_NONE", 0, 0);
        EGNT_NONE = r0;
        GameNotifyType r1 = new GameNotifyType("EGNT_HINT", 1, 1);
        EGNT_HINT = r1;
        GameNotifyType r3 = new GameNotifyType("EGNT_POP", 2, 2);
        EGNT_POP = r3;
        GameNotifyType r5 = new GameNotifyType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new GameNotifyType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameNotifyType.class);
    }

    private GameNotifyType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameNotifyType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return EGNT_POP;
    L12:
        return EGNT_HINT;
    L14:
        return EGNT_NONE;
    }

    public static GameNotifyType valueOf(String r1) {
        return (GameNotifyType) Enum.valueOf(GameNotifyType.class, r1);
    }

    public static GameNotifyType[] values() {
        return (GameNotifyType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
