package com.yy.hiyo.relation.base.symbol;

import com.yy.appbase.extensions.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final com.yy.yylite.commonbase.hiido.a a() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .eventId(EVENT_ID)");
        return r0;
    }

    public final void b(long r4) {
        com.yy.yylite.commonbase.hiido.a r5 = a().p("function_id", "friend_icon_pop_show").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("other_uid", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…her_uid\", uid.toString())");
        e.b(r5);
    }

    public final void c(long r4, int r6, int r7) {
        com.yy.yylite.commonbase.hiido.a r5 = a().p("function_id", "friend_icon_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("other_uid", String.valueOf(r4)).p("task_id", String.valueOf(r6)).p("level_id", String.valueOf(r7));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…el_id\", level.toString())");
        e.b(r5);
    }

    public final void d(long r4, int r6, int r7) {
        com.yy.yylite.commonbase.hiido.a r5 = a().p("function_id", "friend_icon_show").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("other_uid", String.valueOf(r4)).p("task_id", String.valueOf(r6)).p("level_id", String.valueOf(r7));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…el_id\", level.toString())");
        e.b(r5);
    }

    public final void e(long r4) {
        com.yy.yylite.commonbase.hiido.a r5 = a().p("function_id", "friend_icon_pop_know_more_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("other_uid", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…her_uid\", uid.toString())");
        e.b(r5);
    }

    public final void f(long r4) {
        com.yy.yylite.commonbase.hiido.a r5 = a().p("function_id", "friend_icon_pop_go_chat_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("other_uid", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…her_uid\", uid.toString())");
        e.b(r5);
    }

    public final void g(long r4) {
        com.yy.yylite.commonbase.hiido.a r5 = a().p("function_id", "friend_icon_show_guide_pop_show").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("other_uid", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event()\n            .put…her_uid\", uid.toString())");
        e.b(r5);
    }

    public final void h() {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "friend_icon_show_guide_pop_know_it_click").p("uid", String.valueOf(com.yy.appbase.account.b.n()));
        Intrinsics.checkNotNullExpressionValue(r0, "event()\n            .put…Util.getUid().toString())");
        e.b(r0);
    }
}
