package com.yy.hiyo.gamelist.home.adapter.item.room;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class x {
    private final long a;

    @Nullable
    private String b;
    private int c;

    @Nullable
    private WeakReference<LiveChannelSpecialView> d;

    public x() {
        this.a = System.currentTimeMillis();
    }

    @Nullable
    public final String a() {
        return this.b;
    }

    @Nullable
    public final LiveChannelSpecialView b() {
        WeakReference<LiveChannelSpecialView> r0 = this.d;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    public final void c(@Nullable String r1) {
        this.b = r1;
    }

    public final void d(int r1) {
        this.c = r1;
    }

    public final void e(@Nullable WeakReference<LiveChannelSpecialView> r1) {
        this.d = r1;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 == null) goto L8;
        Class<?> r2 = r8.getClass();
    L10:
        if (Intrinsics.c(x.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.gamelist.home.adapter.item.room.SpecialCoverTarget");
        x r9 = (x) r8;
        if (this.a == r9.a) goto L16;
        return false;
    L16:
        if (Intrinsics.c(this.b, r9.b) == true) goto L19;
        return false;
    L19:
        if (this.c == r9.c) goto L21;
        return false;
    L21:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    public int hashCode() {
        int r0 = androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31;
        String r1 = this.b;
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L7:
        return ((r0 + r2) * 31) + this.c;
    L5:
        r2 = 0;
        goto L7
    }

    @NotNull
    public String toString() {
        return "SpecialCoverEvent(roomId='" + this.b + "', type=" + this.c + ')';
    }
}
