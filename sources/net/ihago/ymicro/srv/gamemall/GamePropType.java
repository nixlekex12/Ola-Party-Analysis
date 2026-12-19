package net.ihago.ymicro.srv.gamemall;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GamePropType extends Enum<GamePropType> implements WireEnum {
    private static final /* synthetic */ GamePropType[] $VALUES = null;
    public static final ProtoAdapter<GamePropType> ADAPTER = null;
    public static final GamePropType EGPT_EMOJI = null;
    public static final GamePropType EGPT_GIFT = null;
    public static final GamePropType EGPT_NONE = null;
    public static final GamePropType EGPT_SPOOF = null;
    public static final GamePropType UNRECOGNIZED = null;
    private final int value;

    static {
        GamePropType r0 = new GamePropType("EGPT_NONE", 0, 0);
        EGPT_NONE = r0;
        GamePropType r1 = new GamePropType("EGPT_EMOJI", 1, 1);
        EGPT_EMOJI = r1;
        GamePropType r3 = new GamePropType("EGPT_GIFT", 2, 2);
        EGPT_GIFT = r3;
        GamePropType r5 = new GamePropType("EGPT_SPOOF", 3, 3);
        EGPT_SPOOF = r5;
        GamePropType r7 = new GamePropType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new GamePropType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(GamePropType.class);
    }

    private GamePropType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GamePropType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return EGPT_SPOOF;
    L14:
        return EGPT_GIFT;
    L16:
        return EGPT_EMOJI;
    L18:
        return EGPT_NONE;
    }

    public static GamePropType valueOf(String r1) {
        return (GamePropType) Enum.valueOf(GamePropType.class, r1);
    }

    public static GamePropType[] values() {
        return (GamePropType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
