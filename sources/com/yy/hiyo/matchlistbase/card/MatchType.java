package com.yy.hiyo.matchlistbase.card;

/* JADX INFO: loaded from: classes8.dex */
public final enum MatchType extends Enum<MatchType> {
    private static final /* synthetic */ MatchType[] $VALUES = null;
    public static final MatchType MATCH_RECOMMEND = null;
    public static final MatchType MATCH_TYPE_DRIFT = null;
    public static final MatchType MATCH_TYPE_MASK = null;
    public static final MatchType MATCH_TYPE_NEARBY = null;
    public static final MatchType MATCH_TYPE_SOUL = null;
    public static final MatchType MATCH_TYPE_UNSPECIFIED = null;
    public static final MatchType MATCH_TYPE_VOICE = null;
    private final int type;

    private static final /* synthetic */ MatchType[] $values() {
        return new MatchType[]{MATCH_TYPE_UNSPECIFIED, MATCH_TYPE_SOUL, MATCH_TYPE_NEARBY, MATCH_TYPE_VOICE, MATCH_TYPE_DRIFT, MATCH_RECOMMEND, MATCH_TYPE_MASK};
    }

    static {
        MATCH_TYPE_UNSPECIFIED = new MatchType("MATCH_TYPE_UNSPECIFIED", 0, 0);
        MATCH_TYPE_SOUL = new MatchType("MATCH_TYPE_SOUL", 1, 1);
        MATCH_TYPE_NEARBY = new MatchType("MATCH_TYPE_NEARBY", 2, 2);
        MATCH_TYPE_VOICE = new MatchType("MATCH_TYPE_VOICE", 3, 3);
        MATCH_TYPE_DRIFT = new MatchType("MATCH_TYPE_DRIFT", 4, 4);
        MATCH_RECOMMEND = new MatchType("MATCH_RECOMMEND", 5, 5);
        MATCH_TYPE_MASK = new MatchType("MATCH_TYPE_MASK", 6, 6);
        $VALUES = $values();
    }

    private MatchType(String r1, int r2, int r3) {
        super(r1, r2);
        this.type = r3;
    }

    public static MatchType valueOf(String r1) {
        return (MatchType) Enum.valueOf(MatchType.class, r1);
    }

    public static MatchType[] values() {
        return (MatchType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
