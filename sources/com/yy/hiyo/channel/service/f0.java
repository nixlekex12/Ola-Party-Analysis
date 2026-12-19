package com.yy.hiyo.channel.service;

/* JADX INFO: loaded from: classes7.dex */
public class f0 {
    public static void a(String r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033111").p("function_id", "set_model_click").p("set_panel_model_id", "6").p("room_id", r3));
    }

    public static void b(String r3, int r4) {
        if (r4 != 1) goto L6;
        String r5 = "1";
    L9:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033111").p("function_id", "set_join_group_click").p("join_group_type", r5).p("room_id", r3));
        return;
    L6:
        if (r4 != 2) goto L8;
        r5 = "2";
        goto L9
    L8:
        r5 = "";
        goto L9
    }

    public static void c(String r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033111").p("function_id", "set_model_click").p("set_panel_model_id", "1").p("room_id", r3));
    }

    public static void d(String r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033111").p("function_id", "set_model_click").p("set_panel_model_id", "2").p("room_id", r3));
    }

    public static void e(String r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033111").p("function_id", "set_model_click").p("set_panel_model_id", "7").p("room_id", r3));
    }

    public static void f(String r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033111").p("function_id", "set_model_click").p("set_panel_model_id", "8").p("room_id", r3));
    }

    public static void g(String r3, int r4) {
        if (r4 != 2) goto L6;
        String r5 = "1";
    L9:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033111").p("function_id", "set_speak_click").p("speak_type", r5).p("room_id", r3));
        return;
    L6:
        if (r4 != 3) goto L8;
        r5 = "2";
        goto L9
    L8:
        r5 = "";
        goto L9
    }

    public static void h(String r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033111").p("function_id", "set_model_click").p("set_panel_model_id", "3").p("room_id", r3));
    }
}
