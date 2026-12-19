package com.yy.hiyo.driftbottle;

import biz.ESexType;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    @NotNull
    public static final c a = null;

    static {
        a = new c();
    }

    private c() {
    }

    private final com.yy.yylite.commonbase.hiido.a e() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60131780");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .eventId(EVENT_ID)");
        return r0;
    }

    public final void a() {
        i.O(e().p("function_id", "match_tool_entrance_filter_click").p("tool_name", "4"));
    }

    public final void b(int r4) {
        if (r4 != ESexType.ESTMale.getValue()) goto L6;
        int r5 = 1;
    L9:
        i.O(e().p("function_id", "match_tool_entrance_ok_click").p("tool_name", "4").p("gender_filter", String.valueOf(r5)));
        return;
    L6:
        if (r4 != ESexType.ESTFemale.getValue()) goto L8;
        r5 = 2;
        goto L9
    L8:
        r5 = 3;
        goto L9
    }

    public final void c(int r4, int r5) {
        i.O(e().p("function_id", "paper_airplane_unread_click").p("unread_number_of_people", String.valueOf(r4)).p("unread_jump_type", String.valueOf(r5)));
    }

    public final void d(int r4) {
        i.O(e().p("function_id", "take_off_click").p("user_state", String.valueOf(r4)));
    }

    public final void f() {
        i.O(e().p("function_id", "paper_airplane_show"));
    }

    public final void g(int r4) {
        i.O(e().p("function_id", "paper_airplane_unread_show").p("unread_number_of_people", String.valueOf(r4)));
    }

    public final void h() {
        i.O(e().p("function_id", "take_off_show"));
    }
}
