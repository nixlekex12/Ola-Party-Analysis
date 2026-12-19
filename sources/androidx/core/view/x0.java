package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class x0 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    private final View a;
    private ViewTreeObserver b;
    private final Runnable c;

    private x0(View r1, Runnable r2) {
        this.a = r1;
        this.b = r1.getViewTreeObserver();
        this.c = r2;
    }

    @NonNull
    public static x0 a(@NonNull View r1, @NonNull Runnable r2) {
        if (r1 == null) goto L9;
        if (r2 == null) goto L7;
        x0 r0 = new x0(r1, r2);
        r1.getViewTreeObserver().addOnPreDrawListener(r0);
        r1.addOnAttachStateChangeListener(r0);
        return r0;
    L7:
        throw new NullPointerException("runnable == null");
    L9:
        throw new NullPointerException("view == null");
    }

    public void b() {
        if (this.b.isAlive() == false) goto L5;
        ViewTreeObserver r0 = this.b;
    L6:
        r0.removeOnPreDrawListener(this);
        this.a.removeOnAttachStateChangeListener(this);
        return;
    L5:
        r0 = this.a.getViewTreeObserver();
        goto L6
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@NonNull View r1) {
        this.b = r1.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@NonNull View r1) {
        b();
    }
}
