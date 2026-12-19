package com.yy.hiyo.im.session.base.report;

import com.yy.pushsvc.BuildConfig;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final String b = null;

    @NotNull
    private static final String c = null;

    static {
        a = new a();
        b = "20023781";
        c = "20023799";
    }

    private a() {
    }

    public final void a() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d(c).p("function_id", "whatchme_follow_msg_click"));
    }

    public final void b() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d(c).p("function_id", "whatchme_follow_msg_close"));
    }

    public final void c() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d(c).p("function_id", "whatchme_follow_msg_show"));
    }

    public final void d() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d(c).p("function_id", "whatchme_rcm_game_click"));
    }

    public final void e() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d(c).p("function_id", "whatchme_rcm_game_show"));
    }

    public final void f() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d(b).p("function_id", "watchme_press_confirm_no_click"));
    }

    public final void g() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d(b).p("function_id", "watchme_press_confirm_yes_click"));
    }

    public final void h() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d(b).p("function_id", "watchme_press_confirm_show"));
    }

    public final void i(long r5, long r7, @Nullable String r9, @Nullable String r10) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d(b).p("function_id", "watchme_icon_click").p("opposite_uid", String.valueOf(r5)).p("diff_time", String.valueOf(kotlin.math.a.a(((System.currentTimeMillis() / ((long) 1000)) - r7) / ((double) BuildConfig.VERSION_CODE)))).p("room_id", r9).p("gid", r10));
    }

    public final void j(long r5, long r7) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d(b).p("function_id", "watchme_btn_click").p("opposite_uid", String.valueOf(r5)).p("diff_time", String.valueOf(kotlin.math.a.a(((System.currentTimeMillis() / ((long) 1000)) - r7) / ((double) BuildConfig.VERSION_CODE)))));
    }

    public final void k(int r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d(b).p("function_id", "watchme_list_show").p("num", String.valueOf(r4)));
    }

    public final void l() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d(b).p("function_id", "watchme_list_null_click"));
    }

    public final void m(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "pressType");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d(b).p("function_id", "watchme_account_press_click").p("press_type", r4));
    }

    public final void n() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d(c).p("function_id", "whatchme_sysmsg_show"));
    }

    public final void o(long r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d(b).p("function_id", "watchme_visitor_click").p("opposite_uid", String.valueOf(r4)));
    }
}
