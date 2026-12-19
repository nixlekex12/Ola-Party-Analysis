package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GameDevType extends Enum<GameDevType> implements WireEnum {
    private static final /* synthetic */ GameDevType[] $VALUES = null;
    public static final ProtoAdapter<GameDevType> ADAPTER = null;
    public static final GameDevType GameDevExpandLUA_ETC2 = null;
    public static final GameDevType GameDevExpandLUA_ETC2SYS32 = null;
    public static final GameDevType GameDevExpandLUA_ETC2SYS64 = null;
    public static final GameDevType GameDevExpandLUA_SYS32 = null;
    public static final GameDevType GameDevExpandLUA_SYS64 = null;
    public static final GameDevType GameDevTypeCOCO = null;
    public static final GameDevType GameDevTypeH5 = null;
    public static final GameDevType GameDevTypeH5_PKG = null;
    public static final GameDevType GameDevTypeLUA = null;
    public static final GameDevType GameDevTypeNone = null;
    public static final GameDevType GameDevTypeYun = null;
    public static final GameDevType UNRECOGNIZED = null;
    private final int value;

    static {
        GameDevType r0 = new GameDevType("GameDevTypeNone", 0, 0);
        GameDevTypeNone = r0;
        GameDevType r1 = new GameDevType("GameDevTypeCOCO", 1, 1);
        GameDevTypeCOCO = r1;
        GameDevType r3 = new GameDevType("GameDevTypeH5", 2, 2);
        GameDevTypeH5 = r3;
        GameDevType r5 = new GameDevType("GameDevTypeLUA", 3, 3);
        GameDevTypeLUA = r5;
        GameDevType r7 = new GameDevType("GameDevTypeH5_PKG", 4, 20);
        GameDevTypeH5_PKG = r7;
        GameDevType r9 = new GameDevType("GameDevExpandLUA_SYS64", 5, 30);
        GameDevExpandLUA_SYS64 = r9;
        GameDevType r11 = new GameDevType("GameDevExpandLUA_SYS32", 6, 31);
        GameDevExpandLUA_SYS32 = r11;
        GameDevType r13 = new GameDevType("GameDevExpandLUA_ETC2SYS64", 7, 32);
        GameDevExpandLUA_ETC2SYS64 = r13;
        GameDevType r12 = new GameDevType("GameDevExpandLUA_ETC2SYS32", 8, 33);
        GameDevExpandLUA_ETC2SYS32 = r12;
        GameDevType r10 = new GameDevType("GameDevExpandLUA_ETC2", 9, 34);
        GameDevExpandLUA_ETC2 = r10;
        GameDevType r8 = new GameDevType("GameDevTypeYun", 10, 100);
        GameDevTypeYun = r8;
        GameDevType r6 = new GameDevType("UNRECOGNIZED", 11, -1);
        UNRECOGNIZED = r6;
        $VALUES = new GameDevType[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameDevType.class);
    }

    private GameDevType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameDevType fromValue(int r1) {
        if (r1 == 0) goto L37;
        if (r1 == 1) goto L35;
        if (r1 == 2) goto L33;
        if (r1 == 3) goto L31;
        if (r1 == 20) goto L29;
        if (r1 == 100) goto L27;
        switch(r1) {
            case 30: goto L25;
            case 31: goto L23;
            case 32: goto L21;
            case 33: goto L19;
            case 34: goto L17;
            default: goto L15;
        };
    L15:
        return UNRECOGNIZED;
    L17:
        return GameDevExpandLUA_ETC2;
    L19:
        return GameDevExpandLUA_ETC2SYS32;
    L21:
        return GameDevExpandLUA_ETC2SYS64;
    L23:
        return GameDevExpandLUA_SYS32;
    L25:
        return GameDevExpandLUA_SYS64;
    L27:
        return GameDevTypeYun;
    L29:
        return GameDevTypeH5_PKG;
    L31:
        return GameDevTypeLUA;
    L33:
        return GameDevTypeH5;
    L35:
        return GameDevTypeCOCO;
    L37:
        return GameDevTypeNone;
    }

    public static GameDevType valueOf(String r1) {
        return (GameDevType) Enum.valueOf(GameDevType.class, r1);
    }

    public static GameDevType[] values() {
        return (GameDevType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
