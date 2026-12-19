package com.hiyo.netquality.monitor.helper;

import com.hiyo.netquality.detect.NetworkType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class c {

    @NotNull
    private final NetworkType a;

    @Nullable
    private final Map<String, Object> b;

    public c(@NotNull NetworkType r2, @Nullable Map<String, ? extends Object> r3) {
        Intrinsics.checkNotNullParameter(r2, "type");
        this.a = r2;
        this.b = r3;
    }

    @Nullable
    public final Map<String, Object> a() {
        return this.b;
    }

    @NotNull
    public final NetworkType b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof c) == true) goto L8;
        return false;
    L8:
        c r6 = (c) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        Map<String, Object> r1 = this.b;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 + r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "NetCheckerResult(type=" + this.a + ", reasonMap=" + this.b + ')';
    }
}
