package com.bumptech.glide.request.target;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class d<T extends View, Z> implements k<Z> {

    @IdRes
    private static final int g = 2131299251;
    private final a a;
    protected final T b;

    @Nullable
    private View.OnAttachStateChangeListener c;
    private boolean d;
    private boolean f;

    @VisibleForTesting
    static final class a {

        @Nullable
        @VisibleForTesting
        static Integer e;
        private final View a;
        private final List<j> b;
        boolean c;

        @Nullable
        private ViewTreeObserverOnPreDrawListenerC0175a d;

        /* JADX INFO: renamed from: com.bumptech.glide.request.target.d$a$a, reason: collision with other inner class name */
        private static final class ViewTreeObserverOnPreDrawListenerC0175a implements ViewTreeObserver.OnPreDrawListener {
            private final WeakReference<a> a;

            ViewTreeObserverOnPreDrawListenerC0175a(@NonNull a r2) {
                this.a = new WeakReference(r2);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                m.u("CustomViewTarget", 2);
                a r0 = this.a.get();
                if (r0 == null) goto L7;
                r0.a();
                return true;
            L7:
                return true;
            }
        }

        a(@NonNull View r2) {
            this.b = new ArrayList();
            this.a = r2;
        }

        private static int c(@NonNull Context r1) {
            if (e != null) goto L6;
            Point r0 = new Point();
            com.hiyo.hgimage.glide.h.a(r1, r0);
            e = Integer.valueOf(Math.max(r0.x, r0.y));
        L6:
            return e.intValue();
        }

        private int e(int r3, int r4, int r5) {
            int r0 = r4 - r5;
            if (r0 <= 0) goto L6;
            return r0;
        L6:
            if (this.c == true) goto L8;
        L10:
            int r6 = r3 - r5;
            if (r6 <= 0) goto L14;
            return r6;
        L14:
            if (this.a.isLayoutRequested() == false) goto L16;
        L22:
            return 0;
        L16:
            if (r4 != (-2)) goto L22;
            if (m.u("CustomViewTarget", 4) == false) goto L21;
            Log.i("CustomViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
        L21:
            return c(this.a.getContext());
        L8:
            if (this.a.isLayoutRequested() == false) goto L10;
            return 0;
        }

        private int f() {
            int r0 = this.a.getPaddingTop() + this.a.getPaddingBottom();
            ViewGroup.LayoutParams r1 = this.a.getLayoutParams();
            if (r1 == null) goto L5;
            int r2 = r1.height;
        L7:
            return e(this.a.getHeight(), r2, r0);
        L5:
            r2 = 0;
            goto L7
        }

        private int g() {
            int r0 = this.a.getPaddingLeft() + this.a.getPaddingRight();
            ViewGroup.LayoutParams r1 = this.a.getLayoutParams();
            if (r1 == null) goto L5;
            int r2 = r1.width;
        L7:
            return e(this.a.getWidth(), r2, r0);
        L5:
            r2 = 0;
            goto L7
        }

        private boolean h(int r2) {
            if (r2 <= 0) goto L4;
        L7:
            return true;
        L4:
            if (r2 == Integer.MIN_VALUE) goto L7;
            return false;
        }

        private boolean i(int r1, int r2) {
            if (h(r1) == true) goto L5;
        L7:
            return false;
        L5:
            if (h(r2) == false) goto L7;
            return true;
        }

        private void j(int r3, int r4) {
            Iterator r0 = new ArrayList(this.b).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((j) r0.next()).f(r3, r4);
            goto L4
        }

        void a() {
            if (this.b.isEmpty() == false) goto L5;
            return;
        L5:
            int r0 = g();
            int r1 = f();
            if (i(r0, r1) == true) goto L8;
            return;
        L8:
            j(r0, r1);
            b();
        }

        void b() {
            ViewTreeObserver r0 = this.a.getViewTreeObserver();
            if (r0.isAlive() == false) goto L5;
            r0.removeOnPreDrawListener(this.d);
        L5:
            this.d = null;
            this.b.clear();
        }

        void d(@NonNull j r4) {
            int r0 = g();
            int r1 = f();
            if (i(r0, r1) == false) goto L7;
            r4.f(r0, r1);
            return;
        L7:
            if (this.b.contains(r4) == true) goto L10;
            this.b.add(r4);
        L10:
            if (this.d != null) goto L13;
            ViewTreeObserver r5 = this.a.getViewTreeObserver();
            ViewTreeObserverOnPreDrawListenerC0175a r2 = new ViewTreeObserverOnPreDrawListenerC0175a(this);
            this.d = r2;
            r5.addOnPreDrawListener(r2);
            return;
        }

        void k(@NonNull j r2) {
            this.b.remove(r2);
        }
    }

    static {
    }

    public d(@NonNull T r2) {
        this.b = (T) com.bumptech.glide.util.l.d(r2);
        this.a = new a(r2);
    }

    @Nullable
    private Object c() {
        return this.b.getTag(g);
    }

    private void f() {
        View.OnAttachStateChangeListener r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.f == true) goto L10;
        this.b.addOnAttachStateChangeListener(r0);
        this.f = true;
        return;
    }

    private void j() {
        View.OnAttachStateChangeListener r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.f == false) goto L10;
        this.b.removeOnAttachStateChangeListener(r0);
        this.f = false;
        return;
    }

    private void n(@Nullable Object r3) {
        this.b.setTag(g, r3);
    }

    @Override // com.bumptech.glide.request.target.k
    @Nullable
    public final com.bumptech.glide.request.e a() {
        Object r0 = c();
        if (r0 != null) goto L5;
        return null;
    L5:
        if ((r0 instanceof com.bumptech.glide.request.e) == false) goto L9;
        return (com.bumptech.glide.request.e) r0;
    L9:
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    @Override // com.bumptech.glide.request.target.k
    public final void b(@NonNull j r2) {
        this.a.k(r2);
    }

    @Override // com.bumptech.glide.request.target.k
    public final void d(@Nullable Drawable r2) {
        this.a.b();
        l(r2);
        if (this.d == true) goto L6;
        j();
        return;
    }

    @Override // com.bumptech.glide.request.target.k
    public final void g(@Nullable Drawable r1) {
        f();
        m(r1);
    }

    @Override // com.bumptech.glide.request.target.k
    public final void h(@Nullable com.bumptech.glide.request.e r1) {
        n(r1);
    }

    @Override // com.bumptech.glide.request.target.k
    public final void k(@NonNull j r2) {
        this.a.d(r2);
    }

    protected abstract void l(@Nullable Drawable r1);

    protected void m(@Nullable Drawable r1) {
    }

    @Override // com.bumptech.glide.manager.m
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.m
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.m
    public void onStop() {
    }

    public String toString() {
        return "Target for: " + this.b;
    }
}
