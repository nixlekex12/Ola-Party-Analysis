package com.yy.hiyo.user.profile;

/* JADX INFO: loaded from: classes9.dex */
public class k2 {
    public static void a(long r3, String r5) {
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").e("avatar_head_click").p("avatar_type", r5);
        if (r3 != com.yy.appbase.account.b.n()) goto L5;
        String r4 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r6.p("user_status_type", r4));
        return;
    L5:
        r4 = "2";
        goto L6
    }

    public static void b(String r2) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", r2));
    }

    public static void c(String r2, String r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", r2).p("other_uid", r3));
    }

    public static void d() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "olaparty_personal_rating_page_click_back").p("user_uid", String.valueOf(com.yy.appbase.account.b.n())));
    }

    public static void e(String r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "olaparty_personal_rating_page_show").p("user_uid", String.valueOf(com.yy.appbase.account.b.n())).p("upstream_source", r3));
    }

    public static void f(String r2) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", r2));
    }

    public static void g(int r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_edit_click").p("edit_type", r3 + ""));
    }

    public static void h(int r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_edit_return").p("edit_type", r3 + ""));
    }

    public static void i(int r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_edit_confirm").p("edit_type", r3 + ""));
    }

    public static void j(int r3, boolean r4) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "information_show").p("information_type", r3 + "");
        if (r4 == false) goto L5;
        String r6 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r5.p("subject_object_status", r6));
        return;
    L5:
        r6 = "2";
        goto L6
    }

    public static void k(int r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "lable_edit_confirm").p("num", r3 + ""));
    }

    public static void l(String r2, Long r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", r2).p("visit_uid", r3 + ""));
    }

    public static void m(int r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_photo_add_success").p("num", r3 + ""));
    }

    public static void n(int r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "click_ok_edit_confirm").p("num", r3 + ""));
    }

    public static void o(boolean r2, String r3) {
        String r0 = "function_id";
        if (r2 == false) goto L5;
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_popup_save");
        String r5 = r3 + "";
        r0 = "edit_type";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r4.p(r0, r5));
        return;
    L5:
        r4 = com.yy.yylite.commonbase.hiido.a.o().d("20042169");
        r5 = "profile_popup_unsave";
        goto L6
    }

    public static void p(int r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_save_popup_show").p("touch_source", r3 + ""));
    }

    public static void q(int r3, int r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "sex_popup_choose").p("show_source", r3 + "").p("popup_type", r4 + ""));
    }

    public static void r(int r3, int r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "sex_popup_confirm").p("show_source", r3 + "").p("popup_type", r4 + ""));
    }

    public static void s(int r3, int r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "sex_popup_show").p("show_source", r3 + "").p("popup_type", r4 + ""));
    }

    public static void t(String r2, int r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", r2).p("subject_object_status", r3 + ""));
    }

    public static void u(String r2, int r3, int r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", r2).p("subject_object_status", r3 + "").p("guest_profile_picture", r4 + ""));
    }
}
