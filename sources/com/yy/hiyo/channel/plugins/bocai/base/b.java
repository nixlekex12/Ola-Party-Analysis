package com.yy.hiyo.channel.plugins.bocai.base;

/* JADX INFO: loaded from: classes7.dex */
public class b {
    private static com.yy.yylite.commonbase.hiido.a a(String r2) {
        return com.yy.yylite.commonbase.hiido.a.o().d("20032653").p("function_id", r2).p("mode_key", "2");
    }

    private static void b(com.yy.yylite.commonbase.hiido.a r0) {
        com.yy.yylite.commonbase.hiido.i.O(r0);
    }

    public static void c(String r2) {
        b(a("award_record_click").p("room_id", r2));
    }

    public static void d(String r2) {
        b(a("close_click").p("room_id", r2));
    }

    public static void e(String r2) {
        b(a("less_pop_buy_click").p("room_id", r2));
    }

    public static void f(String r2) {
        b(a("less_pop_show").p("room_id", r2));
    }

    public static void g(String r2) {
        b(a("ready_click").p("room_id", r2));
    }

    public static void h(String r2, String r3) {
        b(a("ready_result_back").p("room_id", r2).p("result_type", r3));
    }

    public static void i(String r2, int r3) {
        b(a("select_level_click").p("room_id", r2).p("amount", "" + r3));
    }

    public static void j(String r2) {
        b(a("start_click").p("room_id", r2));
    }
}
