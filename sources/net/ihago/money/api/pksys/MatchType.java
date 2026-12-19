package net.ihago.money.api.pksys;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MatchType extends Enum<MatchType> implements WireEnum {
    private static final /* synthetic */ MatchType[] $VALUES = null;
    public static final ProtoAdapter<MatchType> ADAPTER = null;
    public static final MatchType Invite = null;
    public static final MatchType MNone = null;
    public static final MatchType Random = null;
    public static final MatchType UNRECOGNIZED = null;
    private final int value;

    static {
        MatchType r0 = new MatchType("MNone", 0, 0);
        MNone = r0;
        MatchType r1 = new MatchType("Random", 1, 1);
        Random = r1;
        MatchType r3 = new MatchType("Invite", 2, 2);
        Invite = r3;
        MatchType r5 = new MatchType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new MatchType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(MatchType.class);
    }

    private MatchType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MatchType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return Invite;
    L12:
        return Random;
    L14:
        return MNone;
    }

    public static MatchType valueOf(String r1) {
        return (MatchType) Enum.valueOf(MatchType.class, r1);
    }

    public static MatchType[] values() {
        return (MatchType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
