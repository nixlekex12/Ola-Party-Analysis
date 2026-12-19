package com.yy.videoplayer;

/* JADX INFO: loaded from: classes10.dex */
public final enum Constant$EncoderFilterType extends Enum<Constant$EncoderFilterType> {
    private static final /* synthetic */ Constant$EncoderFilterType[] $VALUES = null;
    public static final Constant$EncoderFilterType ENCODER_FILTER_UNKNONWN = null;
    public static final Constant$EncoderFilterType ENCODER_HARDWARE_H264 = null;
    public static final Constant$EncoderFilterType ENCODER_SOFTWARE_H264 = null;

    static {
        Constant$EncoderFilterType r0 = new Constant$EncoderFilterType("ENCODER_FILTER_UNKNONWN", 0);
        ENCODER_FILTER_UNKNONWN = r0;
        Constant$EncoderFilterType r1 = new Constant$EncoderFilterType("ENCODER_HARDWARE_H264", 1);
        ENCODER_HARDWARE_H264 = r1;
        Constant$EncoderFilterType r3 = new Constant$EncoderFilterType("ENCODER_SOFTWARE_H264", 2);
        ENCODER_SOFTWARE_H264 = r3;
        $VALUES = new Constant$EncoderFilterType[]{r0, r1, r3};
    }

    private Constant$EncoderFilterType(String r1, int r2) {
        super(r1, r2);
    }

    public static Constant$EncoderFilterType valueOf(String r1) {
        return (Constant$EncoderFilterType) Enum.valueOf(Constant$EncoderFilterType.class, r1);
    }

    public static Constant$EncoderFilterType[] values() {
        return (Constant$EncoderFilterType[]) $VALUES.clone();
    }
}
