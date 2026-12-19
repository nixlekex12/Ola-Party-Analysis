package com.yy.hiyo.channel.base.hiido;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    private static com.yy.yylite.commonbase.hiido.a a(long r5, String r7, int r8) {
        String r0 = c(r7);
        int r1 = d(r7);
        return com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_click").p("follow_uid", "" + r5).p("room_id", r7).p("follow_enter_type", "" + r8).p("mode_key", String.valueOf(2)).p("user_role", String.valueOf(r1)).p("gid", r0);
    }

    private static String b(j r2) {
        if (r2 != null) goto L5;
        return "";
    L5:
        if (r2.R2() == null) goto L16;
        ChannelPluginData r3 = r2.R2().yf();
        if (r3 != null) goto L11;
        return "";
    L11:
        if (r3.getPluginId() != null) goto L14;
        return "";
    L14:
        return r3.getPluginId();
    L16:
        return "";
    }

    private static String c(String r2) {
        return b(((l) ServiceManagerProxy.d().U(l.class)).tm(r2));
    }

    private static int d(String r2) {
        j r3 = ((l) ServiceManagerProxy.d().U(l.class)).tm(r2);
        if (r3 != null) goto L7;
        return -1;
    L7:
        return r3.t3().d4();
    }

    public static void e(long r3, long r5, String r7) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "avatar_guided_click").p("user_uid", String.valueOf(r3)).p("clicked_uid", String.valueOf(r5)).p("room_id", r7));
    }

    public static void f(long r3, long r5, String r7) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "avatar_guided_show").p("user_uid", String.valueOf(r3)).p("clicked_uid", String.valueOf(r5)).p("room_id", r7));
    }

    public static void g() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "fans_list_click").p("mode_key", String.valueOf(2)));
    }

    public static void h(long r0, String r2, int r3, Map<String, String> r4) {
        com.yy.yylite.commonbase.hiido.a r1 = a(r0, r2, r3);
        if (r.g(r4) == true) goto L5;
        r1.q(r4);
    L5:
        i.O(r1);
    }

    public static void i(String r4) {
        int r0 = d(r4);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_list_click").p("mode_key", String.valueOf(2)).p("user_role", String.valueOf(r0)).p("room_id", r4));
    }

    public static void j(String r3, String r4, String r5) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "mini_teamup_card_click").p("room_id", r3).p("gid", r4).p("user_role", r5));
    }

    public static void k(String r3, String r4, String r5) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "mini_teamup_card_show").p("room_id", r3).p("gid", r4).p("user_role", r5));
    }

    public static void l() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_page_click").p("list_source", "2"));
    }

    public static void m(long r5, String r7, int r8) {
        String r0 = c(r7);
        int r1 = d(r7);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "no_follow_cancel_click").p("follow_uid", "" + r5).p("room_id", r7).p("follow_enter_type", "" + r8).p("mode_key", String.valueOf(2)).p("user_role", String.valueOf(r1)).p("gid", r0));
    }

    public static void n(long r5, String r7, int r8, String r9, String r10) {
        String r0 = c(r7);
        int r1 = d(r7);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "no_follow_click").p("follow_uid", "" + r5).p("room_id", r7).p("follow_enter_type", "" + r8).p("mode_key", String.valueOf(2)).p("gid", r0).p("user_role", String.valueOf(r1)).p("token", r9).p("post_pg_source", r10));
    }

    public static void o(long r5, String r7, int r8, String r9, String r10) {
        String r0 = c(r7);
        int r1 = d(r7);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "no_follow_ok_click").p("follow_uid", "" + r5).p("room_id", r7).p("follow_enter_type", "" + r8).p("user_role", String.valueOf(r1)).p("mode_key", String.valueOf(2)).p("gid", r0).p("token", r9).p("post_pg_source", r10));
    }

    public static void p() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "no_follow_pop").p("mode_key", String.valueOf(2)));
    }
}
