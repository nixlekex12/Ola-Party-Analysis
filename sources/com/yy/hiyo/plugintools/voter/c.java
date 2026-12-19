package com.yy.hiyo.plugintools.voter;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    @NotNull
    public static final c a = null;

    static {
        a = new c();
    }

    private c() {
    }

    private final com.yy.yylite.commonbase.hiido.a s(String r2) {
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "obtain().eventId(eventId)");
        return r3;
    }

    public final void A(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "dimond_vote_choose_pop_show").p("gid", r4));
    }

    public final void B(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "dimond_vote_choose_click").p("gid", r4));
    }

    public final void C(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "dimond_vote_panel_show").p("gid", r4));
    }

    public final void D(@Nullable String r4, @Nullable String r5) {
        i.O(s("20028823").p("function_id", "early_end_click").p("gid", r4).p("start_status", r5));
    }

    public final void E(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "vote_more_click").p("gid", r4));
    }

    public final void F(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "free_vote_confirm_click").p("gid", r4));
    }

    public final void G(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "free_vote_choose_click").p("gid", r4));
    }

    public final void H(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "free_vote_panel_show").p("gid", r4));
    }

    public final void I(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "gift_vote_choose_click").p("gid", r4));
    }

    public final void J(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "gift_vote_panel_show").p("gid", r4));
    }

    public final void K(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "vote_set_more_click").p("gid", r4));
    }

    public final void a(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "add_matter_click").p("gid", r4));
    }

    public final void b(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "count_method_choose_click").p("gid", r4));
    }

    public final void c(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "count_method_confirm_click").p("gid", r4));
    }

    public final void d(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "delete_matter_click").p("gid", r4));
    }

    public final void e(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "dimond_vote_click").p("gid", r4));
    }

    public final void f(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "free_vote_click").p("gid", r4));
    }

    public final void g(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "gift_vote_click").p("gid", r4));
    }

    public final void h(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "multiple_choice_open_click").p("gid", r4));
    }

    public final void i(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "quick_choose_mic_buttom_click").p("gid", r4));
    }

    public final void j(@Nullable String r4, int r5) {
        i.O(s("20028823").p("function_id", "start_vote_click").p("gid", r4).p("start_status", String.valueOf(r5)));
    }

    public final void k(@Nullable String r4, int r5) {
        i.O(s("20028823").p("function_id", "vote_choose_confirm_click").p("gid", r4).p("number", String.valueOf(r5)));
    }

    public final void l(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "vote_matter_click").p("gid", r4));
    }

    public final void m(@Nullable String r4, int r5) {
        i.O(s("20028823").p("function_id", "vote_mode_choose_click").p("gid", r4).p("vote_mode", String.valueOf(r5)));
    }

    public final void n(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "vote_mode_confirm_click").p("gid", r4));
    }

    public final void o(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "vote_people_click").p("gid", r4));
    }

    public final void p(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "vote_time_choose_click").p("gid", r4));
    }

    public final void q(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "vote_time_confirm_click").p("gid", r4));
    }

    public final void r(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "voter_choose_click").p("gid", r4));
    }

    public final void t(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "count_method_page_show").p("gid", r4));
    }

    public final void u(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "vote_mode_choose_show").p("gid", r4));
    }

    public final void v(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "vote_set_page_show").p("gid", r4));
    }

    public final void w(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "vote_time_page_show").p("gid", r4));
    }

    public final void x(@Nullable String r4) {
        i.O(s("20028823").p("function_id", "voter_choose_page_show").p("gid", r4));
    }

    public final void y(@Nullable String r4, @Nullable String r5) {
        i.O(s("20028823").p("function_id", "end_click").p("gid", r4).p("start_status", r5));
    }

    public final void z(@Nullable String r4, @Nullable String r5, long r6) {
        i.O(s("20028823").p("function_id", "dimond_vote_confirm_click").p("gid", r4).p("start_status", r5).p("number", String.valueOf(r6)));
    }
}
