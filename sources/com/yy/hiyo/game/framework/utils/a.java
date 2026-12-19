package com.yy.hiyo.game.framework.utils;

import com.yy.yylite.commonbase.hiido.i;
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

    public final void a(boolean r2, boolean r3) {
        if (r2 == false) goto L6;
        if (r3 == true) goto L5;
        String r4 = "accept_click";
    L7:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60128938").p("function_id", r4));
        return;
    L5:
        r4 = "time_out_accept";
        goto L7
    L6:
        r4 = "refuse_click";
        goto L7
    }

    public final void b() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60128938").p("function_id", "invite_cancel"));
    }

    public final void c() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60128938").p("function_id", "game_cancel_click"));
    }

    public final void d() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60128938").p("function_id", "page_pk_invite_show"));
    }

    public final void e() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60128938").p("function_id", "game_start"));
    }

    public final void f() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60128938").p("function_id", "page_match_sucess_show"));
    }

    public final void g() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60128938").p("function_id", "match_cancel_click"));
    }

    public final void h() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60128938").p("function_id", "match_cancel"));
    }
}
