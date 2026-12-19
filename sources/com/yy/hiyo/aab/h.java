package com.yy.hiyo.aab;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.soloader.SoLoader;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    @NotNull
    public static final h a = null;

    @Nullable
    private static a b;

    public interface a {
        void a(@NotNull String r1, @NotNull String r2, @Nullable String r3);
    }

    static {
        a = new h();
    }

    private h() {
    }

    private final void c(Context r7, String r8) {
        SoLoader.l(r7, false);     // Catch: Throwable -> L5 UnsatisfiedLinkError -> L8
        SoLoader.r(r8);     // Catch: Throwable -> L5 UnsatisfiedLinkError -> L8
        com.yy.hiyo.aab.a.c("LoadLibraryUtils", "loadLibraryByThird SoLoader:  libName = " + r8 + " success", new Object[0]);     // Catch: Throwable -> L5 UnsatisfiedLinkError -> L8
    L19:
        return;
    L8:
        e = move-exception;
        com.yy.hiyo.aab.a.b("LoadLibraryUtils", "loadLibraryFromSoLoader SoLoader error: %s", new Object[]{e.getMessage()});
        d(r8, "SoLoader.loadLibrary", e.getMessage());
        com.yy.hiyo.aab.a.c("LoadLibraryUtils", "loadLibraryByThird ReLinker:  libName = " + r8, new Object[0]);     // Catch: Throwable -> L12
        com.getkeepsafe.relinker.b.a(r7, r8);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        com.yy.hiyo.aab.a.b("LoadLibraryUtils", "loadLibraryByThird ReLinker error: %s", new Object[]{th.getMessage()});
        d(r8, "ReLinker.loadLibrary 2", th.getMessage());
        throw th;
    L5:
        th = move-exception;
        com.yy.hiyo.aab.a.b("LoadLibraryUtils", "loadLibraryByThird : %s", new Object[]{th.getMessage()});
        throw th;
    }

    private final void d(String r2, String r3, String r4) {
        a r0 = b;
        if (r0 == null) goto L6;
        r0.a(r2, r3, r4);
        return;
    }

    public final void a(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "filename");
        System.load(r7);     // Catch: Throwable -> L5 UnsatisfiedLinkError -> L8
        com.yy.hiyo.aab.a.c("LoadLibraryUtils", "load:  filename = " + r7 + " success", new Object[0]);     // Catch: Throwable -> L5 UnsatisfiedLinkError -> L8
    L13:
        return;
    L8:
        e = move-exception;
        com.yy.hiyo.aab.a.b("LoadLibraryUtils", "System load error: %s", new Object[]{e.getMessage()});
        Context r0 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r0, "sApplicationContext");
        c(r0, r7);
        d(r7, "System.load", e.getMessage());
        return;
    L5:
        th = move-exception;
        com.yy.hiyo.aab.a.b("LoadLibraryUtils", "System load error: %s", new Object[]{th.getMessage()});
        throw th;
    }

    public final void b(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "libName");
        if (TextUtils.isEmpty(r6) == true) goto L19;
        System.loadLibrary(r6);     // Catch: Throwable -> L7 UnsatisfiedLinkError -> L10
        com.yy.hiyo.aab.a.c("LoadLibraryUtils", "loadLibrary:  libName = " + r6 + " success", new Object[0]);     // Catch: Throwable -> L7 UnsatisfiedLinkError -> L10
    L23:
        return;
    L10:
        e = move-exception;
        if (Intrinsics.c(r6, "hiidostatisjni") == false) goto L14;
        return;
    L14:
        if (Intrinsics.c(r6, "tnn_android") == true) goto L24;
        com.yy.hiyo.aab.a.b("LoadLibraryUtils", "System loadLibrary error: %s ", new Object[]{e.getMessage()});
        Context r0 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r0, "sApplicationContext");
        c(r0, r6);
        d(r6, "System.loadLibrary", e.getMessage());
        return;
    L24:
        return;
    L7:
        th = move-exception;
        com.yy.hiyo.aab.a.b("LoadLibraryUtils", "System loadLibrary error: %s", new Object[]{th.getMessage()});
        throw th;
    L19:
        throw new RuntimeException("can not load library without a name");
    }

    public final void e(@Nullable a r1) {
        b = r1;
    }
}
