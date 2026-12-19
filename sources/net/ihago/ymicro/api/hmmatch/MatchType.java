package net.ihago.ymicro.api.hmmatch;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MatchType extends Enum<MatchType> implements WireEnum {
    private static final /* synthetic */ MatchType[] $VALUES = null;
    public static final ProtoAdapter<MatchType> ADAPTER = null;
    public static final MatchType MATCH_TYPE_DRIFT = null;
    public static final MatchType MATCH_TYPE_NEARBY = null;
    public static final MatchType MATCH_TYPE_RECOMMEND = null;
    public static final MatchType MATCH_TYPE_SOUL = null;
    public static final MatchType MATCH_TYPE_UNSPECIFIED = null;
    public static final MatchType MATCH_TYPE_VOICE = null;
    public static final MatchType Match_TYPE_MASK = null;
    public static final MatchType UNRECOGNIZED = null;
    private final int value;

    static {
        MatchType r0 = new MatchType("MATCH_TYPE_UNSPECIFIED", 0, 0);
        MATCH_TYPE_UNSPECIFIED = r0;
        MatchType r1 = new MatchType("MATCH_TYPE_SOUL", 1, 1);
        MATCH_TYPE_SOUL = r1;
        MatchType r3 = new MatchType("MATCH_TYPE_NEARBY", 2, 2);
        MATCH_TYPE_NEARBY = r3;
        MatchType r5 = new MatchType("MATCH_TYPE_VOICE", 3, 3);
        MATCH_TYPE_VOICE = r5;
        MatchType r7 = new MatchType("MATCH_TYPE_DRIFT", 4, 4);
        MATCH_TYPE_DRIFT = r7;
        MatchType r9 = new MatchType("MATCH_TYPE_RECOMMEND", 5, 5);
        MATCH_TYPE_RECOMMEND = r9;
        MatchType r11 = new MatchType("Match_TYPE_MASK", 6, 6);
        Match_TYPE_MASK = r11;
        MatchType r13 = new MatchType("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new MatchType[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(MatchType.class);
    }

    private MatchType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MatchType fromValue(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return Match_TYPE_MASK;
    L8:
        return MATCH_TYPE_RECOMMEND;
    L10:
        return MATCH_TYPE_DRIFT;
    L12:
        return MATCH_TYPE_VOICE;
    L14:
        return MATCH_TYPE_NEARBY;
    L16:
        return MATCH_TYPE_SOUL;
    L18:
        return MATCH_TYPE_UNSPECIFIED;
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
