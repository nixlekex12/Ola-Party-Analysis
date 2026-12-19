package com.yy.hiyo.plugintools.bomb;

import com.yy.hiyo.plugintools.base.bomb.PLAYTYPE;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    @NotNull
    public static final c a = null;

    static {
        a = new c();
    }

    private c() {
    }

    private final com.yy.yylite.commonbase.hiido.a c(String r2) {
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "obtain().eventId(eventId)");
        return r3;
    }

    public final void a() {
        i.O(c("20028823").p("function_id", "guess_choose_all_click"));
    }

    public final void b() {
        i.O(c("20028823").p("function_id", "guess_set_panel_show"));
    }

    public final void d() {
        i.O(c("20028823").p("function_id", "500_click"));
    }

    public final void e() {
        i.O(c("20028823").p("function_id", "100_click"));
    }

    public final void f(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "micNum");
        i.O(c("20028823").p("function_id", "guess_choose_number_click").p("number", r4));
    }

    public final void g() {
        i.O(c("20028823").p("function_id", "number_type_click"));
    }

    public final void h(int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = c("20028823").p("function_id", "guess_panel_host");
        if (r4 != PLAYTYPE.WORD.getValue()) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("guess_type", r5));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void i(int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = c("20028823").p("function_id", "guess_panel_au");
        if (r4 != PLAYTYPE.WORD.getValue()) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("guess_type", r5));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void j(int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = c("20028823").p("function_id", "annouce_click");
        if (r4 != PLAYTYPE.WORD.getValue()) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("guess_type", r5));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void k(int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = c("20028823").p("function_id", "annouce_panel_comfirm_click");
        if (r4 != PLAYTYPE.WORD.getValue()) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("guess_type", r5));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void l(int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = c("20028823").p("function_id", "annouce_panel_choose_click");
        if (r4 != PLAYTYPE.WORD.getValue()) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("guess_type", r5));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void m(int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = c("20028823").p("function_id", "annouce_panel_show");
        if (r4 != PLAYTYPE.WORD.getValue()) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("guess_type", r5));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void n(int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = c("20028823").p("function_id", "annouce_panel_skip_click");
        if (r4 != PLAYTYPE.WORD.getValue()) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("guess_type", r5));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void o() {
        i.O(c("20028823").p("function_id", "bomb_list_icon_cilck"));
    }

    public final void p() {
        i.O(c("20028823").p("function_id", "bomb_list_panel_show"));
    }

    public final void q() {
        i.O(c("20028823").p("function_id", "word_click"));
    }

    public final void r() {
        i.O(c("20028823").p("function_id", "word_type_click"));
    }

    public final void s() {
        i.O(c("20028823").p("function_id", "word_type_panel_show"));
    }

    public final void t(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "status");
        com.yy.yylite.commonbase.hiido.a r6 = c("20028823").p("function_id", "guess_open_click").p("start_status", r4);
        if (r5 != PLAYTYPE.WORD.getValue()) goto L5;
        String r7 = "1";
    L6:
        i.O(r6.p("guess_type", r7));
        return;
    L5:
        r7 = "0";
        goto L6
    }

    public final void u() {
        i.O(c("20028823").p("function_id", "1000_click"));
    }

    public final void v() {
        i.O(c("20028823").p("function_id", "word_choose_panel_comfirm_click"));
    }

    public final void w() {
        i.O(c("20028823").p("function_id", "word_type_click"));
    }
}
