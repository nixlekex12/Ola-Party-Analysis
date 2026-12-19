package net.ihago.growth.srv.influence;

import com.inmobi.commons.core.configs.CrashConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MedalID extends Enum<MedalID> implements WireEnum {
    private static final /* synthetic */ MedalID[] $VALUES = null;
    public static final ProtoAdapter<MedalID> ADAPTER = null;
    public static final MedalID MedalID_3D = null;
    public static final MedalID MedalID_ACTIVITY_STAR = null;
    public static final MedalID MedalID_Game = null;
    public static final MedalID MedalID_KTV = null;
    public static final MedalID MedalID_None = null;
    public static final MedalID MedalID_Talk = null;
    public static final MedalID UNRECOGNIZED = null;
    private final int value;

    static {
        MedalID r0 = new MedalID("MedalID_None", 0, 0);
        MedalID_None = r0;
        MedalID r1 = new MedalID("MedalID_Game", 1, 1);
        MedalID_Game = r1;
        MedalID r3 = new MedalID("MedalID_Talk", 2, 50);
        MedalID_Talk = r3;
        MedalID r5 = new MedalID("MedalID_KTV", 3, 100);
        MedalID_KTV = r5;
        MedalID r7 = new MedalID("MedalID_3D", 4, 150);
        MedalID_3D = r7;
        MedalID r9 = new MedalID("MedalID_ACTIVITY_STAR", 5, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        MedalID_ACTIVITY_STAR = r9;
        MedalID r11 = new MedalID("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new MedalID[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(MedalID.class);
    }

    private MedalID(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MedalID fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 50) goto L22;
        if (r1 == 100) goto L20;
        if (r1 == 150) goto L18;
        if (r1 == 200) goto L16;
        return UNRECOGNIZED;
    L16:
        return MedalID_ACTIVITY_STAR;
    L18:
        return MedalID_3D;
    L20:
        return MedalID_KTV;
    L22:
        return MedalID_Talk;
    L24:
        return MedalID_Game;
    L26:
        return MedalID_None;
    }

    public static MedalID valueOf(String r1) {
        return (MedalID) Enum.valueOf(MedalID.class, r1);
    }

    public static MedalID[] values() {
        return (MedalID[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
