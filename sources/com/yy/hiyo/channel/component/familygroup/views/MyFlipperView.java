package com.yy.hiyo.channel.component.familygroup.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.yy.base.utils.p1;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class MyFlipperView extends ViewAnimator {
    private int g;
    private boolean h;
    private x i;
    private final Runnable j;
    private b k;

    class a implements Runnable {
        final /* synthetic */ MyFlipperView a;

        a(MyFlipperView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MyFlipperView.qc(this.a) == false) goto L15;
            MyFlipperView r0 = this.a;
            int r1 = r0.a;
            boolean r2 = r0.lc();
            String r3 = p1.o("mWhichChild :%d, count:%d, hasShowNext:%b", new Object[]{Integer.valueOf(r1), Integer.valueOf(this.a.getChildCount()), Boolean.valueOf(r2)});
            if (r2 == false) goto L7;
            MyFlipperView r4 = this.a;
            r4.postDelayed(MyFlipperView.wc(r4), MyFlipperView.xc(this.a));
        L13:
            com.yy.base.logger.m.l("ViewFlipper", r3, new Object[0]);
            return;
        L7:
            r3 = r3 + "mRUning false";
            MyFlipperView.uc(this.a, false);
            if (MyFlipperView.Ac(this.a) == null) goto L13;
            View r5 = null;
            if (r1 >= this.a.getChildCount()) goto L12;
            r5 = this.a.getChildAt(r1);
        L12:
            MyFlipperView.Ac(this.a).a(r5);
            goto L13
        }
    }

    private static class b implements Runnable {

        @Nullable
        View a;

        @Nullable
        x b;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            x r0 = this.b;
            if (r0 == null) goto L6;
            r0.a(this.a);
            return;
        }
    }

    public MyFlipperView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.g = 3000;
        this.j = new a(this);
        this.k = new b(null);
    }

    static /* synthetic */ x Ac(MyFlipperView r0) {
        return r0.i;
    }

    static /* synthetic */ boolean qc(MyFlipperView r0) {
        return r0.h;
    }

    static /* synthetic */ boolean uc(MyFlipperView r0, boolean r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ Runnable wc(MyFlipperView r0) {
        return r0.j;
    }

    static /* synthetic */ int xc(MyFlipperView r0) {
        return r0.g;
    }

    public void Bc(View r4, boolean r5) {
        com.yy.base.logger.m.l("ViewFlipper", "addView remove:%b", new Object[]{Boolean.valueOf(r5)});
        if (r5 == false) goto L5;
        removeAllViews();
    L5:
        super.addView(r4);
    }

    public void Cc() {
        this.h = false;
        this.a = 0;
        removeCallbacks(this.j);
    }

    @Override // android.view.ViewGroup
    public void addView(View r4, int r5, ViewGroup.LayoutParams r6) {
        super.addView(r4, r5, r6);
        com.yy.base.logger.m.l("ViewFlipper", "addView index:%d, mWhichChild:%d, count:%d, mRUninng:%b", new Object[]{Integer.valueOf(r5), Integer.valueOf(this.a), Integer.valueOf(getChildCount()), Boolean.valueOf(this.h)});
        if (getChildCount() != 1) goto L5;
        this.a = 0;
        r4.setVisibility(0);
        b r7 = this.k;
        r7.a = r4;
        postDelayed(r7, this.g);
        return;
    L5:
        b r8 = this.k;
        r8.a = null;
        removeCallbacks(r8);
        r4.setVisibility(8);
        if (this.h == true) goto L10;
        this.h = true;
        postDelayed(this.j, this.g);
        return;
    }

    @Override // com.yy.hiyo.channel.component.familygroup.views.ViewAnimator, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.familygroup.views.ViewAnimator, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup
    public void removeAllViews() {
        super.removeAllViews();
        Cc();
    }

    public void setAOnAnimListener(x r2) {
        this.i = r2;
        this.k.b = r2;
    }

    public void setFlipInterval(int r1) {
        this.g = r1;
    }
}
