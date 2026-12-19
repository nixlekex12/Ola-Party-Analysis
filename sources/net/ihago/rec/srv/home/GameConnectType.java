package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GameConnectType extends Enum<GameConnectType> implements WireEnum {
    private static final /* synthetic */ GameConnectType[] $VALUES = null;
    public static final ProtoAdapter<GameConnectType> ADAPTER = null;
    public static final GameConnectType GameConnectTypeDirect = null;
    public static final GameConnectType GameConnectTypeNone = null;
    public static final GameConnectType GameConnectTypeWebSocket = null;
    public static final GameConnectType UNRECOGNIZED = null;
    private final int value;

    static {
        GameConnectType r0 = new GameConnectType("GameConnectTypeNone", 0, 0);
        GameConnectTypeNone = r0;
        GameConnectType r1 = new GameConnectType("GameConnectTypeWebSocket", 1, 1);
        GameConnectTypeWebSocket = r1;
        GameConnectType r3 = new GameConnectType("GameConnectTypeDirect", 2, 2);
        GameConnectTypeDirect = r3;
        GameConnectType r5 = new GameConnectType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new GameConnectType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameConnectType.class);
    }

    private GameConnectType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameConnectType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return GameConnectTypeDirect;
    L12:
        return GameConnectTypeWebSocket;
    L14:
        return GameConnectTypeNone;
    }

    public static GameConnectType valueOf(String r1) {
        return (GameConnectType) Enum.valueOf(GameConnectType.class, r1);
    }

    public static GameConnectType[] values() {
        return (GameConnectType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
