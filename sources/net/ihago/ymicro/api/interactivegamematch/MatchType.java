package net.ihago.ymicro.api.interactivegamematch;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MatchType extends Enum<MatchType> implements WireEnum {
    private static final /* synthetic */ MatchType[] $VALUES = null;
    public static final ProtoAdapter<MatchType> ADAPTER = null;
    public static final MatchType EMT_INVITE = null;
    public static final MatchType EMT_NONE = null;
    public static final MatchType EMT_RANDOM_MATCH = null;
    public static final MatchType UNRECOGNIZED = null;
    private final int value;

    static {
        MatchType r0 = new MatchType("EMT_NONE", 0, 0);
        EMT_NONE = r0;
        MatchType r1 = new MatchType("EMT_INVITE", 1, 1);
        EMT_INVITE = r1;
        MatchType r3 = new MatchType("EMT_RANDOM_MATCH", 2, 2);
        EMT_RANDOM_MATCH = r3;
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
        return EMT_RANDOM_MATCH;
    L12:
        return EMT_INVITE;
    L14:
        return EMT_NONE;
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
