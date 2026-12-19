package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f7 {

    @SerializedName("enableLogOptimizer")
    private final boolean a;

    @SerializedName("logCacheLimit")
    private final int b;

    @SerializedName("uploadFileSizeLimit")
    private final int c;

    public f7() {
        this(false, 0, 0, 7, null);
    }

    public f7(boolean r1, int r2, int r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public /* synthetic */ f7(boolean r1, int r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = false;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = 50;
    L9:
        if ((r4 & 4) == 0) goto L11;
        r3 = 3;
    L11:
        this(r1, r2, r3);
    }

    public final boolean a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof f7) == true) goto L8;
        return false;
    L8:
        f7 r6 = (f7) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L17;
        return false;
    L17:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean r0 = this.a;
        ?? r1 = r0;
        if (r0 == false) goto L6;
        r1 = 1;
    L6:
        return (((r1 * 31) + this.b) * 31) + this.c;
    }

    @NotNull
    public String toString() {
        return "LogOptimizationData(enableLogOptimizer=" + this.a + ", logCacheMaxLimit=" + this.b + ", uploadFileSizeLimit=" + this.c + ')';
    }
}
