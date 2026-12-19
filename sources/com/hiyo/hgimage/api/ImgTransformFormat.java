package com.hiyo.hgimage.api;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final enum ImgTransformFormat extends Enum<ImgTransformFormat> {
    private static final /* synthetic */ ImgTransformFormat[] $VALUES = null;
    public static final ImgTransformFormat HEIF = null;
    public static final ImgTransformFormat NONE = null;
    public static final ImgTransformFormat ORIGIN = null;
    public static final ImgTransformFormat RESIZE_ONLY = null;
    public static final ImgTransformFormat WEBP = null;

    @NotNull
    private final String desc;

    private static final /* synthetic */ ImgTransformFormat[] $values() {
        return new ImgTransformFormat[]{NONE, ORIGIN, WEBP, HEIF, RESIZE_ONLY};
    }

    static {
        NONE = new ImgTransformFormat("NONE", 0, "none");
        ORIGIN = new ImgTransformFormat("ORIGIN", 1, "origin");
        WEBP = new ImgTransformFormat("WEBP", 2, "webp");
        HEIF = new ImgTransformFormat("HEIF", 3, "heif");
        RESIZE_ONLY = new ImgTransformFormat("RESIZE_ONLY", 4, "resize-only");
        $VALUES = $values();
    }

    private ImgTransformFormat(String r1, int r2, String r3) {
        super(r1, r2);
        this.desc = r3;
    }

    public static ImgTransformFormat valueOf(String r1) {
        return (ImgTransformFormat) Enum.valueOf(ImgTransformFormat.class, r1);
    }

    public static ImgTransformFormat[] values() {
        return (ImgTransformFormat[]) $VALUES.clone();
    }

    @NotNull
    public final String getDesc() {
        return this.desc;
    }
}
