package com.yy.hiyo.plugintools.throwthunder;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class d {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    public final void a() {
        i.O(com.yy.hiyo.channel.cbase.channelhiido.a.a.J().p("function_id", "nopunish_choose_click"));
    }

    public final void b() {
        i.O(com.yy.hiyo.channel.cbase.channelhiido.a.a.J().p("function_id", "punish_choose_click"));
    }

    public final void c(int r4) {
        i.O(com.yy.hiyo.channel.cbase.channelhiido.a.a.J().p("function_id", "thunder_choose_click").p("number", String.valueOf(r4)));
    }

    public final void d() {
        i.O(com.yy.hiyo.channel.cbase.channelhiido.a.a.J().p("function_id", "thunder_choose_all_click"));
    }

    public final void e() {
        i.O(com.yy.hiyo.channel.cbase.channelhiido.a.a.J().p("function_id", "thunder_endplay_click"));
    }

    public final void f() {
        i.O(com.yy.hiyo.channel.cbase.channelhiido.a.a.J().p("function_id", "thunder_onemore_click"));
    }

    public final void g(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a.J().p("function_id", "thunder_owner_progress_click");
        if (r4 == false) goto L5;
        String r5 = "0";
    L6:
        i.O(r0.p("identity", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void h(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a.J().p("function_id", "thunder_owner_save_click");
        if (r4 == false) goto L5;
        String r5 = "0";
    L6:
        i.O(r0.p("identity", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void i(@NotNull String r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "source");
        com.yy.yylite.commonbase.hiido.a r1 = com.yy.hiyo.channel.cbase.channelhiido.a.a.J().p("function_id", "thunder_start_click");
        if (r6 == false) goto L5;
        String r7 = "0";
    L6:
        i.O(r1.p("start_status", r7).p("source", r5));
        return;
    L5:
        r7 = "1";
        goto L6
    }

    public final void j() {
        i.O(com.yy.hiyo.channel.cbase.channelhiido.a.a.J().p("function_id", "thunder_tool_endplay_click"));
    }

    public final void k() {
        i.O(com.yy.hiyo.channel.cbase.channelhiido.a.a.J().p("function_id", "thunder_countdown_show"));
    }

    public final void l() {
        i.O(com.yy.hiyo.channel.cbase.channelhiido.a.a.J().p("function_id", "thunder_gift_show"));
    }

    public final void m() {
        i.O(com.yy.hiyo.channel.cbase.channelhiido.a.a.J().p("function_id", "thunder_introduce_show"));
    }

    public final void n(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a.J().p("function_id", "thunder_loser_pop_show");
        if (r4 == false) goto L5;
        String r5 = "0";
    L6:
        i.O(r0.p("out_status", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void o(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a.J().p("function_id", "thunder_notloser_pop_show");
        if (r4 == false) goto L5;
        String r5 = "0";
    L6:
        i.O(r0.p("out_status", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void p(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a.J().p("function_id", "thunder_owner_panel_show");
        if (r4 == false) goto L5;
        String r5 = "0";
    L6:
        i.O(r0.p("identity", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void q(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a.J().p("function_id", "thunder_owner_progress_show");
        if (r4 == false) goto L5;
        String r5 = "0";
    L6:
        i.O(r0.p("identity", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void r() {
        i.O(com.yy.hiyo.channel.cbase.channelhiido.a.a.J().p("function_id", "thunder_panel_show"));
    }
}
