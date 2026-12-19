package net.ihago.room.srv.teamupmatch;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MatchType extends Enum<MatchType> implements WireEnum {
    private static final /* synthetic */ MatchType[] $VALUES = null;
    public static final ProtoAdapter<MatchType> ADAPTER = null;
    public static final MatchType MATCH_AMONG_US = null;
    public static final MatchType MATCH_MLBB = null;
    public static final MatchType MATCH_PUBG = null;
    public static final MatchType UNRECOGNIZED = null;
    public static final MatchType match_None = null;
    private final int value;

    static {
        MatchType r0 = new MatchType("match_None", 0, 0);
        match_None = r0;
        MatchType r1 = new MatchType("MATCH_AMONG_US", 1, 1);
        MATCH_AMONG_US = r1;
        MatchType r3 = new MatchType("MATCH_MLBB", 2, 2);
        MATCH_MLBB = r3;
        MatchType r5 = new MatchType("MATCH_PUBG", 3, 3);
        MATCH_PUBG = r5;
        MatchType r7 = new MatchType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new MatchType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(MatchType.class);
    }

    private MatchType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MatchType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return MATCH_PUBG;
    L14:
        return MATCH_MLBB;
    L16:
        return MATCH_AMONG_US;
    L18:
        return match_None;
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
