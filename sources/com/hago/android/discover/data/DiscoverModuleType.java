package com.hago.android.discover.data;

/* JADX INFO: loaded from: classes3.dex */
public final enum DiscoverModuleType extends Enum<DiscoverModuleType> {
    private static final /* synthetic */ DiscoverModuleType[] $VALUES = null;
    public static final DiscoverModuleType ACTIVITY = null;
    public static final DiscoverModuleType GAME = null;
    public static final DiscoverModuleType KTV = null;
    public static final DiscoverModuleType NONE = null;
    public static final DiscoverModuleType PARTY = null;

    private static final /* synthetic */ DiscoverModuleType[] $values() {
        return new DiscoverModuleType[]{NONE, GAME, PARTY, KTV, ACTIVITY};
    }

    static {
        NONE = new DiscoverModuleType("NONE", 0);
        GAME = new DiscoverModuleType("GAME", 1);
        PARTY = new DiscoverModuleType("PARTY", 2);
        KTV = new DiscoverModuleType("KTV", 3);
        ACTIVITY = new DiscoverModuleType("ACTIVITY", 4);
        $VALUES = $values();
    }

    private DiscoverModuleType(String r1, int r2) {
        super(r1, r2);
    }

    public static DiscoverModuleType valueOf(String r1) {
        return (DiscoverModuleType) Enum.valueOf(DiscoverModuleType.class, r1);
    }

    public static DiscoverModuleType[] values() {
        return (DiscoverModuleType[]) $VALUES.clone();
    }
}
