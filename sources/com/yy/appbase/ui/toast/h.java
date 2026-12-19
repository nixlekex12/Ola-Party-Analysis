package com.yy.appbase.ui.toast;

import androidx.annotation.ColorInt;
import com.live.party.R;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.pk.video.business.nation.PkNationPresenter;

/* JADX INFO: loaded from: classes5.dex */
public class h {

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

    class b implements Runnable {
        final /* synthetic */ y a;

        b(y r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            z.i().l(this.a);
        }
    }

    private static void a(g r1) {
        y r2 = y.b(com.yy.appbase.notify.a.l, r1);
        if (u.O() == false) goto L5;
        z.i().l(r2);
        return;
    L5:
        u.W(new a(r2));
    }

    public static void b(g r1) {
        y r2 = y.b(com.yy.appbase.notify.a.m, r1);
        if (u.O() == false) goto L5;
        z.i().l(r2);
        return;
    L5:
        u.W(new b(r2));
    }

    public static g c(CharSequence r2, int r3) {
        return h(r2, x0.b(R.color.error_toast_bg), r3, 20);
    }

    public static g d(CharSequence r9, int r10, boolean r11) {
        if (r10 != 1) goto L5;
        long r0 = PkNationPresenter.MAX_OVER_TIME;
    L6:
        int r3 = x0.b(R.color.error_toast_bg);
        return j(r9, r3, r0, 20, 0.0f, r11);
    L5:
        r0 = 4000;
        goto L6
    }

    public static g e(CharSequence r1, int r2) {
        return f(r1, r2, false);
    }

    public static g f(CharSequence r9, int r10, boolean r11) {
        if (r10 != 1) goto L5;
        long r0 = PkNationPresenter.MAX_OVER_TIME;
    L6:
        int r3 = x0.b(R.color.normal_toast_bg);
        return j(r9, r3, r0, 0, 0.0f, r11);
    L5:
        r0 = 4000;
        goto L6
    }

    public static g g(CharSequence r2, int r3) {
        return h(r2, x0.b(R.color.warn_toast_bg), r3, 10);
    }

    public static g h(CharSequence r9, @ColorInt int r10, int r11, int r12) {
        if (r11 != 1) goto L5;
        long r0 = PkNationPresenter.MAX_OVER_TIME;
    L7:
        return j(r9, r10, r0, r12, 0.0f, true);
    L5:
        r0 = 4000;
        goto L7
    }

    public static g i(CharSequence r9, int r10, @ColorInt int r11, boolean r12) {
        if (r10 != 1) goto L5;
        long r0 = PkNationPresenter.MAX_OVER_TIME;
    L7:
        return j(r9, r11, r0, 20, 0.0f, r12);
    L5:
        r0 = 4000;
        goto L7
    }

    public static g j(CharSequence r1, @ColorInt int r2, long r3, int r5, float r6, boolean r7) {
        g r0 = new g();
        r0.a = r1;
        r0.c = r2;
        r0.b = r3;
        r0.d = r5;
        r0.e = r6;
        r0.f = r7;
        a(r0);
        return r0;
    }
}
