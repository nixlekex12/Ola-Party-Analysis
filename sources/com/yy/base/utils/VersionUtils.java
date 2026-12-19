package com.yy.base.utils;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.os.Build;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class VersionUtils {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final String b = null;
    private static final long c = 0;

    @NotNull
    private static final kotlin.j<Ver> d = null;

    @NotNull
    private static final kotlin.j<String> e = null;

    public static final class Ver {

        @NotNull
        private final String a;
        private int b;
        private int c;
        private int d;

        @NotNull
        private String e;

        @NotNull
        private final kotlin.j f;

        @NotNull
        private final kotlin.j g;

        @NotNull
        private final kotlin.j h;

        public Ver(@NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "originVersionName");
            this.a = r6;
            String r0 = "";
            this.e = "";
            String r4 = null;
            MatchResult r7 = Regex.find$default(new Regex("(\\d{1,2})[.](\\d{1,2})[.](\\d{1,2})[-_]?(.*)?"), r6, 0, 2, null);
            if (r7 == null) goto L24;
            kotlin.text.e r8 = r7.a();
            if (r8 == null) goto L24;
            MatchGroup r1 = r8.get(1);
            if (r1 == null) goto L9;
            String r2 = r1.a();
        L10:
            this.b = p1.N(r2);
            MatchGroup r3 = r8.get(2);
            if (r3 == null) goto L13;
            String r5 = r3.a();
        L14:
            this.c = p1.N(r5);
            MatchGroup r9 = r8.get(3);
            if (r9 == null) goto L17;
            r4 = r9.a();
        L17:
            this.d = p1.N(r4);
            MatchGroup r10 = r8.get(4);
            if (r10 == null) goto L23;
            String r11 = r10.a();
            if (r11 == null) goto L23;
            r0 = r11;
        L23:
            this.e = r0;
            goto L24
        L13:
            r5 = null;
            goto L14
        L9:
            r2 = null;
        L24:
            this.f = kotlin.k.b(new VersionUtils$Ver$versionName$2(this));
            this.g = kotlin.k.b(new VersionUtils$Ver$versionNameNum$2(this));
            this.h = kotlin.k.b(new VersionUtils$Ver$versionNameNumInt$2(this));
        }

        public final int a() {
            return this.d;
        }

        @NotNull
        public final String b() {
            return this.e;
        }

        public final int c() {
            return this.b;
        }

        public final int d() {
            return this.c;
        }

        @NotNull
        public final String e() {
            return (String) this.f.getValue();
        }

        public final String f() {
            return (String) this.g.getValue();
        }

        public final int g() {
            return ((Number) this.h.getValue()).intValue();
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ Ver a(a r0) {
            return r0.e();
        }

        private final String d() {
            return (String) VersionUtils.b().getValue();
        }

        private final Ver e() {
            return (Ver) VersionUtils.c().getValue();
        }

        @JvmStatic
        @NotNull
        public final String b() {
            return VersionUtils.a();
        }

        @JvmStatic
        @NotNull
        public final String c() {
            return d();
        }

        @JvmStatic
        @NotNull
        public final String f() {
            return e().e();
        }

        public final long g() {
            return VersionUtils.d();
        }

        @JvmStatic
        public final int h() {
            return e().g();
        }

        @JvmStatic
        @NotNull
        public final String i() {
            String r0 = e().f();
            Intrinsics.checkNotNullExpressionValue(r0, "ver.versionNameNum");
            return r0;
        }

        @JvmStatic
        @NotNull
        public final Ver j(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "versionName");
            return new Ver(r2);
        }
    }

    static {
        a = new a(null);
        Application r0 = com.yy.base.b.a();
        PackageInfo r1 = r0.getPackageManager().getPackageInfo(r0.getPackageName(), 0);
        if (Build.VERSION.SDK_INT < 28) goto L5;
        long r2 = androidx.core.content.pm.d.a(r1);
    L6:
        c = r2;
        String r3 = r1.versionName;
        Intrinsics.checkNotNullExpressionValue(r3, "it.versionName");
        b = r3;
        d = kotlin.k.b(VersionUtils$Companion$ver$2.INSTANCE);
        e = kotlin.k.b(VersionUtils$Companion$showVersionName$2.INSTANCE);
        return;
    L5:
        r2 = r1.versionCode;
        goto L6
    }

    public static final /* synthetic */ String a() {
        return b;
    }

    public static final /* synthetic */ kotlin.j b() {
        return e;
    }

    public static final /* synthetic */ kotlin.j c() {
        return d;
    }

    public static final /* synthetic */ long d() {
        return c;
    }

    @JvmStatic
    @NotNull
    public static final String e() {
        return a.b();
    }

    @JvmStatic
    @NotNull
    public static final String f() {
        return a.c();
    }

    @JvmStatic
    @NotNull
    public static final String g() {
        return a.f();
    }

    public static final long h() {
        return a.g();
    }

    @JvmStatic
    public static final int i() {
        return a.h();
    }

    @JvmStatic
    @NotNull
    public static final String j() {
        return a.i();
    }

    @JvmStatic
    @NotNull
    public static final Ver k(@NotNull String r1) {
        return a.j(r1);
    }
}
