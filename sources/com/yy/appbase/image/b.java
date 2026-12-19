package com.yy.appbase.image;

import android.annotation.SuppressLint;
import com.yy.base.utils.d1;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @NotNull
    public static final b a = null;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private static com.bumptech.glide.load.engine.cache.j b;
    private static boolean c;

    static {
        b r0 = new b();
        a = r0;
        r0.d();
    }

    private b() {
    }

    public static /* synthetic */ void a() {
        c();
    }

    @JvmStatic
    public static final synchronized void b() {
        monitor-enter(b.class);
    L19:
        th = move-exception;
        throw th;
    L5:
        if (c == false) goto L9;
        monitor-exit(b.class);
        return;
    L9:
        c = true;     // Catch: Throwable -> L19
        com.yy.base.imageloader.l.a r2 = com.yy.base.imageloader.g.q0().f(com.yy.base.g.f).h(d1.g("recycleimageOn", true)).b(d1.g("bigimagerecycle", true));     // Catch: Throwable -> L19
        if (com.yy.base.g.a() != 1) goto L12;
        int r1 = 3;
    L13:
        com.yy.base.imageloader.l.a r3 = r2.c(r1);     // Catch: Throwable -> L19
        com.bumptech.glide.load.engine.cache.j r4 = b;     // Catch: Throwable -> L19
        if (r4 == null) goto L16;
        Intrinsics.e(r4);     // Catch: Throwable -> L19
        com.yy.base.imageloader.l.a r5 = r3.g(r4);     // Catch: Throwable -> L19
        com.bumptech.glide.load.engine.cache.j r6 = b;     // Catch: Throwable -> L19
        Intrinsics.e(r6);     // Catch: Throwable -> L19
        com.yy.base.imageloader.l.a r7 = r5.d(r6.b());     // Catch: Throwable -> L19
        com.bumptech.glide.load.engine.cache.j r8 = b;     // Catch: Throwable -> L19
        Intrinsics.e(r8);     // Catch: Throwable -> L19
        com.yy.base.imageloader.l.a r9 = r7.i(r8.d());     // Catch: Throwable -> L19
        com.bumptech.glide.load.engine.cache.j r10 = b;     // Catch: Throwable -> L19
        Intrinsics.e(r10);     // Catch: Throwable -> L19
        r9.a(r10.a());     // Catch: Throwable -> L19
    L16:
        com.yy.base.imageloader.g.z(com.yy.base.g.b, r3.e(), new a());     // Catch: Throwable -> L19
        f.c();     // Catch: Throwable -> L19
        monitor-exit(b.class);
        return;
    L12:
        r1 = 5;
        goto L13
    }

    private static final void c() {
        com.yy.appbase.util.i.a("RecycleImageWork");
    }

    private final void d() {
        if (d1.g("key_memory_size_calculate", true) == true) goto L5;
        return;
    L5:
        float r0 = 0.33f;
        float r2 = 0.4f;
        if (com.yy.base.g.a() != 2) goto L9;
        r0 = 0.25f;
        r2 = 0.3f;
    L9:
        if (com.yy.base.g.a() != 1) goto L11;
        r0 = 0.2f;
        r2 = 0.2f;
    L11:
        b = new com.bumptech.glide.load.engine.cache.j.a(com.yy.base.g.b).b(r0).c(r2).a();
    }
}
