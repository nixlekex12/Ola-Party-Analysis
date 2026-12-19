package com.yy.hiyo.channel.module.sharetipstrategy;

import com.yy.base.utils.s1;
import com.yy.hiyo.channel.cbase.e;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final b a = null;

    @NotNull
    private static final Set<a> b = null;

    static {
        a = new b();
        b = new LinkedHashSet();
    }

    private b() {
    }

    public final synchronized int a() {
        monitor-enter(this);
        e r0 = e.b;     // Catch: Throwable -> L8
        int r2 = 0;
        int r1 = r0.getInt("key_public_screen_share_tip_counter", 0);     // Catch: Throwable -> L8
        long r3 = r0.getLong("key_public_screen_last_record_time", 0);     // Catch: Throwable -> L8
        if (s1.r(System.currentTimeMillis(), r3) == false) goto L6;
        r2 = r1;
    L6:
        monitor-exit(this);
        return r2;
    L8:
        th = move-exception;
        throw th;
    }

    public final synchronized void b() {
        monitor-enter(this);
        int r0 = a() + 1;     // Catch: Throwable -> L6
        e r1 = e.b;     // Catch: Throwable -> L6
        r1.putInt("key_public_screen_share_tip_counter", r0);     // Catch: Throwable -> L6
        r1.putLong("key_public_screen_last_record_time", System.currentTimeMillis());     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean c(@NotNull String r10) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r10, "gid");     // Catch: Throwable -> L20
        Iterator<T> r0 = b.iterator();     // Catch: Throwable -> L20
    L4:
        boolean r2 = true;
        if (r0.hasNext() == false) goto L14;
        Object r1 = r0.next();     // Catch: Throwable -> L20
        a r4 = (a) r1;     // Catch: Throwable -> L20
        if (Intrinsics.c(r4.a(), r10) == false) goto L11;
        if (s1.r(System.currentTimeMillis(), r4.b()) == false) goto L11;
        boolean r5 = true;
    L12:
        if (r5 == false) goto L4;
    L15:
        if (r1 != null) goto L18;
        r2 = false;
    L18:
        monitor-exit(this);
        return r2;
    L11:
        r5 = false;
        goto L12
    L14:
        r1 = null;
    L20:
        th = move-exception;
        throw th;
    }

    public final synchronized void d(@NotNull String r5) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r5, "gid");     // Catch: Throwable -> L6
        b.add(new a(r5, System.currentTimeMillis()));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
