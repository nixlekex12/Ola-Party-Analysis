package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GameGuideType extends Enum<GameGuideType> implements WireEnum {
    private static final /* synthetic */ GameGuideType[] $VALUES = null;
    public static final ProtoAdapter<GameGuideType> ADAPTER = null;
    public static final GameGuideType GameGuideTypeNewUser = null;
    public static final GameGuideType GameGuideTypeNone = null;
    public static final GameGuideType GameGuideTypeOldUser = null;
    public static final GameGuideType UNRECOGNIZED = null;
    private final int value;

    static {
        GameGuideType r0 = new GameGuideType("GameGuideTypeNone", 0, 0);
        GameGuideTypeNone = r0;
        GameGuideType r1 = new GameGuideType("GameGuideTypeNewUser", 1, 1);
        GameGuideTypeNewUser = r1;
        GameGuideType r3 = new GameGuideType("GameGuideTypeOldUser", 2, 2);
        GameGuideTypeOldUser = r3;
        GameGuideType r5 = new GameGuideType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new GameGuideType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameGuideType.class);
    }

    private GameGuideType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameGuideType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return GameGuideTypeOldUser;
    L12:
        return GameGuideTypeNewUser;
    L14:
        return GameGuideTypeNone;
    }

    public static GameGuideType valueOf(String r1) {
        return (GameGuideType) Enum.valueOf(GameGuideType.class, r1);
    }

    public static GameGuideType[] values() {
        return (GameGuideType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
