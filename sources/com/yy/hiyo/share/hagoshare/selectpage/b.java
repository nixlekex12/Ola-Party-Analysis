package com.yy.hiyo.share.hagoshare.selectpage;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    public static /* synthetic */ void e(b r1, String r2, String r3, String r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = null;
    L6:
        if ((r5 & 2) == 0) goto L8;
        r3 = null;
    L8:
        r1.d(r2, r3, r4);
    }

    public static /* synthetic */ void i(b r1, String r2, String r3, String r4, int r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = null;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r3 = null;
    L9:
        if ((r6 & 4) == 0) goto L11;
        r4 = null;
    L11:
        r1.h(r2, r3, r4, r5);
    }

    private final void m(String r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035569").p("function_id", r3));
    }

    public final void a(int r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "select_channel_ok_click").p("hago_share_enter", String.valueOf(r4)));
    }

    public final void b(int r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "select_contacter_ok_click").p("hago_share_enter", String.valueOf(r4)));
    }

    public final void c(int r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_share_cancel_click").p("hago_share_enter", String.valueOf(r4)));
    }

    public final void d(@Nullable String r3, @Nullable String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "location");
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_share_click");
        if (r3 == null) goto L5;
        r6.p("room_id", r3);
    L5:
        if (r4 == null) goto L7;
        r6.p("share_content_id", r4);
    L7:
        r6.p("share_location", com.yy.hiyo.channel.cbase.channelhiido.a.a.h0());
        i.O(r6);
    }

    public final void f(int r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_share_pg_show").p("hago_share_enter", String.valueOf(r4)));
    }

    public final void g(int r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_share_sure_pop_show").p("hago_share_enter", String.valueOf(r4)));
    }

    public final void h(@Nullable String r4, @Nullable String r5, @Nullable String r6, int r7) {
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_share_sure_click").p("hago_share_enter", String.valueOf(r7));
        if (r4 == null) goto L5;
        r8.p("roomid", r4);
    L5:
        if (r5 == null) goto L7;
        r8.p("share_content_id", r5);
    L7:
        if (r6 == null) goto L9;
        r8.p("share_content_type", r6);
    L9:
        i.O(r8);
    }

    public final void j(int r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "recently_ dialogue_click").p("hago_share_enter", String.valueOf(r4)));
    }

    public final void k(int r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "select_channel_click").p("hago_share_enter", String.valueOf(r4)));
    }

    public final void l(int r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "select_contacter_click").p("hago_share_enter", String.valueOf(r4)));
    }

    public final void n() {
        m("jump_share");
    }

    public final void o() {
        m("clickfriend_back");
    }

    public final void p() {
        m("jump_submit");
    }

    public final void q() {
        m("jump_showfriend");
    }
}
