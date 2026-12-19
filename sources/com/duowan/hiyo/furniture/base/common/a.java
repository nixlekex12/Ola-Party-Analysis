package com.duowan.hiyo.furniture.base.common;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final com.yy.yylite.commonbase.hiido.a a() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60131091");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(\"60131091\")");
        return r0;
    }

    public final void b() {
        i.O(a().p("function_id", "decorate_card_charge_click"));
    }

    public final void c() {
        i.O(a().p("function_id", "decorate_poo_purchase_click"));
    }

    public final void d() {
        i.O(a().p("function_id", "decorate_pop_show"));
    }

    public final void e() {
        i.O(a().p("function_id", "upgrade_notice_show"));
    }

    public final void f() {
        i.O(a().p("function_id", "decorate_pop_cystal_click"));
    }

    public final void g() {
        i.O(a().p("function_id", "scene_update_click"));
    }

    public final void h() {
        i.O(a().p("function_id", "upgrade_guide_click"));
    }

    public final void i() {
        i.O(a().p("function_id", "upgrade_guide_show"));
    }

    public final void j() {
        i.O(a().p("function_id", "upgrade_guide_get_click"));
    }

    public final void k() {
        i.O(a().p("function_id", "proflie_scene_decorate_click"));
    }

    public final void l() {
        i.O(a().p("function_id", "room_scene_decorate_click"));
    }

    public final void m(int r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "themeId");
        i.O(a().p("function_id", "scene_decorate_page_show").p("dec_source", String.valueOf(r4)).p("gid", r5));
    }

    public final void n() {
        i.O(a().p("function_id", "speedup_no_click"));
    }

    public final void o() {
        i.O(a().p("function_id", "speedup_comfirm_show"));
    }

    public final void p() {
        i.O(a().p("function_id", "speedup_yes_click"));
    }

    public final void q() {
        i.O(a().p("function_id", "upgrade_pop_show"));
    }

    public final void r(@NotNull String r5, long r6, int r8, int r9) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(a().p("function_id", "upgrade_notice_speedup_click").p("gid", r5).p("dec_name", String.valueOf(r6)).p("grade", String.valueOf(r8)).p("click_grade", String.valueOf(r9)));
    }

    public final void s(@NotNull String r5, long r6, int r8, int r9) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(a().p("function_id", "upgrade_picture_click").p("gid", r5).p("dec_name", String.valueOf(r6)).p("grade", String.valueOf(r8)).p("click_grade", String.valueOf(r9)));
    }

    public final void t(@NotNull String r5, long r6, int r8, int r9) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(a().p("function_id", "upgrade_pop_speedup_click").p("gid", r5).p("dec_name", String.valueOf(r6)).p("grade", String.valueOf(r8)).p("click_grade", String.valueOf(r9)));
    }

    public final void u(@NotNull String r5, long r6, int r8, int r9) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(a().p("function_id", "upgrade_pop_unlock_click").p("gid", r5).p("dec_name", String.valueOf(r6)).p("grade", String.valueOf(r8)).p("click_grade", String.valueOf(r9)));
    }

    public final void v(@NotNull String r5, long r6, int r8, int r9) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(a().p("function_id", "upgrade_pop_up_click").p("gid", r5).p("dec_name", String.valueOf(r6)).p("grade", String.valueOf(r8)).p("click_grade", String.valueOf(r9)));
    }

    public final void w(@NotNull String r5, long r6, int r8, int r9) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(a().p("function_id", "upgrade_pop_use_click").p("gid", r5).p("dec_name", String.valueOf(r6)).p("grade", String.valueOf(r8)).p("click_grade", String.valueOf(r9)));
    }

    public final void x(@NotNull String r5, long r6, int r8, int r9) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(a().p("function_id", "upgrade_pop_using_click").p("gid", r5).p("dec_name", String.valueOf(r6)).p("grade", String.valueOf(r8)).p("click_grade", String.valueOf(r9)));
    }

    public final void y(@NotNull String r5, long r6) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(a().p("function_id", "upgrade_tab_click").p("gid", r5).p("dec_name", String.valueOf(r6)));
    }
}
