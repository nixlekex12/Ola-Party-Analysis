package com.yy.hiyo.wallet.redpacket.room.presenter.foreshow.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.Interpolator;
import com.live.party.R;
import com.yy.base.ani.f;
import com.yy.base.ani.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;

/* JADX INFO: loaded from: classes9.dex */
public class ForeShowView extends YYFrameLayout {
    protected static final Interpolator j = null;
    int a;
    ForeShowHeadView b;
    RecycleImageView c;
    private int[] d;
    e f;
    d g;
    protected AnimatorSet h;
    protected Animator i;

    class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float r9) {
            double r2 = 1.0d;
            if (r9 == 1.0d) goto L7;
            r2 = ((-Math.pow(2.0d, r9 * (-10.0f))) + 1.0d) * 1.001d;
        L7:
            return (float) r2;
        }
    }

    class b extends AnimatorListenerAdapter {
        final /* synthetic */ ForeShowView a;

        b(ForeShowView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r1) {
            super.onAnimationEnd(r1);
            this.a.xc();
        }
    }

    class c extends AnimatorListenerAdapter {
        final /* synthetic */ ForeShowView a;

        c(ForeShowView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            super.onAnimationEnd(r3);
            m.l("RedPacket", "onAnimationEnd ", new Object[0]);
            ForeShowView.lc(this.a);
        }
    }

    class d implements Runnable {
        final /* synthetic */ ForeShowView a;

        d(ForeShowView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.o();
            ForeShowView r0 = this.a;
            int r1 = r0.a - 1;
            r0.a = r1;
            if (r1 < 1) goto L9;
            r0.c.setImageResource(ForeShowView.gc(r0)[ForeShowView.hc(this.a)]);
            ForeShowView r2 = this.a;
            if (r2.a <= 1) goto L7;
            r2.mc(this);
            return;
        L7:
            r2.c.setVisibility(0);
            ForeShowView.jc(this.a);
            return;
        }
    }

    public interface e {
        void U();
    }

    static {
        j = new a();
    }

    public ForeShowView(Context r1) {
        super(r1);
        this.d = new int[]{R.drawable.red_packet_yellow_0, R.drawable.red_packet_yellow_1, R.drawable.red_packet_yellow_2, R.drawable.red_packet_yellow_3};
        this.h = qc();
        this.i = pc();
        initView();
    }

    public ForeShowView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.d = new int[]{R.drawable.red_packet_yellow_0, R.drawable.red_packet_yellow_1, R.drawable.red_packet_yellow_2, R.drawable.red_packet_yellow_3};
        this.h = qc();
        this.i = pc();
        initView();
    }

    static /* synthetic */ int[] gc(ForeShowView r0) {
        return r0.d;
    }

    private int getIndex() {
        int r0 = this.a;
        if (r0 > 3) goto L5;
        return r0;
    L5:
        return r0 % 3;
    }

    static /* synthetic */ int hc(ForeShowView r0) {
        return r0.getIndex();
    }

    private void hideView() {
        this.i.start();
    }

    static /* synthetic */ void jc(ForeShowView r0) {
        r0.hideView();
    }

    static /* synthetic */ void lc(ForeShowView r0) {
        r0.uc();
    }

    private void uc() {
        if (getVisibility() == 0) goto L5;
        return;
    L5:
        m.l("RedPacket", "finish ", new Object[0]);
        setVisibility(8);
        RecycleImageView r0 = this.c;
        if (r0 == null) goto L8;
        r0.yb();
    L8:
        e r1 = this.f;
        if (r1 == null) goto L12;
        r1.U();
        return;
    }

    public void Ac(String r2, String r3) {
        this.b.jc(r2);
        this.b.lc(r3);
    }

    public void destroy() {
        this.f = null;
        this.g = null;
        this.i.cancel();
        this.h.cancel();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_foreshow, this, true);
        setVisibility(8);
        this.b = (ForeShowHeadView) findViewById(R.id.foreshow_head);
        this.c = (RecycleImageView) findViewById(R.id.countdown);
    }

    public void mc(d r3) {
        u.Y(r3);
        u.X(r3, 1000);
    }

    public Animator pc() {
        ObjectAnimator r0 = g.b(this, "alpha", new float[]{1.0f, 0.0f});
        r0.setDuration(800);
        r0.setInterpolator(j);
        r0.addListener(new c(this));
        return r0;
    }

    public AnimatorSet qc() {
        AnimatorSet r0 = f.a();
        com.yy.base.ani.a.c(r0, this, "");
        ObjectAnimator r2 = g.b(this, "alpha", new float[]{0.5f, 1.0f});
        ObjectAnimator r3 = g.b(this, "scaleX", new float[]{0.5f, 1.0f});
        ObjectAnimator r1 = g.b(this, "scaleY", new float[]{0.5f, 1.0f});
        r0.play(r2).with(r3).with(r1);
        r0.setDuration(800);
        r0.setInterpolator(j);
        r0.addListener(new b(this));
        return r0;
    }

    public void setCountdownFinishCallback(e r1) {
        this.f = r1;
    }

    public void wc() {
        setVisibility(0);
        this.h.start();
    }

    public void xc() {
        this.a = 3;
        this.c.setVisibility(0);
        this.c.setImageResource(this.d[getIndex()]);
        d r0 = this.g;
        if (r0 == null) goto L5;
        u.Y(r0);
    L5:
        d r1 = new d(this);
        this.g = r1;
        mc(r1);
    }
}
