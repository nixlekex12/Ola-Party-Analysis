package com.yy.hiyo.apm.pagespeed;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class PageSpeedMonitor {

    @NotNull
    public static final PageSpeedMonitor a = null;

    @NotNull
    private static Map<String, Object> b;

    @Nullable
    private static a c;

    @NotNull
    private static final j d = null;

    static {
        a = new PageSpeedMonitor();
        b = new LinkedHashMap();
        d = k.b(PageSpeedMonitor$tracePageBasicPerfType$2.INSTANCE);
    }

    private PageSpeedMonitor() {
    }

    public void a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pageName");
    }

    public void b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pageName");
    }

    public final void c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pageName");
    }

    public void d(@NotNull String r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "pageName");
    }

    public void e(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pageName");
    }

    public final void f(@Nullable a r1) {
        c = r1;
    }
}
