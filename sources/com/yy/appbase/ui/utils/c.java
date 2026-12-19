package com.yy.appbase.ui.utils;

import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;
import com.yy.base.g;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes5.dex */
public class c extends LinkMovementMethod {
    private static c a;

    static {
        a = new c();
    }

    public c() {
    }

    public static c a() {
        return a;
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView r3, Spannable r4, MotionEvent r5) {
        super.onTouchEvent(r3, r4, r5);     // Catch: Exception -> L5
    L9:
        return false;
    L5:
        e = move-exception;
        if (g.f == true) goto L10;
        m.c("CrashCatchLinkMovementM", "onTouchEvent catch crash", e, new Object[0]);
        goto L9
    L10:
        throw e;
    }
}
