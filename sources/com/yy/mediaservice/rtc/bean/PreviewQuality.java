package com.yy.mediaservice.rtc.bean;

/* JADX INFO: loaded from: classes10.dex */
public final enum PreviewQuality extends Enum<PreviewQuality> {
    private static final /* synthetic */ PreviewQuality[] $VALUES = null;
    public static final PreviewQuality EXTRA_HIGH = null;
    public static final PreviewQuality EXTREMELY_LOW = null;
    public static final PreviewQuality HIGH = null;
    public static final PreviewQuality KTV = null;
    public static final PreviewQuality LOW = null;
    public static final PreviewQuality NORMAL = null;

    private static final /* synthetic */ PreviewQuality[] $values() {
        return new PreviewQuality[]{EXTREMELY_LOW, LOW, NORMAL, HIGH, EXTRA_HIGH, KTV};
    }

    static {
        EXTREMELY_LOW = new PreviewQuality("EXTREMELY_LOW", 0);
        LOW = new PreviewQuality("LOW", 1);
        NORMAL = new PreviewQuality("NORMAL", 2);
        HIGH = new PreviewQuality("HIGH", 3);
        EXTRA_HIGH = new PreviewQuality("EXTRA_HIGH", 4);
        KTV = new PreviewQuality("KTV", 5);
        $VALUES = $values();
    }

    private PreviewQuality(String r1, int r2) {
        super(r1, r2);
    }

    public static PreviewQuality valueOf(String r1) {
        return (PreviewQuality) Enum.valueOf(PreviewQuality.class, r1);
    }

    public static PreviewQuality[] values() {
        return (PreviewQuality[]) $VALUES.clone();
    }
}
