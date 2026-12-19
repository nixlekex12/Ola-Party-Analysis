package com.yy.appbase.unifyconfig.config;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class DymMemoryCacheConfig {
    private final boolean enableOnLowPhone;
    private final boolean enabled;
    private final float multiplier;

    public DymMemoryCacheConfig() {
        this(false, false, 0.0f, 7, null);
    }

    public DymMemoryCacheConfig(boolean r1, boolean r2, float r3) {
        this.enabled = r1;
        this.enableOnLowPhone = r2;
        this.multiplier = r3;
    }

    public /* synthetic */ DymMemoryCacheConfig(boolean r1, boolean r2, float r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = false;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = true;
    L9:
        if ((r4 & 4) == 0) goto L11;
        r3 = 1.0f;
    L11:
        this(r1, r2, r3);
    }

    public static /* synthetic */ DymMemoryCacheConfig copy$default(DymMemoryCacheConfig r0, boolean r1, boolean r2, float r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.enabled;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.enableOnLowPhone;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.multiplier;
    L12:
        return r0.copy(r1, r2, r3);
    }

    public final boolean component1() {
        return this.enabled;
    }

    public final boolean component2() {
        return this.enableOnLowPhone;
    }

    public final float component3() {
        return this.multiplier;
    }

    @NotNull
    public final DymMemoryCacheConfig copy(boolean r2, boolean r3, float r4) {
        return new DymMemoryCacheConfig(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof DymMemoryCacheConfig) == true) goto L8;
        return false;
    L8:
        DymMemoryCacheConfig r6 = (DymMemoryCacheConfig) r5;
        if (this.enabled == r6.enabled) goto L12;
        return false;
    L12:
        if (this.enableOnLowPhone == r6.enableOnLowPhone) goto L15;
        return false;
    L15:
        if (Float.compare(this.multiplier, r6.multiplier) == 0) goto L17;
        return false;
    L17:
        return true;
    }

    public final boolean getEnableOnLowPhone() {
        return this.enableOnLowPhone;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final float getMultiplier() {
        return this.multiplier;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public int hashCode() {
        boolean r0 = this.enabled;
        ?? r1 = 1;
        ?? r2 = r0;
        if (r0 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = r2 * 31;
        boolean r4 = this.enableOnLowPhone;
        if (r4 == true) goto L10;
        r1 = r4;
    L10:
        return ((r3 + r1) * 31) + Float.floatToIntBits(this.multiplier);
    }

    @NotNull
    public String toString() {
        return "DymMemoryCacheConfig(enabled=" + this.enabled + ", enableOnLowPhone=" + this.enableOnLowPhone + ", multiplier=" + this.multiplier + ')';
    }
}
