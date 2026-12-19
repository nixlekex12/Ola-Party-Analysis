package com.yy.webservice.webwindow;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public final class WebDialogStyleParam {
    private final boolean closeByBack;
    private final boolean closeByOutside;
    private final boolean hideAnimate;
    private final int radius;
    private final boolean showAnimate;

    @NotNull
    private final Style style;
    private final int webViewBackground;
    private final float wiHeRatio;
    private final float widthPercent;

    public static final enum Style extends Enum<Style> {
        private static final /* synthetic */ Style[] $VALUES = null;
        public static final Style BOTTOM = null;
        public static final Style CENTER = null;

        @NotNull
        public static final Companion Companion = null;
        private final int value;

        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker r1) {
                this();
            }

            @JvmStatic
            @NotNull
            public final Style from(int r3) {
                Style r0 = Style.BOTTOM;
                if (r3 != r0.getValue()) goto L6;
                return r0;
            L6:
                return Style.CENTER;
            }
        }

        private static final /* synthetic */ Style[] $values() {
            return new Style[]{CENTER, BOTTOM};
        }

        static {
            CENTER = new Style("CENTER", 0, 0);
            BOTTOM = new Style("BOTTOM", 1, 1);
            $VALUES = $values();
            Companion = new Companion(null);
        }

        private Style(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        @JvmStatic
        @NotNull
        public static final Style from(int r1) {
            return Companion.from(r1);
        }

        public static Style valueOf(String r1) {
            return (Style) Enum.valueOf(Style.class, r1);
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    public WebDialogStyleParam(@NotNull Style r2, int r3, float r4, float r5, int r6, boolean r7, boolean r8, boolean r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r2, "style");
        this.style = r2;
        this.radius = r3;
        this.widthPercent = r4;
        this.wiHeRatio = r5;
        this.webViewBackground = r6;
        this.showAnimate = r7;
        this.hideAnimate = r8;
        this.closeByBack = r9;
        this.closeByOutside = r10;
    }

    public /* synthetic */ WebDialogStyleParam(Style r13, int r14, float r15, float r16, int r17, boolean r18, boolean r19, boolean r20, boolean r21, int r22, DefaultConstructorMarker r23) {
        if ((r22 & 16) == 0) goto L5;
        int r7 = -1;
    L7:
        if ((r22 & TJ.FLAG_FORCESSE3) == 0) goto L9;
        boolean r10 = true;
    L11:
        if ((r22 & 256) == 0) goto L13;
        boolean r11 = true;
    L14:
        this(r13, r14, r15, r16, r7, r18, r19, r10, r11);
        return;
    L13:
        r11 = r21;
        goto L14
    L9:
        r10 = r20;
        goto L11
    L5:
        r7 = r17;
        goto L7
    }

    public final boolean getCloseByBack() {
        return this.closeByBack;
    }

    public final boolean getCloseByOutside() {
        return this.closeByOutside;
    }

    public final boolean getHideAnimate() {
        return this.hideAnimate;
    }

    public final int getRadius() {
        return this.radius;
    }

    public final boolean getShowAnimate() {
        return this.showAnimate;
    }

    @NotNull
    public final Style getStyle() {
        return this.style;
    }

    public final int getWebViewBackground() {
        return this.webViewBackground;
    }

    public final float getWiHeRatio() {
        return this.wiHeRatio;
    }

    public final float getWidthPercent() {
        return this.widthPercent;
    }
}
