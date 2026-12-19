package com.yy.hiyo.relation.hiido;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes9.dex */
public final class a {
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

    public static void e() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "fans_data_click").p("mode_key", String.valueOf(2)));
    }

    public static void f() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "fans_list_show").p("mode_key", String.valueOf(2)));
    }

    public static void g(long r0, String r2, int r3) {
        i.O(a(r0, r2, r3));
    }

    public static void h() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_data_click").p("mode_key", String.valueOf(2)));
    }

    public static void i() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_list_show").p("mode_key", String.valueOf(2)));
    }

    public static void j(long r5, String r7, int r8) {
        String r0 = c(r7);
        int r1 = d(r7);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "no_follow_cancel_click").p("follow_uid", "" + r5).p("room_id", r7).p("follow_enter_type", "" + r8).p("mode_key", String.valueOf(2)).p("user_role", String.valueOf(r1)).p("gid", r0));
    }

    public static void k(long r5, String r7, int r8) {
        String r0 = c(r7);
        int r1 = d(r7);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "no_follow_click").p("follow_uid", "" + r5).p("room_id", r7).p("follow_enter_type", "" + r8).p("mode_key", String.valueOf(2)).p("gid", r0).p("user_role", String.valueOf(r1)));
    }

    public static void l(long r5, String r7, int r8) {
        String r0 = c(r7);
        int r1 = d(r7);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "no_follow_ok_click").p("follow_uid", "" + r5).p("room_id", r7).p("follow_enter_type", "" + r8).p("user_role", String.valueOf(r1)).p("mode_key", String.valueOf(2)).p("gid", r0));
    }

    public static void m() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "no_follow_pop").p("mode_key", String.valueOf(2)));
    }
}
