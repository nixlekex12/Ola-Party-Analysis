package com.yy.hiyo.gamelist.home.statistics;

import android.graphics.Rect;
import android.view.View;
import com.yy.base.env.l;
import com.yy.base.utils.w0;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {
    private final Rect a;
    private Rect b;

    public b() {
        this.a = new Rect();
    }

    private static com.yy.yylite.commonbase.hiido.a a(String r2, String r3) {
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", r2).p("module_id", r3);
        if (l.v0() == false) goto L5;
        String r5 = "1";
    L7:
        return r4.p("mode_key", r5);
    L5:
        r5 = "2";
        goto L7
    }

    private Rect b() {
        if (this.b != null) goto L6;
        this.b = new Rect(0, w0.d(50.0f), w0.i(), w0.f() - w0.d(40.0f));
    L6:
        return this.b;
    }

    private static void d(com.yy.yylite.commonbase.hiido.a r0) {
        com.yy.yylite.commonbase.hiido.i.O(r0);
    }

    public static void e(String r1, String r2) {
        boolean r0 = com.yy.base.g.a;
        d(a(r1, r2));
    }

    public boolean c(View r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (r4.isShown() == true) goto L9;
        return false;
    L9:
        if (r4.getGlobalVisibleRect(this.a) == true) goto L11;
        return false;
    L11:
        if (b().contains(this.a) == true) goto L13;
        return false;
    L13:
        if (this.a.width() > 0) goto L15;
        return false;
    L15:
        if (this.a.width() == r4.getMeasuredWidth()) goto L17;
        return false;
    L17:
        if (this.a.height() > 0) goto L19;
        return false;
    L19:
        if (this.a.height() != r4.getMeasuredHeight()) goto L27;
        return true;
    L27:
        return false;
    }

    public void f(String r2, String r3, String r4, Map<String, String> r5) {
        d(a("list_more_but_show", r2).p("number_module_id", r3).p("more_location", r4).q(r5));
    }

    public void g(String r2, String r3, String r4, Map<String, String> r5) {
        d(a("list_more_but_click", r2).p("number_module_id", r3).p("more_location", r4).q(r5));
    }
}
