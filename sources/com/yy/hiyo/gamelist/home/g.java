package com.yy.hiyo.gamelist.home;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class g {
    private static final List<com.yy.hiyo.gamelist.home.adapter.item.d> a = null;

    static {
        a = new ArrayList();
    }

    public static void a(RecyclerView.a0 r0) {
    }

    private static void b(List<com.yy.hiyo.gamelist.home.adapter.item.d> r2) {
        if (com.yy.base.utils.r.f(r2) == false) goto L5;
        return;
    L5:
        List<com.yy.hiyo.gamelist.home.adapter.item.d> r1 = a;
        ArrayList r0 = new ArrayList(r1);
        r1.clear();
        r1.addAll(r2);
        r2.removeAll(r0);
        g(r2);
    }

    private static void c(RecyclerView r0, List<com.yy.hiyo.gamelist.home.adapter.item.d> r1, View r2) {
    }

    public static void d(RecyclerView r4, int r5) {
        if (r5 != 0) goto L9;
        LinearLayoutManager r6 = (LinearLayoutManager) r4.getLayoutManager();
        r6.findFirstVisibleItemPosition();
        int r0 = r6.getChildCount();
        ArrayList r1 = new ArrayList();
        int r2 = 0;
    L4:
        if (r2 >= r0) goto L6;
        c(r4, r1, r6.getChildAt(r2));
        r2 = r2 + 1;
        goto L4
    L6:
        b(r1);
        return;
    }

    private static void e(String r2, String r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025783").p("gid", r2).p("game_type", r3));
    }

    private static void f(com.yy.hiyo.gamelist.base.bean.d r1) {
        if ((r1 instanceof com.yy.hiyo.gamelist.home.adapter.item.d) == false) goto L6;
        e(((com.yy.hiyo.gamelist.home.adapter.item.d) r1).getId(), "1");
        return;
    }

    private static void g(List<com.yy.hiyo.gamelist.home.adapter.item.d> r1) {
        if (com.yy.base.utils.r.f(r1) == false) goto L5;
        return;
    L5:
        Iterator<com.yy.hiyo.gamelist.home.adapter.item.d> r2 = r1.iterator();
    L7:
        if (r2.hasNext() == false) goto L9;
        f(r2.next());
        goto L7
    }
}
