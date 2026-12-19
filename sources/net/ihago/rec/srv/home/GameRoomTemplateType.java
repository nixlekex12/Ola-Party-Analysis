package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GameRoomTemplateType extends Enum<GameRoomTemplateType> implements WireEnum {
    private static final /* synthetic */ GameRoomTemplateType[] $VALUES = null;
    public static final ProtoAdapter<GameRoomTemplateType> ADAPTER = null;
    public static final GameRoomTemplateType GameRoomTemplateTypeDIY = null;
    public static final GameRoomTemplateType GameRoomTemplateTypeDefault = null;
    public static final GameRoomTemplateType GameRoomTemplateTypeNULL = null;
    public static final GameRoomTemplateType GameRoomTemplateTypeNone = null;
    public static final GameRoomTemplateType UNRECOGNIZED = null;
    private final int value;

    static {
        GameRoomTemplateType r0 = new GameRoomTemplateType("GameRoomTemplateTypeNone", 0, 0);
        GameRoomTemplateTypeNone = r0;
        GameRoomTemplateType r1 = new GameRoomTemplateType("GameRoomTemplateTypeDefault", 1, 1);
        GameRoomTemplateTypeDefault = r1;
        GameRoomTemplateType r3 = new GameRoomTemplateType("GameRoomTemplateTypeDIY", 2, 2);
        GameRoomTemplateTypeDIY = r3;
        GameRoomTemplateType r5 = new GameRoomTemplateType("GameRoomTemplateTypeNULL", 3, 3);
        GameRoomTemplateTypeNULL = r5;
        GameRoomTemplateType r7 = new GameRoomTemplateType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new GameRoomTemplateType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameRoomTemplateType.class);
    }

    private GameRoomTemplateType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameRoomTemplateType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return GameRoomTemplateTypeNULL;
    L14:
        return GameRoomTemplateTypeDIY;
    L16:
        return GameRoomTemplateTypeDefault;
    L18:
        return GameRoomTemplateTypeNone;
    }

    public static GameRoomTemplateType valueOf(String r1) {
        return (GameRoomTemplateType) Enum.valueOf(GameRoomTemplateType.class, r1);
    }

    public static GameRoomTemplateType[] values() {
        return (GameRoomTemplateType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
