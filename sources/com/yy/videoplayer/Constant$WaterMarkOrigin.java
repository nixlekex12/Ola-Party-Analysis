package com.yy.videoplayer;

/* JADX INFO: loaded from: classes10.dex */
public final enum Constant$WaterMarkOrigin extends Enum<Constant$WaterMarkOrigin> {
    private static final /* synthetic */ Constant$WaterMarkOrigin[] $VALUES = null;
    public static final Constant$WaterMarkOrigin LeftBottom = null;
    public static final Constant$WaterMarkOrigin LeftTop = null;
    public static final Constant$WaterMarkOrigin RightBottom = null;
    public static final Constant$WaterMarkOrigin RightTop = null;

    static {
        Constant$WaterMarkOrigin r0 = new Constant$WaterMarkOrigin("LeftTop", 0);
        LeftTop = r0;
        Constant$WaterMarkOrigin r1 = new Constant$WaterMarkOrigin("LeftBottom", 1);
        LeftBottom = r1;
        Constant$WaterMarkOrigin r3 = new Constant$WaterMarkOrigin("RightTop", 2);
        RightTop = r3;
        Constant$WaterMarkOrigin r5 = new Constant$WaterMarkOrigin("RightBottom", 3);
        RightBottom = r5;
        $VALUES = new Constant$WaterMarkOrigin[]{r0, r1, r3, r5};
    }

    private Constant$WaterMarkOrigin(String r1, int r2) {
        super(r1, r2);
    }

    public static Constant$WaterMarkOrigin valueOf(String r1) {
        return (Constant$WaterMarkOrigin) Enum.valueOf(Constant$WaterMarkOrigin.class, r1);
    }

    public static Constant$WaterMarkOrigin[] values() {
        return (Constant$WaterMarkOrigin[]) $VALUES.clone();
    }
}
