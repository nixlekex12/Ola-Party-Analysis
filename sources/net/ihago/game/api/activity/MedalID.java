package net.ihago.game.api.activity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MedalID extends Enum<MedalID> implements WireEnum {
    private static final /* synthetic */ MedalID[] $VALUES = null;
    public static final ProtoAdapter<MedalID> ADAPTER = null;
    public static final MedalID MedalID_NEW_PLAYER = null;
    public static final MedalID MedalID_PLAY_SUPERIOR = null;
    public static final MedalID MedalID_UNKNOWN = null;
    public static final MedalID UNRECOGNIZED = null;
    private final int value;

    static {
        MedalID r0 = new MedalID("MedalID_UNKNOWN", 0, 0);
        MedalID_UNKNOWN = r0;
        MedalID r1 = new MedalID("MedalID_NEW_PLAYER", 1, 500);
        MedalID_NEW_PLAYER = r1;
        MedalID r3 = new MedalID("MedalID_PLAY_SUPERIOR", 2, 600);
        MedalID_PLAY_SUPERIOR = r3;
        MedalID r5 = new MedalID("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new MedalID[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(MedalID.class);
    }

    private MedalID(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MedalID fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 500) goto L12;
        if (r1 == 600) goto L10;
        return UNRECOGNIZED;
    L10:
        return MedalID_PLAY_SUPERIOR;
    L12:
        return MedalID_NEW_PLAYER;
    L14:
        return MedalID_UNKNOWN;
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
