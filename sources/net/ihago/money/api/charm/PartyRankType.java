package net.ihago.money.api.charm;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PartyRankType extends Enum<PartyRankType> implements WireEnum {
    private static final /* synthetic */ PartyRankType[] $VALUES = null;
    public static final ProtoAdapter<PartyRankType> ADAPTER = null;
    public static final PartyRankType UNRECOGNIZED = null;
    public static final PartyRankType kPartyRankTypCharm = null;
    public static final PartyRankType kPartyRankTypeContribution = null;
    public static final PartyRankType kPartyRankTypeNone = null;
    private final int value;

    static {
        PartyRankType r0 = new PartyRankType("kPartyRankTypeNone", 0, 0);
        kPartyRankTypeNone = r0;
        PartyRankType r1 = new PartyRankType("kPartyRankTypCharm", 1, 1);
        kPartyRankTypCharm = r1;
        PartyRankType r3 = new PartyRankType("kPartyRankTypeContribution", 2, 2);
        kPartyRankTypeContribution = r3;
        PartyRankType r5 = new PartyRankType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new PartyRankType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(PartyRankType.class);
    }

    private PartyRankType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PartyRankType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return kPartyRankTypeContribution;
    L12:
        return kPartyRankTypCharm;
    L14:
        return kPartyRankTypeNone;
    }

    public static PartyRankType valueOf(String r1) {
        return (PartyRankType) Enum.valueOf(PartyRankType.class, r1);
    }

    public static PartyRankType[] values() {
        return (PartyRankType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
