package com.opensource.svgaplayer;

/* JADX INFO: loaded from: classes4.dex */
public final enum DownSampleStrategy extends Enum<DownSampleStrategy> {
    private static final /* synthetic */ DownSampleStrategy[] $VALUES = null;
    public static final DownSampleStrategy BALANCED = null;
    public static final DownSampleStrategy MEMORY = null;
    public static final DownSampleStrategy QUALITY = null;

    private static final /* synthetic */ DownSampleStrategy[] $values() {
        return new DownSampleStrategy[]{MEMORY, BALANCED, QUALITY};
    }

    static {
        MEMORY = new DownSampleStrategy("MEMORY", 0);
        BALANCED = new DownSampleStrategy("BALANCED", 1);
        QUALITY = new DownSampleStrategy("QUALITY", 2);
        $VALUES = $values();
    }

    private DownSampleStrategy(String r1, int r2) {
        super(r1, r2);
    }

    public static DownSampleStrategy valueOf(String r1) {
        return (DownSampleStrategy) Enum.valueOf(DownSampleStrategy.class, r1);
    }

    public static DownSampleStrategy[] values() {
        return (DownSampleStrategy[]) $VALUES.clone();
    }
}
