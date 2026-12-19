package com.yy.hiyo.channel.plugins.ktv.utils;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static String b;

    @NotNull
    private static String c;

    @NotNull
    private static String d;

    static {
        a = new a();
        b = "1";
        c = "2";
        d = "";
    }

    private a() {
    }

    private final com.yy.yylite.commonbase.hiido.a a(String r3) {
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", r3).p("room_id", d).p("mode_key", "2");
        Intrinsics.checkNotNullExpressionValue(r4, "obtain().eventId(REPORT_…\"mode_key\", 2.toString())");
        return r4;
    }

    private final void c(com.yy.yylite.commonbase.hiido.a r1) {
        i.O(r1);
    }

    public final void b(@Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r7 = a("musci_pg_mus_click").p("music_id", r3).p("music_pg_type", r4).p("result_type", r5).p("music_fail_reason", r6);
        Intrinsics.checkNotNullExpressionValue(r7, "getKTVHiidoEvent(\"musci_…fail_reason\", failReason)");
        c(r7);
    }

    public final void d() {
        c(a("screen_guide_show"));
    }

    public final void e(@Nullable String r3) {
        com.yy.yylite.commonbase.hiido.a r4 = a("musci_list_del_but_click").p("musci_del_type", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "getKTVHiidoEvent(\"musci_…t(\"musci_del_type\", type)");
        c(r4);
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        d = r2;
    }
}
