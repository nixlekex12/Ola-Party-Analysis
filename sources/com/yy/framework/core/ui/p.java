package com.yy.framework.core.ui;

import android.os.Handler;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;

/* JADX INFO: loaded from: classes5.dex */
public class p extends LinkMovementMethod {
    private static volatile p c;
    private boolean a;
    private Handler b;

    public p() {
        this.b = new Handler();
    }

    public static /* synthetic */ void a(p r0, TextView r1) {
        r0.c(r1);
    }

    public static p b() {
        if (c != null) goto L15;
        monitor-enter(p.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L9;
        c = new p();     // Catch: Throwable -> L11
    L9:
        monitor-exit(p.class);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    private /* synthetic */ void c(TextView r2) {
        ViewParent r3 = r2.getParent();
        if ((r3 instanceof ViewGroup) == false) goto L5;
        ((ViewGroup) r3).performLongClick();
    L5:
        this.a = true;
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(final TextView r8, Spannable r9, MotionEvent r10) {
        int r0 = r10.getAction();
        if (r0 == 3) goto L5;
        if (r0 == 0) goto L5;
    L7:
        if (this.a == false) goto L30;
        return true;
    L30:
        boolean r11 = super.onTouchEvent(r8, r9, r10);     // Catch: Exception -> L11
    L14:
        if (r10.getAction() != 0) goto L16;
        this.b.removeCallbacksAndMessages(null);
        this.b.postDelayed(new o(this, r8), ViewConfiguration.getLongPressTimeout());
    L16:
        if (r11 == true) goto L18;
    L20:
        if (r11 == false) goto L22;
    L29:
        return r11;
    L22:
        if (this.a == true) goto L29;
        if (r10.getAction() != 1) goto L29;
        this.b.removeCallbacksAndMessages(null);
        ViewParent r12 = r8.getParent();
        if ((r12 instanceof ViewGroup) == false) goto L28;
        r11 = ((ViewGroup) r12).performClick();
    L28:
        this.a = false;
        goto L29
    L18:
        if (r10.getAction() != 1) goto L20;
        this.b.removeCallbacksAndMessages(null);
    L11:
        e = move-exception;
        com.yy.base.logger.m.d("CustomLinkMovementMethod", "onTouchEvent exception:%s", new Object[]{e.toString()});
        r11 = true;
    L5:
        this.b.removeCallbacksAndMessages(null);
        this.a = false;
        goto L7
    }
}
