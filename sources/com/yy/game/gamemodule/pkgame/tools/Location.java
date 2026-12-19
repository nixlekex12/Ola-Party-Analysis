package com.yy.game.gamemodule.pkgame.tools;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class Location {

    @NotNull
    private final j alignX$delegate;

    @NotNull
    private final j alignY$delegate;

    @SerializedName("center_x")
    private int centerX;

    @SerializedName("center_y")
    private int centerY;

    @SerializedName("content_ratio")
    private float contentRatio;

    @SerializedName("height")
    private int height;

    @SerializedName("horizon_bar_ratio")
    private float horizonBarRatio;

    @SerializedName("is_need_rtl")
    private boolean needsRTL;

    @SerializedName("width")
    private int width;

    @SerializedName("x_align")
    @NotNull
    private String xAlign;

    @SerializedName("x_offset")
    private int xOffset;

    @SerializedName("y_align")
    @NotNull
    private String yAlign;

    @SerializedName("y_offset")
    private int yOffset;

    public Location() {
        this(0, 0, 0, 0, 0.0f, null, 0, null, 0, 0.0f, false, 2047, null);
    }

    public Location(int r2, int r3, int r4, int r5, float r6, @NotNull String r7, int r8, @NotNull String r9, int r10, float r11, boolean r12) {
        Intrinsics.checkNotNullParameter(r7, "yAlign");
        Intrinsics.checkNotNullParameter(r9, "xAlign");
        this.centerX = r2;
        this.centerY = r3;
        this.width = r4;
        this.height = r5;
        this.contentRatio = r6;
        this.yAlign = r7;
        this.yOffset = r8;
        this.xAlign = r9;
        this.xOffset = r10;
        this.horizonBarRatio = r11;
        this.needsRTL = r12;
        this.alignY$delegate = k.b(new Location$alignY$2(this));
        this.alignX$delegate = k.b(new Location$alignX$2(this));
    }

    public /* synthetic */ Location(int r13, int r14, int r15, int r16, float r17, String r18, int r19, String r20, int r21, float r22, boolean r23, int r24, DefaultConstructorMarker r25) {
        boolean r2 = false;
        if ((r24 & 1) == 0) goto L5;
        int r1 = 0;
    L7:
        if ((r24 & 2) == 0) goto L9;
        int r3 = 0;
    L11:
        if ((r24 & 4) == 0) goto L13;
        int r4 = 0;
    L15:
        if ((r24 & 8) == 0) goto L17;
        int r5 = 0;
    L19:
        if ((r24 & 16) == 0) goto L21;
        float r6 = 0.0f;
    L22:
        String r8 = "";
        if ((r24 & 32) == 0) goto L25;
        String r7 = "";
    L27:
        if ((r24 & 64) == 0) goto L29;
        int r9 = 0;
    L31:
        if ((r24 & TJ.FLAG_FORCESSE3) != 0) goto L35;
        r8 = r20;
    L35:
        if ((r24 & 256) == 0) goto L37;
        int r10 = 0;
    L39:
        if ((r24 & 512) == 0) goto L41;
        float r11 = 1.0f;
    L43:
        if ((r24 & Segment.SHARE_MINIMUM) != 0) goto L46;
        r2 = r23;
    L46:
        this(r1, r3, r4, r5, r6, r7, r9, r8, r10, r11, r2);
        return;
    L41:
        r11 = r22;
        goto L43
    L37:
        r10 = r21;
        goto L39
    L29:
        r9 = r19;
        goto L31
    L25:
        r7 = r18;
        goto L27
    L21:
        r6 = r17;
        goto L22
    L17:
        r5 = r16;
        goto L19
    L13:
        r4 = r15;
        goto L15
    L9:
        r3 = r14;
        goto L11
    L5:
        r1 = r13;
        goto L7
    }

    public static /* synthetic */ Location copy$default(Location r12, int r13, int r14, int r15, int r16, float r17, String r18, int r19, String r20, int r21, float r22, boolean r23, int r24, Object r25) {
        if ((r24 & 1) == 0) goto L5;
        int r2 = r12.centerX;
    L7:
        if ((r24 & 2) == 0) goto L9;
        int r3 = r12.centerY;
    L11:
        if ((r24 & 4) == 0) goto L13;
        int r4 = r12.width;
    L15:
        if ((r24 & 8) == 0) goto L17;
        int r5 = r12.height;
    L19:
        if ((r24 & 16) == 0) goto L21;
        float r6 = r12.contentRatio;
    L23:
        if ((r24 & 32) == 0) goto L25;
        String r7 = r12.yAlign;
    L27:
        if ((r24 & 64) == 0) goto L29;
        int r8 = r12.yOffset;
    L31:
        if ((r24 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        String r9 = r12.xAlign;
    L35:
        if ((r24 & 256) == 0) goto L37;
        int r10 = r12.xOffset;
    L39:
        if ((r24 & 512) == 0) goto L41;
        float r11 = r12.horizonBarRatio;
    L43:
        if ((r24 & Segment.SHARE_MINIMUM) == 0) goto L45;
        boolean r1 = r12.needsRTL;
    L47:
        return r12.copy(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r1);
    L45:
        r1 = r23;
        goto L47
    L41:
        r11 = r22;
        goto L43
    L37:
        r10 = r21;
        goto L39
    L33:
        r9 = r20;
        goto L35
    L29:
        r8 = r19;
        goto L31
    L25:
        r7 = r18;
        goto L27
    L21:
        r6 = r17;
        goto L23
    L17:
        r5 = r16;
        goto L19
    L13:
        r4 = r15;
        goto L15
    L9:
        r3 = r14;
        goto L11
    L5:
        r2 = r13;
        goto L7
    }

    public final int component1() {
        return this.centerX;
    }

    public final float component10() {
        return this.horizonBarRatio;
    }

    public final boolean component11() {
        return this.needsRTL;
    }

    public final int component2() {
        return this.centerY;
    }

    public final int component3() {
        return this.width;
    }

    public final int component4() {
        return this.height;
    }

    public final float component5() {
        return this.contentRatio;
    }

    @NotNull
    public final String component6() {
        return this.yAlign;
    }

    public final int component7() {
        return this.yOffset;
    }

    @NotNull
    public final String component8() {
        return this.xAlign;
    }

    public final int component9() {
        return this.xOffset;
    }

    @NotNull
    public final Location copy(int r14, int r15, int r16, int r17, float r18, @NotNull String r19, int r20, @NotNull String r21, int r22, float r23, boolean r24) {
        Intrinsics.checkNotNullParameter(r19, "yAlign");
        Intrinsics.checkNotNullParameter(r21, "xAlign");
        return new Location(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Location) == true) goto L8;
        return false;
    L8:
        Location r6 = (Location) r5;
        if (this.centerX == r6.centerX) goto L12;
        return false;
    L12:
        if (this.centerY == r6.centerY) goto L15;
        return false;
    L15:
        if (this.width == r6.width) goto L18;
        return false;
    L18:
        if (this.height == r6.height) goto L21;
        return false;
    L21:
        if (Float.compare(this.contentRatio, r6.contentRatio) == 0) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.yAlign, r6.yAlign) == true) goto L27;
        return false;
    L27:
        if (this.yOffset == r6.yOffset) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.xAlign, r6.xAlign) == true) goto L33;
        return false;
    L33:
        if (this.xOffset == r6.xOffset) goto L36;
        return false;
    L36:
        if (Float.compare(this.horizonBarRatio, r6.horizonBarRatio) == 0) goto L39;
        return false;
    L39:
        if (this.needsRTL == r6.needsRTL) goto L41;
        return false;
    L41:
        return true;
    }

    @NotNull
    public final AvatarAlign getAlignX() {
        return (AvatarAlign) this.alignX$delegate.getValue();
    }

    @NotNull
    public final AvatarAlign getAlignY() {
        return (AvatarAlign) this.alignY$delegate.getValue();
    }

    public final int getCenterX() {
        return this.centerX;
    }

    public final int getCenterY() {
        return this.centerY;
    }

    public final float getContentRatio() {
        return this.contentRatio;
    }

    public final int getHeight() {
        return this.height;
    }

    public final float getHorizonBarRatio() {
        return this.horizonBarRatio;
    }

    public final boolean getNeedsRTL() {
        return this.needsRTL;
    }

    public final int getWidth() {
        return this.width;
    }

    @NotNull
    public final String getXAlign() {
        return this.xAlign;
    }

    public final int getXOffset() {
        return this.xOffset;
    }

    @NotNull
    public final String getYAlign() {
        return this.yAlign;
    }

    public final int getYOffset() {
        return this.yOffset;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    public int hashCode() {
        int r0 = ((((((((((((((((((this.centerX * 31) + this.centerY) * 31) + this.width) * 31) + this.height) * 31) + Float.floatToIntBits(this.contentRatio)) * 31) + this.yAlign.hashCode()) * 31) + this.yOffset) * 31) + this.xAlign.hashCode()) * 31) + this.xOffset) * 31) + Float.floatToIntBits(this.horizonBarRatio)) * 31;
        boolean r1 = this.needsRTL;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return r0 + r2;
    }

    public final void setCenterX(int r1) {
        this.centerX = r1;
    }

    public final void setCenterY(int r1) {
        this.centerY = r1;
    }

    public final void setContentRatio(float r1) {
        this.contentRatio = r1;
    }

    public final void setHeight(int r1) {
        this.height = r1;
    }

    public final void setHorizonBarRatio(float r1) {
        this.horizonBarRatio = r1;
    }

    public final void setNeedsRTL(boolean r1) {
        this.needsRTL = r1;
    }

    public final void setWidth(int r1) {
        this.width = r1;
    }

    public final void setXAlign(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.xAlign = r2;
    }

    public final void setXOffset(int r1) {
        this.xOffset = r1;
    }

    public final void setYAlign(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.yAlign = r2;
    }

    public final void setYOffset(int r1) {
        this.yOffset = r1;
    }

    @NotNull
    public String toString() {
        return "Location(centerX=" + this.centerX + ", centerY=" + this.centerY + ", width=" + this.width + ", height=" + this.height + ", contentRatio=" + this.contentRatio + ", yAlign=" + this.yAlign + ", yOffset=" + this.yOffset + ", xAlign=" + this.xAlign + ", xOffset=" + this.xOffset + ", horizonBarRatio=" + this.horizonBarRatio + ", needsRTL=" + this.needsRTL + ')';
    }
}
