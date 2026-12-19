package com.yy.hiyo.bbs.base.bean;

/* JADX INFO: loaded from: classes6.dex */
public final enum DiscoverUserSource extends Enum<DiscoverUserSource> {
    private static final /* synthetic */ DiscoverUserSource[] $VALUES = null;
    public static final DiscoverUserSource FOLLOW = null;
    public static final DiscoverUserSource SQUARE = null;

    private static final /* synthetic */ DiscoverUserSource[] $values() {
        return new DiscoverUserSource[]{SQUARE, FOLLOW};
    }

    static {
        SQUARE = new DiscoverUserSource("SQUARE", 0);
        FOLLOW = new DiscoverUserSource("FOLLOW", 1);
        $VALUES = $values();
    }

    private DiscoverUserSource(String r1, int r2) {
        super(r1, r2);
    }

    public static DiscoverUserSource valueOf(String r1) {
        return (DiscoverUserSource) Enum.valueOf(DiscoverUserSource.class, r1);
    }

    public static DiscoverUserSource[] values() {
        return (DiscoverUserSource[]) $VALUES.clone();
    }
}
