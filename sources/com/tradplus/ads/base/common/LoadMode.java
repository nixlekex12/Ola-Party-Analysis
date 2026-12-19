package com.tradplus.ads.base.common;

/* JADX INFO: loaded from: classes4.dex */
public final enum LoadMode extends Enum<LoadMode> {
    private static final /* synthetic */ LoadMode[] $VALUES = null;
    public static final LoadMode ECPM = null;
    public static final LoadMode SPEED = null;

    private static /* synthetic */ LoadMode[] $values() {
        return new LoadMode[]{ECPM, SPEED};
    }

    static {
        ECPM = new LoadMode("ECPM", 0);
        SPEED = new LoadMode("SPEED", 1);
        $VALUES = $values();
    }

    private LoadMode(String r1, int r2) {
        super(r1, r2);
    }

    public static LoadMode valueOf(String r1) {
        return (LoadMode) Enum.valueOf(LoadMode.class, r1);
    }

    public static LoadMode[] values() {
        return (LoadMode[]) $VALUES.clone();
    }
}
