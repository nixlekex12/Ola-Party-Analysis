package com.yy.hiyo.im.base;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class p {

    @NotNull
    public static final p a = null;

    static {
        a = new p();
    }

    private p() {
    }

    private final com.yy.yylite.commonbase.hiido.a a() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20035553");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(EVENT_ID)");
        return r0;
    }

    private final String b(boolean r1) {
        if (r1 == false) goto L4;
        return "2";
    L4:
        return "1";
    }

    public final void c(@Nullable String r4, @Nullable String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "accountType");
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "official_msg_back_click").p("gid", r4).p("msg_id", r5).p("account_type", r6));
    }

    public final void d(@Nullable String r4, @Nullable String r5, @NotNull String r6, boolean r7, int r8, int r9, int r10) {
        Intrinsics.checkNotNullParameter(r6, "accountType");
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "official_msg_click").p("gid", r4).p("msg_id", r5).p("account_type", r6).p("display_type", b(r7)).p("msg_display_page", "" + r8).p("msg_click_open_type", "" + r9).p("message_uit_amount_unread", "" + r10));
    }

    public final void e(@Nullable String r4, @Nullable String r5, @NotNull String r6, boolean r7, int r8, int r9, int r10) {
        Intrinsics.checkNotNullParameter(r6, "accountType");
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "official_msg_show").p("gid", r4).p("msg_id", r5).p("account_type", r6).p("display_type", b(r7)).p("msg_display_page", "" + r8).p("msg_click_open_type", "" + r9).p("message_uit_amount_unread", "" + r10));
    }

    public final void f(@Nullable String r4, @Nullable String r5, @NotNull String r6, boolean r7, int r8) {
        Intrinsics.checkNotNullParameter(r6, "accountType");
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "official_msg_up").p("gid", r4).p("msg_id", r5).p("account_type", r6).p("display_type", b(r7)).p("msg_click_open_type", "" + r8));
    }
}
