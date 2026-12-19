package com.yy.hiyo.wallet.redpacket.room.presenter.flow.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.LinearInterpolator;
import com.live.party.R;
import com.yy.base.ani.f;
import com.yy.base.ani.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes9.dex */
public class RedPacketFloatingBannerView extends YYFrameLayout {
    int a;
    YYTextView b;
    private int[] c;
    c d;
    d f;
    protected AnimatorSet g;
    protected AnimatorSet h;

    class a extends AnimatorListenerAdapter {
        final /* synthetic */ RedPacketFloatingBannerView a;

        a(RedPacketFloatingBannerView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r1) {
            super.onAnimationEnd(r1);
            d r2 = this.a.f;
            if (r2 == null) goto L5;
            r2.K2();
        L5:
            this.a.wc();
        }
    }

    class b extends AnimatorListenerAdapter {
        final /* synthetic */ RedPacketFloatingBannerView a;

        b(RedPacketFloatingBannerView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r1) {
            super.onAnimationEnd(r1);
            d r2 = this.a.f;
            if (r2 == null) goto L6;
            r2.u9();
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ RedPacketFloatingBannerView a;

        c(RedPacketFloatingBannerView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            RedPacketFloatingBannerView r0 = this.a;
            int r1 = r0.a - 1;
            r0.a = r1;
            if (r1 < 0) goto L11;
            r0.b.setText(RedPacketFloatingBannerView.gc(r0, r1));
            RedPacketFloatingBannerView r2 = this.a;
            if (r2.a <= 0) goto L7;
            r2.jc(this);
            return;
        L7:
            r2.b.setVisibility(8);
            RedPacketFloatingBannerView.hc(this.a);
            d r3 = this.a.f;
            if (r3 == null) goto L13;
            r3.U();
            return;
        L13:
            return;
        }
    }

    public interface d {
        void K2();

        void U();

        void u9();
    }

    public RedPacketFloatingBannerView(Context r1) {
        super(r1);
        this.c = new int[]{R.drawable.red_packet_yellow_0, R.drawable.red_packet_yellow_1, R.drawable.red_packet_yellow_2, R.drawable.red_packet_yellow_3, R.drawable.red_packet_yellow_4, R.drawable.red_packet_yellow_5, R.drawable.red_packet_yellow_6, R.drawable.red_packet_yellow_7, R.drawable.red_packet_yellow_8, R.drawable.red_packet_yellow_9};
        this.g = mc();
        this.h = lc();
        initView();
    }

    public RedPacketFloatingBannerView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.c = new int[]{R.drawable.red_packet_yellow_0, R.drawable.red_packet_yellow_1, R.drawable.red_packet_yellow_2, R.drawable.red_packet_yellow_3, R.drawable.red_packet_yellow_4, R.drawable.red_packet_yellow_5, R.drawable.red_packet_yellow_6, R.drawable.red_packet_yellow_7, R.drawable.red_packet_yellow_8, R.drawable.red_packet_yellow_9};
        this.g = mc();
        this.h = lc();
        initView();
    }

    static /* synthetic */ SpannableStringBuilder gc(RedPacketFloatingBannerView r0, int r1) {
        return r0.qc(r1);
    }

    static /* synthetic */ void hc(RedPacketFloatingBannerView r0) {
        r0.hideView();
    }

    private void hideView() {
        this.h.start();
    }

    private ImageSpan pc(int r7, int[] r8) {
        if (r8 != null) goto L4;
    L7:
        Drawable r9 = getContext().getResources().getDrawable(r8[r7]);
        double r0 = w0.d(22.0f);
        r9.setBounds(0, 0, (int) (((((double) r9.getIntrinsicWidth()) * 1.0d) / ((double) r9.getIntrinsicHeight())) * r0), (int) r0);
        return new ImageSpan(r9);
    L4:
        if (r7 < r8.length) goto L7;
        return null;
    }

    private SpannableStringBuilder qc(int r5) {
        SpannableStringBuilder r0 = new SpannableStringBuilder();
        r0.append(String.valueOf(r5));
        int r6 = 0;
    L4:
        if (r6 >= r0.length()) goto L6;
        ImageSpan r1 = pc(Integer.valueOf(String.valueOf(r0.charAt(r6))).intValue(), this.c);
        int r2 = r6 + 1;
        r0.setSpan(r1, r6, r2, 34);
        r6 = r2;
        goto L4
    L6:
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_floating_banner, this, true);
        this.b = (YYTextView) findViewById(R.id.tv_timer);
    }

    public void jc(c r3) {
        u.Y(r3);
        u.X(r3, 1000);
    }

    public AnimatorSet lc() {
        AnimatorSet r0 = f.a();
        com.yy.base.ani.a.c(r0, this, "");
        r0.play(g.b(this, "alpha", new float[]{1.0f, 0.0f})).with(g.b(this, "translationY", new float[]{0.0f, -w0.d(90.0f)}));
        r0.setDuration(500);
        r0.addListener(new b(this));
        return r0;
    }

    public AnimatorSet mc() {
        AnimatorSet r0 = f.a();
        com.yy.base.ani.a.c(r0, this, "");
        r0.play(g.b(this, "alpha", new float[]{0.0f, 1.0f})).with(g.b(this, "translationY", new float[]{-w0.d(90.0f), 0.0f}));
        r0.setDuration(800);
        r0.setInterpolator(new LinearInterpolator());
        r0.addListener(new a(this));
        return r0;
    }

    public void setCountDownNum(int r1) {
        this.a = r1;
    }

    public void setFloatingBannerViewCallback(d r1) {
        this.f = r1;
    }

    public void uc() {
        this.g.start();
    }

    public void wc() {
        if (this.a != 0) goto L5;
        this.a = 10;
    L5:
        this.b.setVisibility(0);
        this.b.setText(qc(this.a));
        c r0 = this.d;
        if (r0 == null) goto L8;
        u.Y(r0);
    L8:
        c r1 = new c(this);
        this.d = r1;
        jc(r1);
    }
}
