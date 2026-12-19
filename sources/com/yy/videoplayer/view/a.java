package com.yy.videoplayer.view;

import android.graphics.Bitmap;
import com.yy.videoplayer.utils.n;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    public int a;
    public e[] b;
    public Bitmap c;
    public e d;

    public a(int r1) {
        this.a = r1;
        this.b = new e[r1];
    }

    public static void a(e r3, e r4) {
        if (r3 == null) goto L7;
        if (r4 == null) goto L7;
        r4.a = r3.a;
        r4.b = r3.b;
        r4.c = r3.c;
        r4.d = r3.d;
        r4.e = r3.e;
        return;
    L7:
        n.e(null, "[Render  ]", "clonePosition src:" + r3 + " dst:" + r4);
    }
}
