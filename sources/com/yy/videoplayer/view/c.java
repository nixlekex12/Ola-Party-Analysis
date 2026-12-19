package com.yy.videoplayer.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.yy.videoplayer.decoder.VideoConstant;
import com.yy.videoplayer.utils.n;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes10.dex */
public class c {
    private ConcurrentHashMap<View, b> a;
    private Context b;
    private boolean c;

    public c() {
        this.a = new ConcurrentHashMap();
        this.b = null;
        this.c = false;
    }

    public View a(Context r3) {
        this.b = r3;
        b r0 = new b(r3);
        r0.H(this.c);
        View r4 = r0.l();
        this.a.put(r4, r0);
        n.e(this, "[Render  ]", "createView," + r4);
        return r4;
    }

    public Bitmap b(View r2, int r3) {
        if (this.a.get(r2) == null) goto L9;
        if (r3 >= 0) goto L8;
        return this.a.get(r2).r();
    L8:
        return this.a.get(r2).s(r3);
    L9:
        return null;
    }

    public int c(View r2, long r3, int r5) {
        if (this.a.get(r2) == null) goto L9;
        if (r5 < 0) goto L8;
        return this.a.get(r2).w(r3, r5);
    L8:
        return this.a.get(r2).v(r3);
    L9:
        return -1;
    }

    public int d(View r2, VideoConstant.MirrorMode r3, int r4) {
        if (this.a.get(r2) == null) goto L9;
        if (r4 >= 0) goto L8;
        b r5 = this.a.get(r2);
        r4 = 0;
    L7:
        return r5.E(r3, r4);
    L8:
        r5 = this.a.get(r2);
        goto L7
    L9:
        return -2;
    }

    public int e(View r2, VideoConstant.ScaleMode r3, int r4) {
        if (this.a.get(r2) == null) goto L9;
        if (r4 >= 0) goto L8;
        return this.a.get(r2).F(r3);
    L8:
        return this.a.get(r2).G(r3, r4);
    L9:
        return -2;
    }

    public void f(boolean r3) {
        n.e(this, "[Api     ]", "setUseTextureView," + r3);
        this.c = r3;
    }

    public int g(View r3, a r4) {
        if (this.a.get(r3) == null) goto L6;
        n.e(this, "[Render  ]", "setViewLayout," + r3);
        return this.a.get(r3).I(r4);
    L6:
        return -2;
    }

    public int h(View r7, long r8, long r10, int r12) {
        if (this.a.get(r7) == null) goto L9;
        if (r12 < 0) goto L8;
        b r0 = this.a.get(r7);
        int r5 = r12;
    L7:
        return r0.K(r8, r10, r5);
    L8:
        r0 = this.a.get(r7);
        r5 = 0;
        goto L7
    L9:
        return -1;
    }

    public int i(View r2, long r3, int r5, boolean r6) {
        if (this.a.get(r2) == null) goto L9;
        if (r5 < 0) goto L8;
        return this.a.get(r2).L(r3, r5, r6);
    L8:
        return this.a.get(r2).M(r3, r6);
    L9:
        return -2;
    }
}
