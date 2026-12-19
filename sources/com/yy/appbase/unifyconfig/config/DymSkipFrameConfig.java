package com.yy.appbase.unifyconfig.config;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class DymSkipFrameConfig {
    private final boolean enableOnHighPhone;
    private final boolean enableOnMiddlePhone;
    private final boolean enabled;
    private final int ignoreThreshold;
    private final int lowMemoryMultiplier;
    private final float maxRate;
    private final float minRate;

    public DymSkipFrameConfig() {
        this(false, false, false, 0, 0.0f, 0.0f, 0, 127, null);
    }

    public DymSkipFrameConfig(boolean r1, boolean r2, boolean r3, int r4, float r5, float r6, int r7) {
        this.enabled = r1;
        this.enableOnHighPhone = r2;
        this.enableOnMiddlePhone = r3;
        this.ignoreThreshold = r4;
        this.minRate = r5;
        this.maxRate = r6;
        this.lowMemoryMultiplier = r7;
    }

    public /* synthetic */ DymSkipFrameConfig(boolean r6, boolean r7, boolean r8, int r9, float r10, float r11, int r12, int r13, DefaultConstructorMarker r14) {
        boolean r0 = false;
        if ((r13 & 1) == 0) goto L5;
        boolean r15 = false;
    L7:
        if ((r13 & 2) == 0) goto L9;
        boolean r1 = false;
    L11:
        if ((r13 & 4) != 0) goto L15;
        r0 = r8;
    L15:
        if ((r13 & 8) == 0) goto L17;
        int r2 = 10;
    L19:
        if ((r13 & 16) == 0) goto L21;
        float r3 = 0.1f;
    L23:
        if ((r13 & 32) == 0) goto L25;
        float r4 = 0.2f;
    L27:
        if ((r13 & 64) == 0) goto L29;
        int r16 = 2;
    L30:
        this(r15, r1, r0, r2, r3, r4, r16);
        return;
    L29:
        r16 = r12;
        goto L30
    L25:
        r4 = r11;
        goto L27
    L21:
        r3 = r10;
        goto L23
    L17:
        r2 = r9;
        goto L19
    L9:
        r1 = r7;
        goto L11
    L5:
        r15 = r6;
        goto L7
    }

    public static /* synthetic */ DymSkipFrameConfig copy$default(DymSkipFrameConfig r5, boolean r6, boolean r7, boolean r8, int r9, float r10, float r11, int r12, int r13, Object r14) {
        if ((r13 & 1) == 0) goto L6;
        r6 = r5.enabled;
    L6:
        if ((r13 & 2) == 0) goto L8;
        r7 = r5.enableOnHighPhone;
    L8:
        boolean r15 = r7;
        if ((r13 & 4) == 0) goto L11;
        r8 = r5.enableOnMiddlePhone;
    L11:
        boolean r0 = r8;
        if ((r13 & 8) == 0) goto L14;
        r9 = r5.ignoreThreshold;
    L14:
        int r1 = r9;
        if ((r13 & 16) == 0) goto L17;
        r10 = r5.minRate;
    L17:
        float r2 = r10;
        if ((r13 & 32) == 0) goto L20;
        r11 = r5.maxRate;
    L20:
        float r3 = r11;
        if ((r13 & 64) == 0) goto L23;
        r12 = r5.lowMemoryMultiplier;
    L23:
        boolean r16 = r6;
        return r5.copy(r16, r15, r0, r1, r2, r3, r12);
    }

    public final boolean component1() {
        return this.enabled;
    }

    public final boolean component2() {
        return this.enableOnHighPhone;
    }

    public final boolean component3() {
        return this.enableOnMiddlePhone;
    }

    public final int component4() {
        return this.ignoreThreshold;
    }

    public final float component5() {
        return this.minRate;
    }

    public final float component6() {
        return this.maxRate;
    }

    public final int component7() {
        return this.lowMemoryMultiplier;
    }

    @NotNull
    public final DymSkipFrameConfig copy(boolean r10, boolean r11, boolean r12, int r13, float r14, float r15, int r16) {
        return new DymSkipFrameConfig(r10, r11, r12, r13, r14, r15, r16);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof DymSkipFrameConfig) == true) goto L8;
        return false;
    L8:
        DymSkipFrameConfig r6 = (DymSkipFrameConfig) r5;
        if (this.enabled == r6.enabled) goto L12;
        return false;
    L12:
        if (this.enableOnHighPhone == r6.enableOnHighPhone) goto L15;
        return false;
    L15:
        if (this.enableOnMiddlePhone == r6.enableOnMiddlePhone) goto L18;
        return false;
    L18:
        if (this.ignoreThreshold == r6.ignoreThreshold) goto L21;
        return false;
    L21:
        if (Float.compare(this.minRate, r6.minRate) == 0) goto L24;
        return false;
    L24:
        if (Float.compare(this.maxRate, r6.maxRate) == 0) goto L27;
        return false;
    L27:
        if (this.lowMemoryMultiplier == r6.lowMemoryMultiplier) goto L29;
        return false;
    L29:
        return true;
    }

    public final boolean getEnableOnHighPhone() {
        return this.enableOnHighPhone;
    }

    public final boolean getEnableOnMiddlePhone() {
        return this.enableOnMiddlePhone;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final int getIgnoreThreshold() {
        return this.ignoreThreshold;
    }

    public final int getLowMemoryMultiplier() {
        return this.lowMemoryMultiplier;
    }

    public final float getMaxRate() {
        return this.maxRate;
    }

    public final float getMinRate() {
        return this.minRate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        boolean r0 = this.enabled;
        ?? r1 = 1;
        ?? r2 = r0;
        if (r0 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = r2 * 31;
        boolean r4 = this.enableOnHighPhone;
        ?? r5 = r4;
        if (r4 == false) goto L8;
        r5 = 1;
    L8:
        int r6 = (r3 + r5) * 31;
        boolean r7 = this.enableOnMiddlePhone;
        if (r7 == true) goto L13;
        r1 = r7;
    L13:
        return ((((((((r6 + r1) * 31) + this.ignoreThreshold) * 31) + Float.floatToIntBits(this.minRate)) * 31) + Float.floatToIntBits(this.maxRate)) * 31) + this.lowMemoryMultiplier;
    }

    @NotNull
    public String toString() {
        return "DymSkipFrameConfig(enabled=" + this.enabled + ", enableOnHighPhone=" + this.enableOnHighPhone + ", enableOnMiddlePhone=" + this.enableOnMiddlePhone + ", ignoreThreshold=" + this.ignoreThreshold + ", minRate=" + this.minRate + ", maxRate=" + this.maxRate + ", lowMemoryMultiplier=" + this.lowMemoryMultiplier + ')';
    }
}
