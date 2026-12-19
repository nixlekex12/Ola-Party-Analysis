package com.yy.hiyo.gamelist.desktopredpoint;

import com.yy.base.utils.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    @NotNull
    public static final i a = null;

    static {
        a = new i();
    }

    private i() {
    }

    public final void a(int r4, int r5, int r6, int r7) {
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20039423").p("function_id", "leave_red_point").p("red_points_im", String.valueOf(r4)).p("red_points_push", String.valueOf(r5)).p("red_points_auto", String.valueOf(r7)).p("red_points_middle_platform", String.valueOf(r6));
        if (r0.a(com.yy.base.g.b) == false) goto L5;
        String r9 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r8.p("is_notificate", r9).p("red_points_total", String.valueOf(r4 + r5)));
        return;
    L5:
        r9 = "0";
        goto L6
    }

    public final void b(int r4, int r5, int r6, int r7) {
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20039423").p("function_id", "start_up_red_point").p("start_up_type", String.valueOf(com.yy.base.env.l.R)).p("red_points_im", String.valueOf(r4)).p("red_points_push", String.valueOf(r5)).p("red_points_auto", String.valueOf(r7)).p("red_points_middle_platform", String.valueOf(r6)).p("red_points_total", String.valueOf(((r4 + r5) + r7) + r6));
        if (r0.a(com.yy.base.g.b) == false) goto L5;
        String r9 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r8.p("is_notificate", r9));
        return;
    L5:
        r9 = "0";
        goto L6
    }
}
