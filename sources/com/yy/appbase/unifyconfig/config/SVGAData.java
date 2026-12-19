package com.yy.appbase.unifyconfig.config;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class SVGAData {

    @NotNull
    private final DymDownSamplerConfig downSamplerConfig;

    @NotNull
    private final DymMemoryCacheConfig memoryCacheConfig;

    @NotNull
    private final DymSkipFrameConfig skipFrameConfig;
    private final boolean updateImmediately;

    public SVGAData() {
        this(false, null, null, null, 15, null);
    }

    public SVGAData(boolean r2, @NotNull DymSkipFrameConfig r3, @NotNull DymDownSamplerConfig r4, @NotNull DymMemoryCacheConfig r5) {
        Intrinsics.checkNotNullParameter(r3, "skipFrameConfig");
        Intrinsics.checkNotNullParameter(r4, "downSamplerConfig");
        Intrinsics.checkNotNullParameter(r5, "memoryCacheConfig");
        this.updateImmediately = r2;
        this.skipFrameConfig = r3;
        this.downSamplerConfig = r4;
        this.memoryCacheConfig = r5;
    }

    public /* synthetic */ SVGAData(boolean r14, DymSkipFrameConfig r15, DymDownSamplerConfig r16, DymMemoryCacheConfig r17, int r18, DefaultConstructorMarker r19) {
        if ((r18 & 1) == 0) goto L5;
        boolean r0 = false;
    L7:
        if ((r18 & 2) == 0) goto L9;
        DymSkipFrameConfig r1 = new DymSkipFrameConfig(false, false, false, 0, 0.0f, 0.0f, 0, 127, null);
    L11:
        if ((r18 & 4) == 0) goto L13;
        DymDownSamplerConfig r2 = new DymDownSamplerConfig(false, false, 0, 0, 0.0f, 0, 0, 127, null);
    L15:
        if ((r18 & 8) == 0) goto L17;
        DymMemoryCacheConfig r3 = new DymMemoryCacheConfig(false, false, 0.0f, 7, null);
    L18:
        this(r0, r1, r2, r3);
        return;
    L17:
        r3 = r17;
        goto L18
    L13:
        r2 = r16;
        goto L15
    L9:
        r1 = r15;
        goto L11
    L5:
        r0 = r14;
        goto L7
    }

    public static /* synthetic */ SVGAData copy$default(SVGAData r0, boolean r1, DymSkipFrameConfig r2, DymDownSamplerConfig r3, DymMemoryCacheConfig r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.updateImmediately;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.skipFrameConfig;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.downSamplerConfig;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.memoryCacheConfig;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    public final boolean component1() {
        return this.updateImmediately;
    }

    @NotNull
    public final DymSkipFrameConfig component2() {
        return this.skipFrameConfig;
    }

    @NotNull
    public final DymDownSamplerConfig component3() {
        return this.downSamplerConfig;
    }

    @NotNull
    public final DymMemoryCacheConfig component4() {
        return this.memoryCacheConfig;
    }

    @NotNull
    public final SVGAData copy(boolean r2, @NotNull DymSkipFrameConfig r3, @NotNull DymDownSamplerConfig r4, @NotNull DymMemoryCacheConfig r5) {
        Intrinsics.checkNotNullParameter(r3, "skipFrameConfig");
        Intrinsics.checkNotNullParameter(r4, "downSamplerConfig");
        Intrinsics.checkNotNullParameter(r5, "memoryCacheConfig");
        return new SVGAData(r2, r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof SVGAData) == true) goto L8;
        return false;
    L8:
        SVGAData r6 = (SVGAData) r5;
        if (this.updateImmediately == r6.updateImmediately) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.skipFrameConfig, r6.skipFrameConfig) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.downSamplerConfig, r6.downSamplerConfig) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.memoryCacheConfig, r6.memoryCacheConfig) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @NotNull
    public final DymDownSamplerConfig getDownSamplerConfig() {
        return this.downSamplerConfig;
    }

    @NotNull
    public final DymMemoryCacheConfig getMemoryCacheConfig() {
        return this.memoryCacheConfig;
    }

    @NotNull
    public final DymSkipFrameConfig getSkipFrameConfig() {
        return this.skipFrameConfig;
    }

    public final boolean getUpdateImmediately() {
        return this.updateImmediately;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public int hashCode() {
        boolean r0 = this.updateImmediately;
        ?? r1 = r0;
        if (r0 == false) goto L6;
        r1 = 1;
    L6:
        return (((((r1 * 31) + this.skipFrameConfig.hashCode()) * 31) + this.downSamplerConfig.hashCode()) * 31) + this.memoryCacheConfig.hashCode();
    }

    @NotNull
    public String toString() {
        return "SVGAData(skipFrameConfig=" + this.skipFrameConfig + ", downSamplerConfig=" + this.downSamplerConfig + ", memoryCacheConfig=" + this.memoryCacheConfig + ')';
    }
}
