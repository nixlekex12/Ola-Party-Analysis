package net.ihago.achievement.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum MedalType extends Enum<MedalType> implements WireEnum {
    private static final /* synthetic */ MedalType[] $VALUES = null;
    public static final ProtoAdapter<MedalType> ADAPTER = null;
    public static final MedalType MedalType_BBS = null;
    public static final MedalType MedalType_GAME = null;
    public static final MedalType MedalType_MONEY = null;
    public static final MedalType MedalType_NONE = null;
    public static final MedalType UNRECOGNIZED = null;
    private final int value;

    static {
        MedalType r0 = new MedalType("MedalType_NONE", 0, 0);
        MedalType_NONE = r0;
        MedalType r1 = new MedalType("MedalType_GAME", 1, 1);
        MedalType_GAME = r1;
        MedalType r3 = new MedalType("MedalType_BBS", 2, 2);
        MedalType_BBS = r3;
        MedalType r5 = new MedalType("MedalType_MONEY", 3, 3);
        MedalType_MONEY = r5;
        MedalType r7 = new MedalType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new MedalType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(MedalType.class);
    }

    private MedalType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MedalType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return MedalType_MONEY;
    L14:
        return MedalType_BBS;
    L16:
        return MedalType_GAME;
    L18:
        return MedalType_NONE;
    }

    public static MedalType valueOf(String r1) {
        return (MedalType) Enum.valueOf(MedalType.class, r1);
    }

    public static MedalType[] values() {
        return (MedalType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
