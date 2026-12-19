package com.yy.mediaservice.rtc.bean;

/* JADX INFO: loaded from: classes10.dex */
public final enum PreviewMode extends Enum<PreviewMode> {
    private static final /* synthetic */ PreviewMode[] $VALUES = null;
    public static final PreviewMode CONNECT = null;
    public static final PreviewMode MULTI_CONNECT = null;
    public static final PreviewMode NORMAL = null;

    private static final /* synthetic */ PreviewMode[] $values() {
        return new PreviewMode[]{NORMAL, CONNECT, MULTI_CONNECT};
    }

    static {
        NORMAL = new PreviewMode("NORMAL", 0);
        CONNECT = new PreviewMode("CONNECT", 1);
        MULTI_CONNECT = new PreviewMode("MULTI_CONNECT", 2);
        $VALUES = $values();
    }

    private PreviewMode(String r1, int r2) {
        super(r1, r2);
    }

    public static PreviewMode valueOf(String r1) {
        return (PreviewMode) Enum.valueOf(PreviewMode.class, r1);
    }

    public static PreviewMode[] values() {
        return (PreviewMode[]) $VALUES.clone();
    }
}
