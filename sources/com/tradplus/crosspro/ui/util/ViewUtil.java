package com.tradplus.crosspro.ui.util;

import android.content.Context;
import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public class ViewUtil {

    class a implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ int b;
        final /* synthetic */ View c;

        a(View r1, int r2, View r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Rect r0 = new Rect();
            this.a.getHitRect(r0);
            int r1 = r0.top;
            int r2 = this.b;
            r0.top = r1 - r2;
            r0.bottom += r2;
            r0.left -= r2;
            r0.right += r2;
            this.c.setTouchDelegate(new TouchDelegate(r0, this.a));
        }
    }

    public ViewUtil() {
    }

    public static int dp2px(Context r0, float r1) {
        return (int) ((r1 * r0.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static void expandTouchArea(View r2, int r3) {
        View r0 = (View) r2.getParent();
        r0.post(new a(r2, r3, r0));
    }

    public static int px2dip(Context r1, float r2) {
        float r3 = r1.getResources().getDisplayMetrics().density;
        if (r3 > 0.0f) goto L6;
        r3 = 1.0f;
    L6:
        return (int) ((r2 / r3) + 0.5f);
    }
}
