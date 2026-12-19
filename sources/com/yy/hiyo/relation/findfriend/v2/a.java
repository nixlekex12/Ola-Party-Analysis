package com.yy.hiyo.relation.findfriend.v2;

import com.yy.yylite.commonbase.hiido.i;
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

    public final void a(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20025223").p("function_id", "find_contacts_click");
        if (r4 == false) goto L5;
        String r5 = "2";
    L6:
        i.O(r0.p("if_authorized", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void b(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20025223").p("function_id", "find_contacts_show");
        if (r4 == false) goto L5;
        String r5 = "2";
    L6:
        i.O(r0.p("if_authorized", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void c(long r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025223").p("function_id", "enter_button_click").p("re_uid", String.valueOf(r4)));
    }

    public final void d(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20025223").p("function_id", "find_facebook_show");
        if (r4 == false) goto L5;
        String r5 = "2";
    L6:
        i.O(r0.p("if_authorized", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void e(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20025223").p("function_id", "find_facebook_click");
        if (r4 == false) goto L5;
        String r5 = "2";
    L6:
        i.O(r0.p("if_authorized", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void f(long r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_click").p("follow_uid", String.valueOf(r4)).p("follow_enter_type", "22"));
    }

    public final void g() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025223").p("function_id", "authorized_play_with_friends_show"));
    }

    public final void h() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025223").p("function_id", "friends_list_show"));
    }

    public final void i() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025223").p("function_id", "invite_button_click"));
    }

    public final void j(long r4, boolean r6, boolean r7) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20025223").p("function_id", "play_button_click").p("re_uid", String.valueOf(r4));
        String r8 = "1";
        if (r6 == false) goto L5;
        String r9 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r10 = r5.p("user_status_online", r9);
        if (r7 == true) goto L10;
        r8 = "2";
    L10:
        i.O(r10.p("user_status_game", r8));
        return;
    L5:
        r9 = "2";
        goto L6
    }

    public final void k() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025223").p("function_id", "online_friends_click").p("page_id", "find_friends"));
    }

    public final void l() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025223").p("function_id", "share_link_click"));
    }

    public final void m() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025223").p("function_id", "share_link_show"));
    }

    public final void n(int r4, long r5, boolean r7, boolean r8, boolean r9, boolean r10, boolean r11, int r12) {
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20025223").p("function_id", "friends_user_show").p("num_id", String.valueOf(r4)).p("re_uid", String.valueOf(r5));
        String r13 = "1";
        if (r7 == false) goto L5;
        String r14 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r15 = r6.p("uid_type_hago", r14);
        if (r8 == false) goto L9;
        String r16 = "1";
    L10:
        com.yy.yylite.commonbase.hiido.a r17 = r15.p("uid_type_contacts", r16);
        if (r9 == false) goto L13;
        String r18 = "1";
    L14:
        com.yy.yylite.commonbase.hiido.a r19 = r17.p("uid_type_fb", r18);
        if (r10 == false) goto L17;
        String r20 = "1";
    L18:
        com.yy.yylite.commonbase.hiido.a r21 = r19.p("uid_type_zalo", r20);
        if (r11 == true) goto L22;
        r13 = "2";
    L22:
        i.O(r21.p("uid_type_follow", r13).p("user_status", String.valueOf(r12)));
        return;
    L17:
        r20 = "2";
        goto L18
    L13:
        r18 = "2";
        goto L14
    L9:
        r16 = "2";
        goto L10
    L5:
        r14 = "2";
        goto L6
    }

    public final void o(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20025223").p("function_id", "find_zalo_click");
        if (r4 == false) goto L5;
        String r5 = "2";
    L6:
        i.O(r0.p("if_authorized", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void p(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20025223").p("function_id", "find_zalo_show");
        if (r4 == false) goto L5;
        String r5 = "2";
    L6:
        i.O(r0.p("if_authorized", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }
}
