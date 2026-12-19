package com.yy.base.viewtree;

import android.view.View;
import android.view.ViewTreeObserver;
import com.yy.base.logger.m;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private ViewTreeObserverOnGlobalLayoutListenerC0851a a;
    private View b;

    /* JADX INFO: renamed from: com.yy.base.viewtree.a$a, reason: collision with other inner class name */
    private static class ViewTreeObserverOnGlobalLayoutListenerC0851a implements ViewTreeObserver.OnGlobalLayoutListener {
        private WeakReference<ViewTreeObserver.OnGlobalLayoutListener> a;

        ViewTreeObserverOnGlobalLayoutListenerC0851a(ViewTreeObserver.OnGlobalLayoutListener r2) {
            this.a = new WeakReference(r2);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            WeakReference<ViewTreeObserver.OnGlobalLayoutListener> r0 = this.a;
            if (r0 == null) goto L8;
            ViewTreeObserver.OnGlobalLayoutListener r1 = r0.get();
            if (r1 == null) goto L9;
            r1.onGlobalLayout();
            return;
        L9:
            return;
        }
    }

    public a(View r1) {
        this.b = r1;
    }

    public void a() {
        m.l("ViewTreeInfo", "onAttachedListener!", new Object[0]);
        if (this.a == null) goto L8;
        View r0 = this.b;
        if (r0 == null) goto L9;
        r0.getViewTreeObserver().addOnGlobalLayoutListener(this.a);
        return;
    L9:
        return;
    }

    public void b() {
        m.l("ViewTreeInfo", "onDetachedListener!", new Object[0]);
        if (this.a == null) goto L8;
        View r0 = this.b;
        if (r0 == null) goto L9;
        r0.getViewTreeObserver().removeOnGlobalLayoutListener(this.a);
        return;
    L9:
        return;
    }

    public void c(ViewTreeObserver.OnGlobalLayoutListener r2) {
        if (this.a == null) goto L5;
        b();
    L5:
        this.a = new ViewTreeObserverOnGlobalLayoutListenerC0851a(r2);
    }
}
