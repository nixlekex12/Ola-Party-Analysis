package com.yy.hiyo.gamelist.main.hiido;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.hiyo.gamelist.base.service.e;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final com.yy.yylite.commonbase.hiido.a a() {
        return com.yy.yylite.commonbase.hiido.a.o().d("60131037");
    }

    public final void b(@NotNull String r2, @NotNull Map<String, String> r3) {
        Intrinsics.checkNotNullParameter(r2, "functionId");
        Intrinsics.checkNotNullParameter(r3, "params");
        i.O(a().e(r2).q(r3));
    }

    public final void c(@NotNull e r4) {
        Intrinsics.checkNotNullParameter(r4, "tabItem");
        Pair[] r0 = new Pair[2];
        boolean r2 = false;
        r0[0] = o.a("tab_id", r4.d());
        if (r4.c().length() != 0) goto L5;
        r2 = true;
    L5:
        if (r2 == false) goto L7;
        String r5 = "0";
    L8:
        r0[1] = o.a("icon_exist", r5);
        b("game_tab_click", j0.k(r0));
        return;
    L7:
        r5 = "1";
        goto L8
    }

    public final void d(@NotNull e r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "tabItem");
        Pair[] r0 = new Pair[2];
        r0[0] = o.a("tab_id", r3.d());
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        r0[1] = o.a("is_success", r5);
        b("game_tab_loading_is_success", j0.k(r0));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void e(@NotNull e r3, long r4) {
        Intrinsics.checkNotNullParameter(r3, "tabItem");
        b("game_tab_loading_time", j0.k(new Pair[]{o.a("tab_id", r3.d()), o.a(CrashHianalyticsData.TIME, String.valueOf(r4))}));
    }

    public final void f(@NotNull e r4) {
        Intrinsics.checkNotNullParameter(r4, "tabItem");
        Pair[] r0 = new Pair[2];
        boolean r2 = false;
        r0[0] = o.a("tab_id", r4.d());
        if (r4.c().length() != 0) goto L5;
        r2 = true;
    L5:
        if (r2 == false) goto L7;
        String r5 = "0";
    L8:
        r0[1] = o.a("icon_exist", r5);
        b("game_tab_show", j0.k(r0));
        return;
    L7:
        r5 = "1";
        goto L8
    }
}
