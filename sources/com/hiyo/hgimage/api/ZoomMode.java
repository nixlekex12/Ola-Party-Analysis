package com.hiyo.hgimage.api;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final enum ZoomMode extends Enum<ZoomMode> {
    private static final /* synthetic */ ZoomMode[] $VALUES = null;
    public static final ZoomMode FILL = null;
    public static final ZoomMode FIXED = null;
    public static final ZoomMode LIFT = null;
    public static final ZoomMode NONE = null;

    @NotNull
    private String ossParams;

    private static final /* synthetic */ ZoomMode[] $values() {
        return new ZoomMode[]{LIFT, FILL, FIXED, NONE};
    }

    static {
        LIFT = new ZoomMode("LIFT", 0, ",m_lfit");
        FILL = new ZoomMode("FILL", 1, ",m_fill");
        FIXED = new ZoomMode("FIXED", 2, ",m_fixed");
        NONE = new ZoomMode("NONE", 3, "");
        $VALUES = $values();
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

    @NotNull
    public final String getOssParams() {
        return this.ossParams;
    }

    public final void setOssParams(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.ossParams = r2;
    }
}
