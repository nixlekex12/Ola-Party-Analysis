package com.yy.hiyo.gamelist.home.guide;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.ani.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class HomeGameGuideView extends YYFrameLayout implements View.OnClickListener {
    private SVGAImageView a;
    private d b;
    private RectF c;
    private Paint d;
    private Path f;
    private Path g;
    private final List<WeakReference<c>> h;
    private final com.yy.appbase.safelivedata.a<Boolean> i;
    private WeakReference<View> j;
    private View.OnAttachStateChangeListener k;
    private boolean l;
    private ObjectAnimator m;
    private int n;
    private Runnable o;
    private Runnable p;

    class a implements Runnable {
        final /* synthetic */ HomeGameGuideView a;

        a(HomeGameGuideView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.pc(true);
        }
    }

    class b extends AnimatorListenerAdapter {
        final /* synthetic */ HomeGameGuideView a;

        b(HomeGameGuideView r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(b r0, ViewGroup r1) {
            r0.b(r1);
        }

        private /* synthetic */ void b(ViewGroup r2) {
            r2.removeView(this.a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            super.onAnimationEnd(r3);
            if (Boolean.FALSE.equals(HomeGameGuideView.jc(this.a).f()) == false) goto L12;
            m.l("FTHomePage.HomeGameGuideView", "hideGuide onAnimationEnd isEndSuccess: " + HomeGameGuideView.gc(this.a), new Object[0]);
            HomeGameGuideView.hc(this.a).I();
            this.a.setVisibility(8);
            if (HomeGameGuideView.gc(this.a) == true) goto L7;
        L13:
            HomeGameGuideView.mc(this.a, null);
            return;
        L7:
            if ((this.a.getParent() instanceof ViewGroup) == false) goto L10;
            final ViewGroup r4 = (ViewGroup) this.a.getParent();
            r4.post(new com.yy.hiyo.gamelist.home.guide.a(this, r4));
        L10:
            if (HomeGameGuideView.lc(this.a) == null) goto L13;
            HomeGameGuideView.lc(this.a).b();
            goto L13
        L12:
            this.a.setAlpha(1.0f);
            goto L13
        }
    }

    public interface c {
        void onHide();

        void onShow();
    }

    public HomeGameGuideView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.h = new ArrayList();
        this.i = new com.yy.appbase.safelivedata.a();
        this.l = false;
        this.n = 0;
        this.p = new a(this);
        createView(r1);
    }

    public HomeGameGuideView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.h = new ArrayList();
        this.i = new com.yy.appbase.safelivedata.a();
        this.l = false;
        this.n = 0;
        this.p = new a(this);
        createView(r1);
    }

    private void createView(Context r3) {
        LayoutInflater.from(r3).inflate(R.layout.layout_home_game_guide, this, true);
        this.a = (SVGAImageView) findViewById(R.id.guide_svga);
        setOnClickListener(this);
        this.a.setOnClickListener(this);
    }

    static /* synthetic */ boolean gc(HomeGameGuideView r0) {
        return r0.l;
    }

    static /* synthetic */ SVGAImageView hc(HomeGameGuideView r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.appbase.safelivedata.a jc(HomeGameGuideView r0) {
        return r0.i;
    }

    static /* synthetic */ d lc(HomeGameGuideView r0) {
        return r0.b;
    }

    static /* synthetic */ ObjectAnimator mc(HomeGameGuideView r0, ObjectAnimator r1) {
        r0.m = r1;
        return r1;
    }

    private void uc() {
        List<WeakReference<c>> r0 = this.h;
        monitor-enter(r0);
        Iterator<WeakReference<c>> r1 = this.h.iterator();     // Catch: Throwable -> L14
    L6:
        if (r1.hasNext() == false) goto L12;
        WeakReference<c> r2 = r1.next();     // Catch: Throwable -> L14
        if (r2 == null) goto L6;
        c r3 = r2.get();     // Catch: Throwable -> L14
        if (r3 == null) goto L6;
        r3.onHide();     // Catch: Throwable -> L14
        goto L6
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    private void wc() {
        List<WeakReference<c>> r0 = this.h;
        monitor-enter(r0);
        Iterator<WeakReference<c>> r1 = this.h.iterator();     // Catch: Throwable -> L14
    L6:
        if (r1.hasNext() == false) goto L12;
        WeakReference<c> r2 = r1.next();     // Catch: Throwable -> L14
        if (r2 == null) goto L6;
        c r3 = r2.get();     // Catch: Throwable -> L14
        if (r3 == null) goto L6;
        r3.onShow();     // Catch: Throwable -> L14
        goto L6
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    private void xc() {
        WeakReference<View> r0 = this.j;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() != null) goto L7;
        return;
    L7:
        if (this.k == null) goto L12;
        this.j.get().removeOnAttachStateChangeListener(this.k);
        this.k = null;
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r8) {
        if (this.d != null) goto L5;
    L7:
        super.dispatchDraw(r8);
        return;
    L5:
        if (this.c == null) goto L7;
        this.f.rewind();
        this.g.rewind();
        this.g.addRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), Path.Direction.CW);
        this.f.addRect(this.c, Path.Direction.CW);
        this.f.op(this.g, Path.Op.REVERSE_DIFFERENCE);
        r8.drawPath(this.f, this.d);
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r4) {
        if (r4 != this) goto L8;
        pc(true);
        d r5 = this.b;
        if (r5 == null) goto L13;
        r5.d(false);
        this.b.a();
        return;
    L13:
        return;
    L8:
        if (r4 != this.a) goto L15;
        pc(true);
        d r6 = this.b;
        if (r6 == null) goto L16;
        r6.d(false);
        this.b.c();
        return;
    L16:
        return;
    }

    public void pc(boolean r4) {
        m.l("FTHomePage.HomeGameGuideView", "hideGuide isEndSuccess %s", new Object[]{Boolean.valueOf(r4)});
        u.Z(this.p);
        this.l = r4;
        if (r4 == false) goto L5;
        xc();
    L5:
        ObjectAnimator r5 = this.m;
        if (r5 == null) goto L8;
        r5.cancel();
    L8:
        ObjectAnimator r6 = g.b(this, "alpha", new float[]{1.0f, 0.0f});
        this.m = r6;
        r6.setDuration(200);
        this.m.start();
        this.m.addListener(new b(this));
        this.i.q(Boolean.FALSE);
    }

    public LiveData<Boolean> qc() {
        return this.i;
    }

    public void setCallback(d r1) {
        this.b = r1;
    }

    public void setFixGuideCallback(Runnable r1) {
        this.o = r1;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
        if (r1 != 0) goto L5;
        wc();
        return;
    L5:
        uc();
    }
}
