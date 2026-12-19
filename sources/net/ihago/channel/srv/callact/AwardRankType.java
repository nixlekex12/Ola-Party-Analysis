package net.ihago.channel.srv.callact;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum AwardRankType extends Enum<AwardRankType> implements WireEnum {
    private static final /* synthetic */ AwardRankType[] $VALUES = null;
    public static final ProtoAdapter<AwardRankType> ADAPTER = null;
    public static final AwardRankType ART_GIFT = null;
    public static final AwardRankType ART_INTERACTION = null;
    public static final AwardRankType ART_NONE = null;
    public static final AwardRankType UNRECOGNIZED = null;
    private final int value;

    static {
        AwardRankType r0 = new AwardRankType("ART_NONE", 0, 0);
        ART_NONE = r0;
        AwardRankType r1 = new AwardRankType("ART_GIFT", 1, 1);
        ART_GIFT = r1;
        AwardRankType r3 = new AwardRankType("ART_INTERACTION", 2, 2);
        ART_INTERACTION = r3;
        AwardRankType r5 = new AwardRankType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new AwardRankType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(AwardRankType.class);
    }

    private AwardRankType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AwardRankType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return ART_INTERACTION;
    L12:
        return ART_GIFT;
    L14:
        return ART_NONE;
    }

    public static AwardRankType valueOf(String r1) {
        return (AwardRankType) Enum.valueOf(AwardRankType.class, r1);
    }

    public static AwardRankType[] values() {
        return (AwardRankType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
