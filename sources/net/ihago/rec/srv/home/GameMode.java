package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GameMode extends Enum<GameMode> implements WireEnum {
    private static final /* synthetic */ GameMode[] $VALUES = null;
    public static final ProtoAdapter<GameMode> ADAPTER = null;
    public static final GameMode GameMode2v2 = null;
    public static final GameMode GameMode3DCommon = null;
    public static final GameMode GameModeCooperation = null;
    public static final GameMode GameModeHagoShow = null;
    public static final GameMode GameModeIndependent = null;
    public static final GameMode GameModeJointOperation = null;
    public static final GameMode GameModeNone = null;
    public static final GameMode GameModePK = null;
    public static final GameMode GameModeRoom = null;
    public static final GameMode GameModeShareScreen = null;
    public static final GameMode GameModeStandalone = null;
    public static final GameMode GameModeTeam = null;
    public static final GameMode GameModeYun = null;
    public static final GameMode UNRECOGNIZED = null;
    private final int value;

    static {
        GameMode r0 = new GameMode("GameModeNone", 0, 0);
        GameModeNone = r0;
        GameMode r1 = new GameMode("GameModePK", 1, 1);
        GameModePK = r1;
        GameMode r3 = new GameMode("GameModeShareScreen", 2, 2);
        GameModeShareScreen = r3;
        GameMode r5 = new GameMode("GameModeStandalone", 3, 3);
        GameModeStandalone = r5;
        GameMode r7 = new GameMode("GameModeTeam", 4, 4);
        GameModeTeam = r7;
        GameMode r9 = new GameMode("GameModeCooperation", 5, 5);
        GameModeCooperation = r9;
        GameMode r11 = new GameMode("GameModeIndependent", 6, 6);
        GameModeIndependent = r11;
        GameMode r13 = new GameMode("GameMode2v2", 7, 7);
        GameMode2v2 = r13;
        GameMode r15 = new GameMode("GameModeRoom", 8, 8);
        GameModeRoom = r15;
        GameMode r14 = new GameMode("GameModeJointOperation", 9, 9);
        GameModeJointOperation = r14;
        GameMode r12 = new GameMode("GameModeHagoShow", 10, 10);
        GameModeHagoShow = r12;
        GameMode r10 = new GameMode("GameModeYun", 11, 11);
        GameModeYun = r10;
        GameMode r8 = new GameMode("GameMode3DCommon", 12, 12);
        GameMode3DCommon = r8;
        GameMode r6 = new GameMode("UNRECOGNIZED", 13, -1);
        UNRECOGNIZED = r6;
        $VALUES = new GameMode[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameMode.class);
    }

    private GameMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameMode fromValue(int r0) {
        switch(r0) {
            case 0: goto L30;
            case 1: goto L28;
            case 2: goto L26;
            case 3: goto L24;
            case 4: goto L22;
            case 5: goto L20;
            case 6: goto L18;
            case 7: goto L16;
            case 8: goto L14;
            case 9: goto L12;
            case 10: goto L10;
            case 11: goto L8;
            case 12: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return GameMode3DCommon;
    L8:
        return GameModeYun;
    L10:
        return GameModeHagoShow;
    L12:
        return GameModeJointOperation;
    L14:
        return GameModeRoom;
    L16:
        return GameMode2v2;
    L18:
        return GameModeIndependent;
    L20:
        return GameModeCooperation;
    L22:
        return GameModeTeam;
    L24:
        return GameModeStandalone;
    L26:
        return GameModeShareScreen;
    L28:
        return GameModePK;
    L30:
        return GameModeNone;
    }

    public static GameMode valueOf(String r1) {
        return (GameMode) Enum.valueOf(GameMode.class, r1);
    }

    public static GameMode[] values() {
        return (GameMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
