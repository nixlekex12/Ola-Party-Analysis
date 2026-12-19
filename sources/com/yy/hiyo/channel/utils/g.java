package com.yy.hiyo.channel.utils;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class g {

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

    public static void a(@Nullable View r2, int r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        View r0 = (View) r2.getParent();
        r0.post(new a(r2, r3, r0));
    }
}
