package com.hiyo.hgimage.glide;

import java.security.MessageDigest;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class b implements com.bumptech.glide.load.c {

    @NotNull
    private final com.bumptech.glide.load.c b;

    @NotNull
    private final com.bumptech.glide.load.c c;

    public b(@NotNull com.bumptech.glide.load.c r2, @NotNull com.bumptech.glide.load.c r3) {
        Intrinsics.checkNotNullParameter(r2, "sourceKey");
        Intrinsics.checkNotNullParameter(r3, "signature");
        this.b = r2;
        this.c = r3;
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NotNull MessageDigest r2) {
        Intrinsics.checkNotNullParameter(r2, "messageDigest");
        this.b.b(r2);
        this.c.b(r2);
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof b) == false) goto L10;
        b r5 = (b) r4;
        if (Intrinsics.c(this.b, r5.b) == true) goto L7;
        return false;
    L7:
        if (Intrinsics.c(this.c, r5.c) == false) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return (this.b.hashCode() * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "DataCacheKey{sourceKey=" + this.b + ", signature=" + this.c + '}';
    }
}
