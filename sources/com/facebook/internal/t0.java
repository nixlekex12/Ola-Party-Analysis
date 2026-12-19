package com.facebook.internal;

import java.util.Arrays;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class t0 {

    @NotNull
    public static final t0 a = null;
    private static final String b = null;

    static {
        a = new t0();
        b = t0.class.getName();
    }

    private t0() {
    }

    @JvmStatic
    @NotNull
    public static final String a() {
        return "v16.0";
    }

    @JvmStatic
    @NotNull
    public static final String b() {
        kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
        String r1 = String.format("m.%s", Arrays.copyOf(new Object[]{com.facebook.w.v()}, 1));
        Intrinsics.checkNotNullExpressionValue(r1, "java.lang.String.format(format, *args)");
        return r1;
    }

    @JvmStatic
    @NotNull
    public static final String c() {
        return "CONNECTION_FAILURE";
    }

    @JvmStatic
    @NotNull
    public static final Collection<String> d() {
        return kotlin.collections.r.p(new String[]{"service_disabled", "AndroidAuthKillSwitchException"});
    }

    @JvmStatic
    @NotNull
    public static final Collection<String> e() {
        return kotlin.collections.r.p(new String[]{"access_denied", "OAuthAccessDeniedException"});
    }

    @JvmStatic
    @NotNull
    public static final String f() {
        kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
        String r1 = String.format("https://graph.%s", Arrays.copyOf(new Object[]{com.facebook.w.v()}, 1));
        Intrinsics.checkNotNullExpressionValue(r1, "java.lang.String.format(format, *args)");
        return r1;
    }

    @JvmStatic
    @NotNull
    public static final String g() {
        kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
        String r1 = String.format("%s", Arrays.copyOf(new Object[]{com.facebook.w.w()}, 1));
        Intrinsics.checkNotNullExpressionValue(r1, "java.lang.String.format(format, *args)");
        return r1;
    }

    @JvmStatic
    @NotNull
    public static final String h() {
        kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
        String r1 = String.format("https://graph.%s", Arrays.copyOf(new Object[]{com.facebook.w.y()}, 1));
        Intrinsics.checkNotNullExpressionValue(r1, "java.lang.String.format(format, *args)");
        return r1;
    }

    @JvmStatic
    @NotNull
    public static final String i(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "subdomain");
        kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
        String r4 = String.format("https://graph.%s", Arrays.copyOf(new Object[]{r3}, 1));
        Intrinsics.checkNotNullExpressionValue(r4, "java.lang.String.format(format, *args)");
        return r4;
    }

    @JvmStatic
    @NotNull
    public static final String j() {
        kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
        String r1 = String.format("https://graph-video.%s", Arrays.copyOf(new Object[]{com.facebook.w.y()}, 1));
        Intrinsics.checkNotNullExpressionValue(r1, "java.lang.String.format(format, *args)");
        return r1;
    }

    @JvmStatic
    @NotNull
    public static final String k() {
        kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
        String r1 = String.format("m.%s", Arrays.copyOf(new Object[]{com.facebook.w.z()}, 1));
        Intrinsics.checkNotNullExpressionValue(r1, "java.lang.String.format(format, *args)");
        return r1;
    }
}
