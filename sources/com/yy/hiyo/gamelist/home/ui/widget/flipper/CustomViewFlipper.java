package com.yy.hiyo.gamelist.home.ui.widget.flipper;

import android.content.Context;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.BaseAdapter;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.extension.d;

/* JADX INFO: loaded from: classes8.dex */
public class CustomViewFlipper extends FixedViewFlipper implements Animation.AnimationListener {
    private int a;
    private boolean b;
    private View c;
    private View d;
    private View f;
    private BaseAdapter g;
    private int h;
    private boolean i;
    private int j;
    private int k;
    private int l;
    private DataSetObserver m;
    private Runnable n;

    class a extends DataSetObserver {
        final /* synthetic */ CustomViewFlipper a;

        a(CustomViewFlipper r1) {
            this.a = r1;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            CustomViewFlipper.a(this.a);
        }
    }

    class b implements Runnable {
        final /* synthetic */ CustomViewFlipper a;

        b(CustomViewFlipper r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (CustomViewFlipper.b(this.a) == true) goto L6;
            this.a.l();
            return;
        L6:
            if (CustomViewFlipper.c(this.a) == null) goto L13;
            int r0 = CustomViewFlipper.c(this.a).getCount();
            if (r0 <= 0) goto L13;
            CustomViewFlipper r1 = this.a;
            CustomViewFlipper.d(r1, CustomViewFlipper.e(r1) % r0);
            m.o();
            this.a.showNext();
            u.Y(CustomViewFlipper.f(this.a));
            CustomViewFlipper.h(this.a);
            if (CustomViewFlipper.g(this.a) >= CustomViewFlipper.i(this.a)) goto L16;
            u.X(CustomViewFlipper.f(this.a), CustomViewFlipper.j(this.a));
            return;
        L16:
            return;
        L13:
            this.a.l();
        }
    }

    public CustomViewFlipper(Context r2) {
        super(r2);
        this.h = 1000;
        this.i = true;
        this.k = 1;
        this.l = 3000;
        this.m = new a(this);
        this.n = new b(this);
        n(r2);
    }

    public CustomViewFlipper(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.h = 1000;
        this.i = true;
        this.k = 1;
        this.l = 3000;
        this.m = new a(this);
        this.n = new b(this);
        n(r1);
    }

    static /* synthetic */ void a(CustomViewFlipper r0) {
        r0.r();
    }

    static /* synthetic */ boolean b(CustomViewFlipper r0) {
        return r0.b;
    }

    static /* synthetic */ BaseAdapter c(CustomViewFlipper r0) {
        return r0.g;
    }

    static /* synthetic */ int d(CustomViewFlipper r0, int r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ int e(CustomViewFlipper r1) {
        int r0 = r1.a + 1;
        r1.a = r0;
        return r0;
    }

    static /* synthetic */ Runnable f(CustomViewFlipper r0) {
        return r0.n;
    }

    static /* synthetic */ int g(CustomViewFlipper r0) {
        return r0.j;
    }

    private int getRandFlipInterval() {
        return this.l + com.yy.appbase.ui.utils.a.c(this.h);
    }

    static /* synthetic */ int h(CustomViewFlipper r2) {
        int r0 = r2.j;
        r2.j = r0 + 1;
        return r0;
    }

    static /* synthetic */ int i(CustomViewFlipper r0) {
        return r0.k;
    }

    static /* synthetic */ int j(CustomViewFlipper r0) {
        return r0.getRandFlipInterval();
    }

    private void k(View r1) {
        addView(r1);
    }

    private View m(int r2, View r3) {
        View r4 = this.g.getView(r2, r3, this);
        if (r4.getParent() != null) goto L5;
        k(r4);
    L5:
        return r4;
    }

    private void n(Context r4) {
        Animation r0 = AnimationUtils.loadAnimation(r4, R.anim.loop_view_flip_in);
        r0.setDuration(600);
        setInAnimation(r0);
        Animation r5 = AnimationUtils.loadAnimation(r4, R.anim.loop_view_flip_out);
        r5.setDuration(600);
        setOutAnimation(r5);
        this.a = 0;
    }

    private void q() {
        BaseAdapter r0 = this.g;
        if (r0 == null) goto L14;
        int r1 = r0.getCount();
        if (r1 <= 0) goto L15;
        int r2 = (this.a + 1) % r1;
        if (p(this.c) == false) goto L10;
        this.d = m(r2, this.d);
        return;
    L10:
        if (p(this.d) == false) goto L12;
        this.f = m(r2, this.f);
        return;
    L12:
        this.c = m(r2, this.c);
        return;
    L15:
        return;
    }

    private void r() {
        this.i = true;
        if (this.b == false) goto L5;
        l();
    L5:
        this.a = 0;
        this.j = 0;
        o();
    }

    @Override // android.view.ViewGroup
    public void addView(View r2) {
        d.a(r2);     // Catch: Exception -> L4
        super.addView(r2);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        m.e("CustomViewFlipper", e);
    }

    public int getMaxFlipCount() {
        return this.k;
    }

    public void l() {
        if (this.b == false) goto L6;
        this.b = false;
        this.j = 0;
        u.Y(this.n);
        ViewCompat.e(this).c();
        return;
    }

    public void o() {
        BaseAdapter r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = r0.getCount();
        if (r1 > 0) goto L8;
        removeAllViews();
        return;
    L8:
        int r2 = this.a % r1;
        this.a = r2;
        View r3 = this.g.getView(r2, this.c, this);
        this.c = r3;
        if (r3.getParent() != null) goto L12;
        k(this.c);
    L12:
        if (r1 <= 1) goto L17;
        View r4 = this.g.getView((this.a + 1) % r1, this.d, this);
        this.d = r4;
        if (r4.getParent() != null) goto L17;
        k(this.d);
    L17:
        if (r1 <= 2) goto L21;
        View r5 = this.g.getView((this.a + 2) % r1, this.f, this);
        this.f = r5;
        if (r5.getParent() != null) goto L21;
        k(this.f);
    L21:
        setDisplayedChild(0);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation r1) {
        if (this.i == false) goto L6;
        this.i = false;
        return;
    L6:
        q();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation r1) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation r1) {
    }

    @Override // android.widget.ViewFlipper, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        m.e("CustomViewFlipper", e);
    }

    @Override // android.widget.ViewFlipper, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();     // Catch: Exception -> L4
        l();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        m.e("CustomViewFlipper", e);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View r1, int r2) {
        super.onVisibilityChanged(r1, r2);
        if (r2 == 0) goto L6;
        l();
        return;
    }

    public boolean p(View r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (r1.getVisibility() != 0) goto L6;
        return true;
    }

    public void s() {
        BaseAdapter r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getCount() <= 1) goto L9;
        this.b = true;
        this.j = 0;
        u.Y(this.n);
        u.X(this.n, getRandFlipInterval());
        return;
    }

    public void setAdapter(BaseAdapter r3) {
        BaseAdapter r0 = this.g;
        if (r0 == r3) goto L9;
        if (r3 == null) goto L10;
        if (r0 == null) goto L7;
        r0.unregisterDataSetObserver(this.m);
    L7:
        this.g = r3;
        r3.registerDataSetObserver(this.m);
        return;
    L10:
        return;
    }

    @Override // android.widget.ViewFlipper
    public void setFlipInterval(int r1) {
        super.setFlipInterval(r1);
        this.l = r1;
    }

    @Override // android.widget.ViewAnimator
    public void setInAnimation(Animation r1) {
        super.setInAnimation(r1);
        r1.setAnimationListener(this);
    }

    public void setMaxFlipCount(int r1) {
        this.k = r1;
    }

    public void setRandOffset(int r1) {
        this.h = r1;
    }
}
