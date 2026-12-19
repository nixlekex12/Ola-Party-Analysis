package com.hago.android.discover;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class o {

    @NotNull
    public static final o a = null;

    static {
        a = new o();
    }

    private o() {
    }

    private final com.yy.yylite.commonbase.hiido.a a() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60131006");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(EVENT_ID)");
        return r0;
    }

    public final void b(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "act_operation_click").p("act_id", String.valueOf(r4)));
    }

    public final void c() {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "charm_list_entrance_click"));
    }

    public final void d() {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "contribution_list_entrance_click"));
    }

    public final void e(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "guesslike_recommend_pg_show").p("ent_type", String.valueOf(r4)));
    }

    public final void f(long r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "discover_front_page_show").p("duration", String.valueOf(r4)));
    }

    public final void g(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "game_master_personal_info_area_click").p("master_id", String.valueOf(r4)));
    }

    public final void h(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "game_master_skip_area_click").p("master_id", String.valueOf(r4)));
    }

    public final void i(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "front_pg_game_distribute_master_pg_show").p("master_id", String.valueOf(r4)));
    }

    public final void j(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "karaok_master_personal_info_area_click").p("master_id", String.valueOf(r4)));
    }

    public final void k(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "karaok_master_skip_area_click").p("master_id", String.valueOf(r4)));
    }

    public final void l(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "front_pg_karaok_distribute_master_pg_show").p("master_id", String.valueOf(r4)));
    }

    public final void m(int r4, long r5) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "distribute_center_pg_show").p("game_type", String.valueOf(r4)).p("duration", String.valueOf(r5)));
    }

    public final void n(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "distribute_center_top_tab_click").p("game_type_v2", String.valueOf(r4)));
    }

    public final void o(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "more_master_click").p("game_type", String.valueOf(r4)));
    }

    public final void p() {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "game_master_entrance_click"));
    }

    public final void q() {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "guesslike_nearby_button_click"));
    }

    public final void r(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "party_master_personal_info_area_click").p("master_id", String.valueOf(r4)));
    }

    public final void s(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "party_master_skip_area_click").p("master_id", String.valueOf(r4)));
    }

    public final void t(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "front_pg_party_distribute_master_pg_show").p("master_id", String.valueOf(r4)));
    }

    public final void u(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "top_list_entrance_click").p("game_type", String.valueOf(r4)));
    }

    public final void v() {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "guesslike_recommend_button_click"));
    }

    public final void w() {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "search_entrance_click"));
    }
}
