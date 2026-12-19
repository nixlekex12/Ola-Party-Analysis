package com.yy.hiyo.gamelist.home.ui;

import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes8.dex */
public class k {
    private static int a;
    private static int b;

    public static int a() {
        if (b != 0) goto L6;
        b = (int) ((d() - w0.d(50.0f)) / 3.0f);
    L6:
        return b;
    }

    public static int b() {
        return x0.b(R.color.color_bbbbbb);
    }

    public static int c() {
        return x0.d(R.dimen.game_num_size);
    }

    public static int d() {
        if (a > 0) goto L6;
        a = Math.min(w0.j(com.yy.base.g.b), w0.g(com.yy.base.g.b));
    L6:
        return a;
    }
}
