package com.squareup.picasso;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
class DeferredRequestCreator implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    @VisibleForTesting
    Callback callback;
    private final RequestCreator creator;

    @VisibleForTesting
    final WeakReference<ImageView> target;

    DeferredRequestCreator(RequestCreator r1, ImageView r2, Callback r3) {
        this.creator = r1;
        this.target = new WeakReference(r2);
        this.callback = r3;
        r2.addOnAttachStateChangeListener(this);
        if (r2.getWindowToken() == null) goto L6;
        onViewAttachedToWindow(r2);
        return;
    }

    void cancel() {
        this.creator.clearTag();
        this.callback = null;
        ImageView r0 = this.target.get();
        if (r0 != null) goto L5;
        return;
    L5:
        this.target.clear();
        r0.removeOnAttachStateChangeListener(this);
        ViewTreeObserver r1 = r0.getViewTreeObserver();
        if (r1.isAlive() == false) goto L9;
        r1.removeOnPreDrawListener(this);
        return;
    }

    Object getTag() {
        return this.creator.getTag();
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        ImageView r0 = this.target.get();
        if (r0 != null) goto L5;
        return true;
    L5:
        ViewTreeObserver r2 = r0.getViewTreeObserver();
        if (r2.isAlive() == true) goto L8;
        return true;
    L8:
        int r3 = r0.getWidth();
        int r4 = r0.getHeight();
        if (r3 <= 0) goto L13;
        if (r4 <= 0) goto L13;
        r0.removeOnAttachStateChangeListener(this);
        r2.removeOnPreDrawListener(this);
        this.target.clear();
        this.creator.unfit().resize(r3, r4).into(r0, this.callback);
    L13:
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View r1) {
        r1.getViewTreeObserver().addOnPreDrawListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View r1) {
        r1.getViewTreeObserver().removeOnPreDrawListener(this);
    }
}
