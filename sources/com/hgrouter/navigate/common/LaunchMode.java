package com.hgrouter.navigate.common;

/* JADX INFO: loaded from: classes3.dex */
public final enum LaunchMode extends Enum<LaunchMode> {
    private static final /* synthetic */ LaunchMode[] $VALUES = null;
    public static final LaunchMode SingleTask = null;
    public static final LaunchMode SingleTop = null;
    public static final LaunchMode Specific = null;
    public static final LaunchMode Standard = null;

    private static final /* synthetic */ LaunchMode[] $values() {
        return new LaunchMode[]{Standard, SingleTop, SingleTask, Specific};
    }

    static {
        Standard = new LaunchMode("Standard", 0);
        SingleTop = new LaunchMode("SingleTop", 1);
        SingleTask = new LaunchMode("SingleTask", 2);
        Specific = new LaunchMode("Specific", 3);
        $VALUES = $values();
    }

    private LaunchMode(String r1, int r2) {
        super(r1, r2);
    }

    public static LaunchMode valueOf(String r1) {
        return (LaunchMode) Enum.valueOf(LaunchMode.class, r1);
    }

    public static LaunchMode[] values() {
        return (LaunchMode[]) $VALUES.clone();
    }
}
