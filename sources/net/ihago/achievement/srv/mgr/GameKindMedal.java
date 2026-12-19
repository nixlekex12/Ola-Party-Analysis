package net.ihago.achievement.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum GameKindMedal extends Enum<GameKindMedal> implements WireEnum {
    private static final /* synthetic */ GameKindMedal[] $VALUES = null;
    public static final ProtoAdapter<GameKindMedal> ADAPTER = null;
    public static final GameKindMedal BRAINKING = null;
    public static final GameKindMedal GAMBLING = null;
    public static final GameKindMedal GKM_NONE = null;
    public static final GameKindMedal MVP = null;
    public static final GameKindMedal QUICK = null;
    public static final GameKindMedal UNRECOGNIZED = null;
    private final int value;

    static {
        GameKindMedal r0 = new GameKindMedal("GKM_NONE", 0, 0);
        GKM_NONE = r0;
        GameKindMedal r1 = new GameKindMedal("MVP", 1, 1);
        MVP = r1;
        GameKindMedal r3 = new GameKindMedal("QUICK", 2, 2);
        QUICK = r3;
        GameKindMedal r5 = new GameKindMedal("GAMBLING", 3, 3);
        GAMBLING = r5;
        GameKindMedal r7 = new GameKindMedal("BRAINKING", 4, 4);
        BRAINKING = r7;
        GameKindMedal r9 = new GameKindMedal("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new GameKindMedal[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(GameKindMedal.class);
    }

    private GameKindMedal(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GameKindMedal fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return BRAINKING;
    L16:
        return GAMBLING;
    L18:
        return QUICK;
    L20:
        return MVP;
    L22:
        return GKM_NONE;
    }

    public static GameKindMedal valueOf(String r1) {
        return (GameKindMedal) Enum.valueOf(GameKindMedal.class, r1);
    }

    public static GameKindMedal[] values() {
        return (GameKindMedal[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
