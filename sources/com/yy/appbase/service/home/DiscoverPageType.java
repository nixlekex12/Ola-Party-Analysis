package com.yy.appbase.service.home;

/* JADX INFO: loaded from: classes5.dex */
public final enum DiscoverPageType extends Enum<DiscoverPageType> {
    private static final /* synthetic */ DiscoverPageType[] $VALUES = null;
    public static final DiscoverPageType FOLLOW = null;
    public static final DiscoverPageType PEOPLE = null;
    public static final DiscoverPageType SQUARE = null;

    private static final /* synthetic */ DiscoverPageType[] $values() {
        return new DiscoverPageType[]{FOLLOW, SQUARE, PEOPLE};
    }

    static {
        FOLLOW = new DiscoverPageType("FOLLOW", 0);
        SQUARE = new DiscoverPageType("SQUARE", 1);
        PEOPLE = new DiscoverPageType("PEOPLE", 2);
        $VALUES = $values();
    }

    private DiscoverPageType(String r1, int r2) {
        super(r1, r2);
    }

    public static DiscoverPageType valueOf(String r1) {
        return (DiscoverPageType) Enum.valueOf(DiscoverPageType.class, r1);
    }

    public static DiscoverPageType[] values() {
        return (DiscoverPageType[]) $VALUES.clone();
    }
}
