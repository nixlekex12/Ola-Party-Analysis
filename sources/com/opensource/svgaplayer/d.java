package com.opensource.svgaplayer;

import android.annotation.SuppressLint;
import android.app.Application;
import android.graphics.Bitmap;
import com.duowan.sword.downgrade.DowngradeLevel;
import com.duowan.sword.downgrade.PerfType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    @NotNull
    public static final d a = null;
    private static volatile g b;

    @SuppressLint({"StaticFieldLeak"})
    private static com.opensource.svgaplayer.cache.e c;

    @Nullable
    private static com.opensource.svgaplayer.bitmap.c d;

    @Nullable
    private static com.opensource.svgaplayer.recycle.h e;

    @Nullable
    private static com.opensource.svgaplayer.recycle.d f;

    @Nullable
    private static com.opensource.svgaplayer.cache.d g;

    @Nullable
    private static com.opensource.svgaplayer.load.b h;
    private static volatile boolean i;

    @Nullable
    private static a j;

    public interface a {
        void a(@NotNull String r1, @Nullable Bitmap r2, long r3, int r5);
    }

    public static final class b implements com.duowan.sword.downgrade.a {
        b() {
        }

        @Override // com.duowan.sword.downgrade.a
        public void b(@NotNull PerfType r3, @NotNull DowngradeLevel r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, "perfType");
            Intrinsics.checkNotNullParameter(r4, "level");
            com.opensource.svgaplayer.utils.log.d.g("SVGA", "onDowngrade: " + r3 + ", " + r4 + ", " + r5);
            if (r3 == PerfType.MEMORY) goto L5;
            return;
        L5:
            if (r4 != DowngradeLevel.UI_HIDDEN) goto L15;
            com.opensource.svgaplayer.cache.d r6 = d.c();
            if (r6 == null) goto L9;
            r6.a();
        L9:
            com.opensource.svgaplayer.recycle.h r7 = d.a();
            if (r7 == null) goto L12;
            r7.a();
        L12:
            com.opensource.svgaplayer.recycle.d r8 = d.b();
            if (r8 == null) goto L29;
            r8.a();
            return;
        L29:
            return;
        L15:
            com.opensource.svgaplayer.cache.d r9 = d.c();
            if (r9 == null) goto L18;
            r9.c();
        L18:
            com.opensource.svgaplayer.recycle.h r10 = d.a();
            if (r10 == null) goto L21;
            r10.n();
        L21:
            com.opensource.svgaplayer.recycle.d r11 = d.b();
            if (r11 == null) goto L25;
            r11.c();
        L25:
            if (r4 != DowngradeLevel.CRITICAL) goto L31;
            d.d(true);
            return;
        }

        @Override // com.duowan.sword.downgrade.a
        public void c(@NotNull PerfType r3) {
            Intrinsics.checkNotNullParameter(r3, "perfType");
            com.opensource.svgaplayer.utils.log.d.e("SVGA", " Downgrade onRecover: " + r3);
            if (r3 != PerfType.MEMORY) goto L6;
            d.d(false);
            return;
        }
    }

    static {
        a = new d();
    }

    private d() {
    }

    public static final /* synthetic */ com.opensource.svgaplayer.recycle.h a() {
        return e;
    }

    public static final /* synthetic */ com.opensource.svgaplayer.recycle.d b() {
        return f;
    }

    public static final /* synthetic */ com.opensource.svgaplayer.cache.d c() {
        return g;
    }

    public static final /* synthetic */ void d(boolean r0) {
        i = r0;
    }

    @JvmStatic
    @Nullable
    public static final com.opensource.svgaplayer.recycle.d g() {
        return f;
    }

    @JvmStatic
    @Nullable
    public static final com.opensource.svgaplayer.load.b i() {
        return h;
    }

    private final void j() {
        g r1 = null;
        if (n() == false) goto L14;
        if (f != null) goto L14;
        com.opensource.svgaplayer.cache.e r2 = c;
        if (r2 != null) goto L9;
        Intrinsics.x("memorySizeCalculator");
        r2 = null;
    L9:
        f = new com.opensource.svgaplayer.recycle.i(r2.b());
        com.opensource.svgaplayer.cache.e r3 = c;
        if (r3 != null) goto L12;
        Intrinsics.x("memorySizeCalculator");
        r3 = null;
    L12:
        com.opensource.svgaplayer.cache.c r0 = new com.opensource.svgaplayer.cache.c(r3.d());
        g = r0;
        h = new com.opensource.svgaplayer.load.b(r0);
    L14:
        if (m() == true) goto L16;
        return;
    L16:
        if (d != null) goto L24;
        g r4 = b;
        if (r4 != null) goto L20;
        Intrinsics.x("svgaConfig");
    L21:
        d = new com.opensource.svgaplayer.bitmap.c(r1.a(), e, f);
        return;
    L20:
        r1 = r4;
        goto L21
    }

    @JvmStatic
    public static final void k(@NotNull Application r1, @NotNull g r2) {
        Intrinsics.checkNotNullParameter(r1, "app");
        Intrinsics.checkNotNullParameter(r2, "config");
        b = r2;
        com.opensource.svgaplayer.cache.e r3 = new com.opensource.svgaplayer.cache.e.a(r1).a();
        Intrinsics.checkNotNullExpressionValue(r3, "Builder(app).build()");
        c = r3;
        if (r3 != null) goto L5;
        Intrinsics.x("memorySizeCalculator");
        r3 = null;
    L5:
        e = new com.opensource.svgaplayer.recycle.h(r3.a());
        a.j();
        com.duowan.sword.downgrade.d.i("SVGA", new b());
    }

    @JvmStatic
    public static final boolean l() {
        g r0 = b;
        if (r0 != null) goto L6;
        Intrinsics.x("svgaConfig");
        r0 = null;
    L6:
        return r0.b();
    }

    @JvmStatic
    public static final boolean n() {
        g r0 = b;
        if (r0 != null) goto L5;
        Intrinsics.x("svgaConfig");
        r0 = null;
    L5:
        c r1 = r0.d();
        if (r1 != null) goto L10;
        return false;
    L10:
        return r1.a();
    }

    @JvmStatic
    public static final boolean o() {
        return i;
    }

    @JvmStatic
    @Nullable
    public static final c q() {
        g r0 = b;
        if (r0 != null) goto L6;
        Intrinsics.x("svgaConfig");
        r0 = null;
    L6:
        return r0.d();
    }

    @JvmStatic
    public static final void t(@NotNull g r1) {
        Intrinsics.checkNotNullParameter(r1, "config");
        b = r1;
        a.j();
    }

    @Nullable
    public final com.opensource.svgaplayer.a e() {
        g r0 = b;
        if (r0 != null) goto L6;
        Intrinsics.x("svgaConfig");
        r0 = null;
    L6:
        return r0.a();
    }

    @Nullable
    public final a f() {
        return j;
    }

    @Nullable
    public final com.opensource.svgaplayer.bitmap.c h() {
        return d;
    }

    public final boolean m() {
        g r0 = b;
        if (r0 != null) goto L5;
        Intrinsics.x("svgaConfig");
        r0 = null;
    L5:
        com.opensource.svgaplayer.a r1 = r0.a();
        if (r1 != null) goto L10;
        return false;
    L10:
        return r1.a();
    }

    public final boolean p() {
        g r0 = b;
        if (r0 != null) goto L6;
        Intrinsics.x("svgaConfig");
        r0 = null;
    L6:
        return r0.c();
    }

    public final void r(@Nullable a r1) {
        j = r1;
    }

    @Nullable
    public final a0 s() {
        g r0 = b;
        if (r0 != null) goto L6;
        Intrinsics.x("svgaConfig");
        r0 = null;
    L6:
        return r0.e();
    }
}
