package com.yy.videoplayer;

/* JADX INFO: loaded from: classes10.dex */
public final enum Constant$OrientationType extends Enum<Constant$OrientationType> {
    private static final /* synthetic */ Constant$OrientationType[] $VALUES = null;
    public static final Constant$OrientationType Auto = null;
    public static final Constant$OrientationType Forace = null;
    public static final Constant$OrientationType Normal = null;

    static {
        Constant$OrientationType r0 = new Constant$OrientationType("Normal", 0);
        Normal = r0;
        Constant$OrientationType r1 = new Constant$OrientationType("Auto", 1);
        Auto = r1;
        Constant$OrientationType r3 = new Constant$OrientationType("Forace", 2);
        Forace = r3;
        $VALUES = new Constant$OrientationType[]{r0, r1, r3};
    }

    private Constant$OrientationType(String r1, int r2) {
        super(r1, r2);
    }

    public static Constant$OrientationType valueOf(String r1) {
        return (Constant$OrientationType) Enum.valueOf(Constant$OrientationType.class, r1);
    }

    public static Constant$OrientationType[] values() {
        return (Constant$OrientationType[]) $VALUES.clone();
    }
}
