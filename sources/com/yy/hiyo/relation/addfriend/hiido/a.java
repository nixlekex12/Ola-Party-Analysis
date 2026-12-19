package com.yy.hiyo.relation.addfriend.hiido;

import com.yy.yylite.commonbase.hiido.i;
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
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60086380");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(EVENT_ID)");
        return r0;
    }

    public final void b(boolean r5, boolean r6, boolean r7, int r8) {
        com.yy.yylite.commonbase.hiido.a r0 = a().p("function_id", "add_new_friends_page_show");
        String r1 = "1";
        if (r5 == false) goto L5;
        String r9 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r10 = r0.p("if_mobile_contacts_authorization", r9);
        if (r6 == false) goto L9;
        String r11 = "1";
    L10:
        com.yy.yylite.commonbase.hiido.a r12 = r10.p("if_facebook_authorization", r11);
        if (r7 == true) goto L14;
        r1 = "0";
    L14:
        i.O(r12.p("if_zalo_authorization", r1).p("add_new_friend_source", String.valueOf(r8)));
        return;
    L9:
        r11 = "0";
        goto L10
    L5:
        r9 = "0";
        goto L6
    }

    public final void c() {
        i.O(a().p("function_id", "facebook_avatar_click"));
    }

    public final void d() {
        i.O(a().p("function_id", "facebook_click"));
    }

    public final void e(int r4, int r5) {
        i.O(a().p("function_id", "facebook_friends_page_show").p("get_friend_num", String.valueOf(r4)).p("show_user_num", String.valueOf(r5)));
    }

    public final void f(long r4, int r6) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_click").p("follow_uid", String.valueOf(r4)).p("follow_enter_type", String.valueOf(r6)));
    }

    public final void g() {
        i.O(a().p("function_id", "mobile_contacts_user_avatar_click"));
    }

    public final void h() {
        i.O(a().p("function_id", "mobile_contacts_click"));
    }

    public final void i(int r4, int r5) {
        i.O(a().p("function_id", "mobile_contacts_friend_show").p("get_friend_num", String.valueOf(r4)).p("show_user_num", String.valueOf(r5)));
    }

    public final void j() {
        i.O(a().p("function_id", "zalo_user_avatar_click"));
    }

    public final void k() {
        i.O(a().p("function_id", "zalo_click"));
    }

    public final void l(int r4, int r5) {
        i.O(a().p("function_id", "zalo_friend_page_show").p("get_friend_num", String.valueOf(r4)).p("show_user_num", String.valueOf(r5)));
    }
}
