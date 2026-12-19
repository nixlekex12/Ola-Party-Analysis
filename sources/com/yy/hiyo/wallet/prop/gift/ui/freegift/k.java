package com.yy.hiyo.wallet.prop.gift.ui.freegift;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.google.android.gms.common.ConnectionResult;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.Random;

/* JADX INFO: loaded from: classes9.dex */
public class k extends YYFrameLayout implements f, View.OnClickListener {
    protected Random a;
    protected c b;
    protected ViewGroup c;
    protected AnimatorSet d;
    protected ObjectAnimator f;
    private e g;
    protected ViewGroup.LayoutParams h;
    private RecycleImageView i;
    protected int j;
    protected int k;
    private int l;
    private int m;
    protected int n;
    protected int o;
    protected int p;
    protected int q;
    protected volatile boolean r;

    class a implements Animator.AnimatorListener {
        final /* synthetic */ k a;

        a(k r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r3) {
            m.l("FreeGiftPresenter", "float animation cancel: %s", new Object[]{Integer.valueOf(this.a.hashCode())});
            if (this.a.r == true) goto L5;
            return;
        L5:
            if (this.a.b.b() != 2) goto L9;
            this.a.mc();
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            m.l("FreeGiftPresenter", "float animation end: %s", new Object[]{Integer.valueOf(this.a.hashCode())});
            if (this.a.r == false) goto L8;
            if (this.a.b.b() != 2) goto L11;
        L9:
            this.a.mc();
            return;
        L11:
            return;
        L8:
            if (this.a.getParent() != null) goto L9;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r4) {
            m.l("FreeGiftPresenter", "start float animation : %s", new Object[]{Integer.valueOf(this.a.hashCode())});
            this.a.setVisibility(0);
        }
    }

    class b implements Animator.AnimatorListener {
        final /* synthetic */ k a;

        b(k r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r3) {
            m.l("FreeGiftPresenter", "click animation cancel: %s", new Object[]{Integer.valueOf(this.a.hashCode())});
            this.a.mc();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            m.l("FreeGiftPresenter", "click animation end: %s", new Object[]{Integer.valueOf(this.a.hashCode())});
            this.a.mc();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r3) {
            m.l("FreeGiftPresenter", "start click animation : %s", new Object[]{Integer.valueOf(this.a.hashCode())});
        }
    }

    public static class c {
        private int a;
        private Object b;

        public c(Object r1) {
            c(r1);
        }

        public Object a() {
            return this.b;
        }

        public int b() {
            return this.a;
        }

        public void c(Object r2) {
            if ((r2 instanceof GiftItemInfo) == false) goto L7;
            int r0 = 1;
        L5:
            this.a = r0;
            this.b = r2;
            return;
        L7:
            if ((r2 instanceof com.yy.hiyo.wallet.base.revenue.gift.bean.a) == false) goto L10;
            r0 = 2;
            goto L5
        }
    }

    public k(Context r4, e r5, com.yy.hiyo.wallet.base.revenue.gift.param.c r6) {
        super(r4);
        this.i = (RecycleImageView) LayoutInflater.from(r4).inflate(R.layout.layout_free_gift, this, true).findViewById(R.id.riv_icon_free_gift);
        this.a = new Random();
        this.j = w0.d(61.0f);
        this.k = w0.d(61.0f);
        this.p = w0.j(r4);
        this.q = w0.g(r4);
        this.h = new ViewGroup.LayoutParams(this.j, this.k);
        if (r6 == null) goto L5;
        this.l = (r6.c() + (r6.b() / 2)) - (this.j / 2);
        this.m = (r6.d() + (r6.a() / 2)) - (this.k / 2);
    L6:
        setOnClickListener(new j(this));
        setPresenter2(r5);
        return;
    L5:
        m.l("FreeGiftView", "GiftAnimDesParam = null", new Object[0]);
        goto L6
    }

    public static /* synthetic */ void gc(k r0) {
        r0.lc();
    }

    private void hc() {
        int[] r1 = new int[2];
        getLocationInWindow(r1);
        float r2 = getTranslationY();
        double r3 = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED / (this.q / 2);
        AnimatorSet r5 = com.yy.base.ani.f.a();
        this.d = r5;
        com.yy.base.ani.a.c(r5, this, "");
        long r4 = (long) (r3 * ((double) (this.q - r2)));
        AnimatorSet r6 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r6, this, "");
        r6.setDuration(r4);
        r6.setInterpolator(new AccelerateDecelerateInterpolator());
        float r7 = (this.l - r1[0]) + this.n;
        float r8 = (this.m - r1[1]) + r2;
        ObjectAnimator r9 = com.yy.base.ani.g.b(this, "translationX", new float[]{r7});
        ObjectAnimator r10 = com.yy.base.ani.g.b(this, "translationY", new float[]{r8});
        r6.play(r9).with(r10).with(com.yy.base.ani.g.b(this, "scaleX", new float[]{1.0f, 0.3f})).with(com.yy.base.ani.g.b(this, "scaleY", new float[]{1.0f, 0.3f}));
        AnimatorSet r11 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r11, this, "");
        r11.setDuration(200);
        r11.play(com.yy.base.ani.g.b(this, "scaleX", new float[]{0.3f, 0.0f})).with(com.yy.base.ani.g.b(this, "scaleY", new float[]{0.3f, 0.0f}));
        this.d.play(r11).after(r6);
        this.d.addListener(new b(this));
    }

    private void jc() {
        u.W(new i(this));
    }

    private void lc() {
        ObjectAnimator r0 = this.f;
        if (r0 == null) goto L6;
        r0.cancel();
        this.f.removeAllListeners();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    protected void mc() {
        this.c.removeView(this);
        this.g.Cd(this);
        lc();
        this.r = false;
        setScaleX(1.0f);
        setScaleY(1.0f);
        m.l("FreeGiftPresenter", "onFloatingStop: %s", new Object[]{Integer.valueOf(hashCode())});
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        this.r = true;
        jc();
        if (this.b.b() != 1) goto L5;
        hc();
        this.d.start();
    L5:
        this.g.c9(this, this.b);
        setEnabled(false);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r = false;
        jc();
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.freegift.f
    public void setGiftInfo(Object r3) {
        c r0 = this.b;
        if (r0 == null) goto L5;
        r0.c(r3);
    L7:
        if (this.b.b() != 1) goto L11;
        GiftItemInfo r4 = (GiftItemInfo) this.b.a();
        RecycleImageView r1 = this.i;
        String r5 = r4.getStaticIcon();
    L9:
        com.yy.base.imageloader.g.R(r1, r5, R.drawable.icon_gift_default);
        return;
    L11:
        if (this.b.b() != 2) goto L14;
        com.yy.hiyo.wallet.base.revenue.gift.bean.a r6 = (com.yy.hiyo.wallet.base.revenue.gift.bean.a) this.b.a();
        r1 = this.i;
        r5 = r6.e();
        goto L9
    L14:
        return;
    L5:
        this.b = new c(r3);
        goto L7
    }

    /* JADX INFO: renamed from: setPresenter, reason: avoid collision after fix types in other method */
    public void setPresenter2(e r1) {
        this.g = r1;
    }

    @Override // com.yy.appbase.basecontract.b
    public /* bridge */ /* synthetic */ void setPresenter(e r1) {
        setPresenter2(r1);
    }

    public void t6(ViewGroup r7) {
        setEnabled(true);
        this.c = r7;
        long r1 = this.a.nextInt(5001);
        if (getParent() == null) goto L5;
        m.l("FreeGiftPresenter", "removed from parent : %s", new Object[]{Integer.valueOf(hashCode())});
        ((ViewGroup) getParent()).removeView(this);
    L5:
        this.c.addView(this, this.h);
        this.n = this.a.nextInt(this.p - this.j);
        if (e0.i() == false) goto L8;
        this.n = -this.n;
    L8:
        int r8 = this.q - this.k;
        this.o = r8;
        m.l("enterAnim", "mRangeY = %s", new Object[]{Integer.valueOf(r8)});
        setTranslationX(this.n);
        if (this.f != null) goto L11;
        this.f = com.yy.base.ani.g.b(this, "translationY", new float[]{0.0f, this.o});
    L11:
        this.f.removeAllListeners();
        this.f.setStartDelay(r1);
        this.f.setDuration(8000);
        setVisibility(8);
        this.f.addListener(new a(this));
        this.f.start();
    }
}
