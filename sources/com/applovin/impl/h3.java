package com.applovin.impl;

import android.content.Context;
import android.view.MotionEvent;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.applovin.impl.adview.AppLovinWebViewBase;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class h3 extends AppLovinWebViewBase {
    private static Boolean b;
    private final AtomicReference a;

    public h3(Context r5) {
        super(r5);
        this.a = new AtomicReference();
        if (b != null) goto L10;
        WebView.class.getDeclaredMethod("onTouchEvent", new Class[]{MotionEvent.class});     // Catch: NoSuchMethodException -> L6
        b = Boolean.TRUE;     // Catch: NoSuchMethodException -> L6
        return;
    L6:
        com.applovin.impl.sdk.t.h("AppLovinSdk", "WebView.onTouchEvent() not implemented");
        b = Boolean.FALSE;
        return;
    }

    public boolean a() {
        if (this.a.get() == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Nullable
    public MotionEvent getAndClearLastClickEvent() {
        return (MotionEvent) this.a.getAndSet(null);
    }

    @Nullable
    public MotionEvent getLastClickEvent() {
        return (MotionEvent) this.a.get();
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        this.a.set(MotionEvent.obtain(r3));
        if (b.booleanValue() == true) goto L5;
        return false;
    L5:
        return super.onTouchEvent(r3);
    }
}
