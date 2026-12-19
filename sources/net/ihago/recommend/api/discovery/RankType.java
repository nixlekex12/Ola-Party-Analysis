package net.ihago.recommend.api.discovery;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RankType extends Enum<RankType> implements WireEnum {
    private static final /* synthetic */ RankType[] $VALUES = null;
    public static final ProtoAdapter<RankType> ADAPTER = null;
    public static final RankType RankType3D = null;
    public static final RankType RankTypeActivity = null;
    public static final RankType RankTypeGame = null;
    public static final RankType RankTypeKtv = null;
    public static final RankType RankTypeNone = null;
    public static final RankType RankTypeParty = null;
    public static final RankType UNRECOGNIZED = null;
    private final int value;

    static {
        RankType r0 = new RankType("RankTypeNone", 0, 0);
        RankTypeNone = r0;
        RankType r1 = new RankType("RankTypeGame", 1, 1);
        RankTypeGame = r1;
        RankType r3 = new RankType("RankTypeParty", 2, 2);
        RankTypeParty = r3;
        RankType r5 = new RankType("RankTypeKtv", 3, 3);
        RankTypeKtv = r5;
        RankType r7 = new RankType("RankType3D", 4, 4);
        RankType3D = r7;
        RankType r9 = new RankType("RankTypeActivity", 5, 5);
        RankTypeActivity = r9;
        RankType r11 = new RankType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new RankType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(RankType.class);
    }

    private RankType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RankType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return RankTypeActivity;
    L18:
        return RankType3D;
    L20:
        return RankTypeKtv;
    L22:
        return RankTypeParty;
    L24:
        return RankTypeGame;
    L26:
        return RankTypeNone;
    }

    public static RankType valueOf(String r1) {
        return (RankType) Enum.valueOf(RankType.class, r1);
    }

    public static RankType[] values() {
        return (RankType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
