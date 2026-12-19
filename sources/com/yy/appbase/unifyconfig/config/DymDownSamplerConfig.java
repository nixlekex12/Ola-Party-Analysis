package com.yy.appbase.unifyconfig.config;

import com.opensource.svgaplayer.DownSampleStrategy;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class DymDownSamplerConfig {
    private final boolean enabled;
    private final boolean forceSampleToHalf;
    private final int ignoreHeightThreshold;
    private final int ignoreWidthThreshold;
    private final int maxSampleSize;
    private final int sampleMode;
    private final float similarThreshold;

    public DymDownSamplerConfig() {
        this(false, false, 0, 0, 0.0f, 0, 0, 127, null);
    }

    public DymDownSamplerConfig(boolean r1, boolean r2, int r3, int r4, float r5, int r6, int r7) {
        this.enabled = r1;
        this.forceSampleToHalf = r2;
        this.maxSampleSize = r3;
        this.sampleMode = r4;
        this.similarThreshold = r5;
        this.ignoreWidthThreshold = r6;
        this.ignoreHeightThreshold = r7;
    }

    public /* synthetic */ DymDownSamplerConfig(boolean r6, boolean r7, int r8, int r9, float r10, int r11, int r12, int r13, DefaultConstructorMarker r14) {
        int r0 = 0;
        if ((r13 & 1) == 0) goto L5;
        boolean r15 = false;
    L7:
        if ((r13 & 2) == 0) goto L9;
        r7 = com.yy.base.g.c();
    L9:
        boolean r1 = r7;
        if ((r13 & 4) == 0) goto L12;
        int r2 = 4;
    L14:
        if ((r13 & 8) != 0) goto L18;
        r0 = r9;
    L18:
        if ((r13 & 16) == 0) goto L20;
        float r3 = 0.1f;
    L22:
        if ((r13 & 32) == 0) goto L24;
        int r4 = 100;
    L26:
        if ((r13 & 64) == 0) goto L28;
        int r16 = 100;
    L29:
        this(r15, r1, r2, r0, r3, r4, r16);
        return;
    L28:
        r16 = r12;
        goto L29
    L24:
        r4 = r11;
        goto L26
    L20:
        r3 = r10;
        goto L22
    L12:
        r2 = r8;
        goto L14
    L5:
        r15 = r6;
        goto L7
    }

    public static /* synthetic */ DymDownSamplerConfig copy$default(DymDownSamplerConfig r5, boolean r6, boolean r7, int r8, int r9, float r10, int r11, int r12, int r13, Object r14) {
        if ((r13 & 1) == 0) goto L6;
        r6 = r5.enabled;
    L6:
        if ((r13 & 2) == 0) goto L8;
        r7 = r5.forceSampleToHalf;
    L8:
        boolean r15 = r7;
        if ((r13 & 4) == 0) goto L11;
        r8 = r5.maxSampleSize;
    L11:
        int r0 = r8;
        if ((r13 & 8) == 0) goto L14;
        r9 = r5.sampleMode;
    L14:
        int r1 = r9;
        if ((r13 & 16) == 0) goto L17;
        r10 = r5.similarThreshold;
    L17:
        float r2 = r10;
        if ((r13 & 32) == 0) goto L20;
        r11 = r5.ignoreWidthThreshold;
    L20:
        int r3 = r11;
        if ((r13 & 64) == 0) goto L23;
        r12 = r5.ignoreHeightThreshold;
    L23:
        boolean r16 = r6;
        return r5.copy(r16, r15, r0, r1, r2, r3, r12);
    }

    public final boolean component1() {
        return this.enabled;
    }

    public final boolean component2() {
        return this.forceSampleToHalf;
    }

    public final int component3() {
        return this.maxSampleSize;
    }

    public final int component4() {
        return this.sampleMode;
    }

    public final float component5() {
        return this.similarThreshold;
    }

    public final int component6() {
        return this.ignoreWidthThreshold;
    }

    public final int component7() {
        return this.ignoreHeightThreshold;
    }

    @NotNull
    public final DymDownSamplerConfig copy(boolean r10, boolean r11, int r12, int r13, float r14, int r15, int r16) {
        return new DymDownSamplerConfig(r10, r11, r12, r13, r14, r15, r16);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof DymDownSamplerConfig) == true) goto L8;
        return false;
    L8:
        DymDownSamplerConfig r6 = (DymDownSamplerConfig) r5;
        if (this.enabled == r6.enabled) goto L12;
        return false;
    L12:
        if (this.forceSampleToHalf == r6.forceSampleToHalf) goto L15;
        return false;
    L15:
        if (this.maxSampleSize == r6.maxSampleSize) goto L18;
        return false;
    L18:
        if (this.sampleMode == r6.sampleMode) goto L21;
        return false;
    L21:
        if (Float.compare(this.similarThreshold, r6.similarThreshold) == 0) goto L24;
        return false;
    L24:
        if (this.ignoreWidthThreshold == r6.ignoreWidthThreshold) goto L27;
        return false;
    L27:
        if (this.ignoreHeightThreshold == r6.ignoreHeightThreshold) goto L29;
        return false;
    L29:
        return true;
    }

    @NotNull
    public final DownSampleStrategy getDownSampleStrategy() {
        int r0 = this.sampleMode;
        if (r0 == 0) goto L12;
        if (r0 == 1) goto L16;
        if (r0 == 2) goto L15;
    L14:
        return DownSampleStrategy.MEMORY;
    L15:
        return DownSampleStrategy.QUALITY;
    L16:
        return DownSampleStrategy.BALANCED;
    L12:
        if (com.yy.base.g.c() == false) goto L16;
        goto L14
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final boolean getForceSampleToHalf() {
        return this.forceSampleToHalf;
    }

    public final int getIgnoreHeightThreshold() {
        return this.ignoreHeightThreshold;
    }

    public final int getIgnoreWidthThreshold() {
        return this.ignoreWidthThreshold;
    }

    public final int getMaxSampleSize() {
        return this.maxSampleSize;
    }

    public final int getSampleMode() {
        return this.sampleMode;
    }

    public final float getSimilarThreshold() {
        return this.similarThreshold;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public int hashCode() {
        boolean r0 = this.enabled;
        ?? r1 = 1;
        ?? r2 = r0;
        if (r0 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = r2 * 31;
        boolean r4 = this.forceSampleToHalf;
        if (r4 == true) goto L10;
        r1 = r4;
    L10:
        return ((((((((((r3 + r1) * 31) + this.maxSampleSize) * 31) + this.sampleMode) * 31) + Float.floatToIntBits(this.similarThreshold)) * 31) + this.ignoreWidthThreshold) * 31) + this.ignoreHeightThreshold;
    }

    @NotNull
    public String toString() {
        return "DymDownSamplerConfig(enabled=" + this.enabled + ", forceSampleToHalf=" + this.forceSampleToHalf + ", maxSampleSize=" + this.maxSampleSize + ", sampleMode=" + this.sampleMode + ", similarThreshold=" + this.similarThreshold + ')';
    }
}
