package com.yy.base.imageloader;

/* JADX INFO: loaded from: classes5.dex */
public final enum ZoomMode extends Enum<ZoomMode> {
    private static final /* synthetic */ ZoomMode[] $VALUES = null;
    public static final ZoomMode FILL = null;
    public static final ZoomMode FIXED = null;
    public static final ZoomMode LIFT = null;
    public static final ZoomMode NONE = null;
    public String ossParams;

    static {
        ZoomMode r0 = new ZoomMode("LIFT", 0, ",m_lfit");
        LIFT = r0;
        ZoomMode r1 = new ZoomMode("FILL", 1, ",m_fill");
        FILL = r1;
        ZoomMode r3 = new ZoomMode("FIXED", 2, ",m_fixed");
        FIXED = r3;
        ZoomMode r5 = new ZoomMode("NONE", 3, "");
        NONE = r5;
        $VALUES = new ZoomMode[]{r0, r1, r3, r5};
    }

    private ZoomMode(String r1, int r2, String r3) {
        super(r1, r2);
        this.ossParams = r3;
    }

    public static ZoomMode valueOf(String r1) {
        return (ZoomMode) Enum.valueOf(ZoomMode.class, r1);
    }

    public static ZoomMode[] values() {
        return (ZoomMode[]) $VALUES.clone();
    }
}
