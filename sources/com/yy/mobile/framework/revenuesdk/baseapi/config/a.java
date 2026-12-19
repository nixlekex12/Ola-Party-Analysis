package com.yy.mobile.framework.revenuesdk.baseapi.config;

import androidx.privacysandbox.ads.adservices.adselection.b;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a {

    @NotNull
    private final File a;
    private final long b;

    public a(@NotNull File r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "cacheDir");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final File a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + b.a(this.b);
    }

    @NotNull
    public String toString() {
        return "GiftListCacheConfig(cacheDir=" + this.a + ", checkUpdateThreshold=" + this.b + ')';
    }
}
