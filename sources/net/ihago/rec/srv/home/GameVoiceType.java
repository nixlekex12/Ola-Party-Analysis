package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GameVoiceType extends Enum<GameVoiceType> implements WireEnum {
    private static final /* synthetic */ GameVoiceType[] $VALUES = null;
    public static final ProtoAdapter<GameVoiceType> ADAPTER = null;
    public static final GameVoiceType GameVoiceTypeMicChat = null;
    public static final GameVoiceType GameVoiceTypeNone = null;
    public static final GameVoiceType GameVoiceTypePressChat = null;
    public static final GameVoiceType UNRECOGNIZED = null;
    private final int value;

    static {
        GameVoiceType r0 = new GameVoiceType("GameVoiceTypeNone", 0, 0);
        GameVoiceTypeNone = r0;
        GameVoiceType r1 = new GameVoiceType("GameVoiceTypeMicChat", 1, 1);
        GameVoiceTypeMicChat = r1;
        GameVoiceType r3 = new GameVoiceType("GameVoiceTypePressChat", 2, 2);
        GameVoiceTypePressChat = r3;
        GameVoiceType r5 = new GameVoiceType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new GameVoiceType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameVoiceType.class);
    }

    private GameVoiceType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameVoiceType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return GameVoiceTypePressChat;
    L12:
        return GameVoiceTypeMicChat;
    L14:
        return GameVoiceTypeNone;
    }

    public static GameVoiceType valueOf(String r1) {
        return (GameVoiceType) Enum.valueOf(GameVoiceType.class, r1);
    }

    public static GameVoiceType[] values() {
        return (GameVoiceType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
