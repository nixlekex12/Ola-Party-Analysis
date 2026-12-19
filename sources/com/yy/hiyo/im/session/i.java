package com.yy.hiyo.im.session;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    @NotNull
    public static final i a = null;

    static {
        a = new i();
    }

    private i() {
    }

    public final void a(@Nullable String r4) {
        if (r4 == null) goto L5;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "manage_pop_delete_click").p("gid", r4).p("pop_trigger_type", "1"));
        return;
    }

    public final void b(@Nullable String r4) {
        if (r4 == null) goto L5;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "manage_pop_enter_game_click").p("gid", r4).p("pop_trigger_type", "1"));
        return;
    }

    public final void c(@Nullable String r4) {
        if (r4 == null) goto L5;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "manage_pop_feedback_click").p("gid", r4).p("pop_trigger_type", "1"));
        return;
    }

    public final void d(@Nullable String r5) {
        if (r5 != null) goto L4;
    L7:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L11;
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "manage_pop_show");
    L12:
        com.yy.yylite.commonbase.hiido.i.O(r6);
        return;
    L11:
        r6 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "manage_pop_show").p("gid", r5).p("pop_trigger_type", "1");
        goto L12
    L4:
        if (r5.length() == 0) goto L7;
        r0 = false;
        goto L9
    }

    public final void e() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "operate_guide_show"));
    }

    public final void f(@Nullable String r4) {
        if (r4 == null) goto L5;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "manage_pop_turnoff_notification_click").p("gid", r4).p("pop_trigger_type", "1"));
        return;
    }

    public final void g(@Nullable String r4) {
        if (r4 == null) goto L5;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "manage_pop_unfollow_click").p("gid", r4).p("pop_trigger_type", "1"));
        return;
    }
}
