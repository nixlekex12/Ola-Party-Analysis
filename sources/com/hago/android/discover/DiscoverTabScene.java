package com.hago.android.discover;

/* JADX INFO: loaded from: classes3.dex */
public final enum DiscoverTabScene extends Enum<DiscoverTabScene> {
    private static final /* synthetic */ DiscoverTabScene[] $VALUES = null;
    public static final DiscoverTabScene HOME_DISCOVER_TAB = null;
    public static final DiscoverTabScene MASTER_SQUARE = null;

    private static final /* synthetic */ DiscoverTabScene[] $values() {
        return new DiscoverTabScene[]{HOME_DISCOVER_TAB, MASTER_SQUARE};
    }

    static {
        HOME_DISCOVER_TAB = new DiscoverTabScene("HOME_DISCOVER_TAB", 0);
        MASTER_SQUARE = new DiscoverTabScene("MASTER_SQUARE", 1);
        $VALUES = $values();
    }

    private DiscoverTabScene(String r1, int r2) {
        super(r1, r2);
    }

    public static DiscoverTabScene valueOf(String r1) {
        return (DiscoverTabScene) Enum.valueOf(DiscoverTabScene.class, r1);
    }

    public static DiscoverTabScene[] values() {
        return (DiscoverTabScene[]) $VALUES.clone();
    }
}
