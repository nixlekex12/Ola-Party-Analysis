package com.iab.omid.library.bytedance2.adsession.media;

/* JADX INFO: loaded from: classes4.dex */
public final enum Position extends Enum<Position> {
    private static final /* synthetic */ Position[] $VALUES = null;
    public static final Position MIDROLL = null;
    public static final Position POSTROLL = null;
    public static final Position PREROLL = null;
    public static final Position STANDALONE = null;
    private final String position;

    static {
        Position r0 = new Position("PREROLL", 0, "preroll");
        PREROLL = r0;
        Position r1 = new Position("MIDROLL", 1, "midroll");
        MIDROLL = r1;
        Position r3 = new Position("POSTROLL", 2, "postroll");
        POSTROLL = r3;
        Position r5 = new Position("STANDALONE", 3, "standalone");
        STANDALONE = r5;
        $VALUES = new Position[]{r0, r1, r3, r5};
    }

    private Position(String r1, int r2, String r3) {
        super(r1, r2);
        this.position = r3;
    }

    public static Position valueOf(String r1) {
        return (Position) Enum.valueOf(Position.class, r1);
    }

    public static Position[] values() {
        return (Position[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.position;
    }
}
