package net.ihago.ymicro.srv.fmgrowup;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum AwardType extends Enum<AwardType> implements WireEnum {
    private static final /* synthetic */ AwardType[] $VALUES = null;
    public static final ProtoAdapter<AwardType> ADAPTER = null;
    public static final AwardType AWARD_DIAMOND = null;
    public static final AwardType AWARD_MEDAL = null;
    public static final AwardType AWARD_NONE = null;
    public static final AwardType AWARD_RATE_OF_FLOW = null;
    public static final AwardType UNRECOGNIZED = null;
    private final int value;

    static {
        AwardType r0 = new AwardType("AWARD_NONE", 0, 0);
        AWARD_NONE = r0;
        AwardType r1 = new AwardType("AWARD_MEDAL", 1, 1);
        AWARD_MEDAL = r1;
        AwardType r3 = new AwardType("AWARD_RATE_OF_FLOW", 2, 2);
        AWARD_RATE_OF_FLOW = r3;
        AwardType r5 = new AwardType("AWARD_DIAMOND", 3, 3);
        AWARD_DIAMOND = r5;
        AwardType r7 = new AwardType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new AwardType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(AwardType.class);
    }

    private AwardType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AwardType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return AWARD_DIAMOND;
    L14:
        return AWARD_RATE_OF_FLOW;
    L16:
        return AWARD_MEDAL;
    L18:
        return AWARD_NONE;
    }

    public static AwardType valueOf(String r1) {
        return (AwardType) Enum.valueOf(AwardType.class, r1);
    }

    public static AwardType[] values() {
        return (AwardType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
