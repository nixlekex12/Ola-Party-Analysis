package com.yy.appbase.ui.toast;

import androidx.annotation.ColorInt;
import com.live.party.R;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    class a implements Runnable {
        final /* synthetic */ y a;

        a(y r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            z.i().l(this.a);
        }
    }

    private static void a(g r1) {
        y r2 = y.b(com.yy.appbase.notify.a.n, r1);
        if (u.O() == false) goto L5;
        z.i().l(r2);
        return;
    L5:
        u.W(new a(r2));
    }

    public static void b(CharSequence r2, int r3) {
        c(r2, x0.b(R.color.warn_toast_bg), r3, 10);
    }

    public static void c(CharSequence r9, @ColorInt int r10, int r11, int r12) {
        if (r11 != 1) goto L5;
        long r0 = 5000;
    L6:
        d(r9, r10, r0, r12, 0.0f, false);
        return;
    L5:
        r0 = 3000;
        goto L6
    }

    public static void d(CharSequence r1, @ColorInt int r2, long r3, int r5, float r6, boolean r7) {
        g r0 = new g();
        r0.a = r1;
        r0.c = r2;
        r0.b = r3;
        r0.d = r5;
        r0.e = r6;
        r0.f = r7;
        a(r0);
    }
}
