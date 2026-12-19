package com.yy.videoplayer;

/* JADX INFO: loaded from: classes10.dex */
public final enum Constant$ScaleMode extends Enum<Constant$ScaleMode> {
    private static final /* synthetic */ Constant$ScaleMode[] $VALUES = null;
    public static final Constant$ScaleMode AspectFill = null;
    public static final Constant$ScaleMode AspectFit = null;
    public static final Constant$ScaleMode ScacleToFill = null;

    static {
        Constant$ScaleMode r0 = new Constant$ScaleMode("AspectFill", 0);
        AspectFill = r0;
        Constant$ScaleMode r1 = new Constant$ScaleMode("AspectFit", 1);
        AspectFit = r1;
        Constant$ScaleMode r3 = new Constant$ScaleMode("ScacleToFill", 2);
        ScacleToFill = r3;
        $VALUES = new Constant$ScaleMode[]{r0, r1, r3};
    }

    private Constant$ScaleMode(String r1, int r2) {
        super(r1, r2);
    }

    public static Constant$ScaleMode valueOf(String r1) {
        return (Constant$ScaleMode) Enum.valueOf(Constant$ScaleMode.class, r1);
    }

    public static Constant$ScaleMode[] values() {
        return (Constant$ScaleMode[]) $VALUES.clone();
    }
}
