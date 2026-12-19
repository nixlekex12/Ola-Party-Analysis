package com.yy.base.imageloader;

import android.graphics.drawable.Drawable;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.d1;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static boolean a;
    private static a b;

    public interface a {
        void a();

        boolean b();
    }

    static {
    }

    private static boolean a() {
        if (com.yy.base.g.f == true) goto L5;
        return false;
    L5:
        if (d1.l("image_auto_recycle", 0) != 2) goto L9;
        return true;
    L9:
        return false;
    }

    private static void b(RecycleImageView r3, Drawable r4) {
        if (r3 == null) goto L29;
        a r0 = b;
        if (r0 == null) goto L9;
        if (r0.b() == true) goto L9;
        return;
    L9:
        if (a == false) goto L11;
        return;
    L11:
        a = true;
        if ((r4 instanceof com.bumptech.glide.load.resource.gif.c) == true) goto L16;
        if ((r4 instanceof com.hiyo.hgimage.webpanim.webpanim.decoder.k) == true) goto L16;
    L27:
        a = false;
        return;
    L16:
        if (d(r3) == true) goto L23;
        if (r4.isVisible() == true) goto L27;
        if (a() == true) goto L27;
        r4.setVisible(true, true);
        goto L27
    L23:
        if (r4.isVisible() == false) goto L27;
        r4.setVisible(false, false);
        a r5 = b;
        if (r5 == null) goto L27;
        r5.a();
        goto L27
    }

    public static void c(RecycleImageView r0, Drawable r1) {
        b(r0, r1);
    }

    private static boolean d(RecycleImageView r2) {
        if (r2.isAttachToWindow() == true) goto L5;
    L9:
        a r3 = b;
        if (r3 != null) goto L12;
        return true;
    L12:
        if (r3.b() == true) goto L16;
        return false;
    L16:
        return true;
    L5:
        if (r2.isWindowInVisible() == true) goto L9;
        if (r2.isShown() == false) goto L9;
        return false;
    }

    public static void e(RecycleImageView r0, Drawable r1) {
        b(r0, r1);
    }

    public static void f(RecycleImageView r0, Drawable r1) {
        b(r0, r1);
    }

    public static void g(a r0) {
        b = r0;
    }
}
