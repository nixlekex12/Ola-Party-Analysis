package com.yy.hiyo.channel.plugins.radio.video.top.bar;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final long a;

    @NotNull
    private final WeakReference<com.yy.hiyo.channel.plugins.radio.databinding.g> b;

    public a(long r2, @NotNull WeakReference<com.yy.hiyo.channel.plugins.radio.databinding.g> r4) {
        Intrinsics.checkNotNullParameter(r4, "vbRef");
        this.a = r2;
        this.b = r4;
    }

    public final long a() {
        return this.a;
    }

    @NotNull
    public final WeakReference<com.yy.hiyo.channel.plugins.radio.databinding.g> b() {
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
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "CacheTopN(uid=" + this.a + ", vbRef=" + this.b + ')';
    }
}
