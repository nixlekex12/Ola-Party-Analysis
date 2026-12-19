package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class pb {
    public final byte a;

    @NotNull
    public final String b;

    public pb(byte r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "assetUrl");
        this.a = r2;
        this.b = r3;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof pb) == true) goto L8;
        return false;
    L8:
        pb r6 = (pb) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "RawAsset(mRawAssetType=" + this.a + ", assetUrl=" + this.b + ')';
    }
}
