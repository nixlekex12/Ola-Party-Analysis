package com.yy.hiyo.newchannellist.v5.listui.eventtab;

import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void b(d r0, String r1, Map r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = j0.h();
    L5:
        r0.a(r1, r2);
    }

    public final void a(@NotNull String r3, @NotNull Map<String, String> r4) {
        Intrinsics.checkNotNullParameter(r3, "functionId");
        Intrinsics.checkNotNullParameter(r4, "extra");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129410").p("function_id", r3).q(r4));
    }

    public final void c(@NotNull String r3, @NotNull String r4, @NotNull Map<String, String> r5) {
        Intrinsics.checkNotNullParameter(r3, "roomId");
        Intrinsics.checkNotNullParameter(r4, "actId");
        Intrinsics.checkNotNullParameter(r5, "extra");
        a("event_tab_my_event_click", j0.o(j0.k(new Pair[]{kotlin.o.a("room_id", r3), kotlin.o.a("act_id", r4)}), r5));
    }

    public final void d() {
        b(this, "event_tab_my_event_more_click", null, 2, null);
    }

    public final void e(@NotNull String r3, @NotNull String r4, @NotNull Map<String, String> r5) {
        Intrinsics.checkNotNullParameter(r3, "roomId");
        Intrinsics.checkNotNullParameter(r4, "actId");
        Intrinsics.checkNotNullParameter(r5, "extra");
        a("event_tab_my_event_show", j0.o(j0.k(new Pair[]{kotlin.o.a("room_id", r3), kotlin.o.a("act_id", r4)}), r5));
    }

    public final void f() {
        b(this, "reserve_model_cacel_reserve_click", null, 2, null);
    }

    public final void g(int r2) {
        a("reserve_model_show", j0.e(kotlin.o.a("item_num", String.valueOf(r2))));
    }
}
