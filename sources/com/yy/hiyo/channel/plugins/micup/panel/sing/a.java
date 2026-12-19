package com.yy.hiyo.channel.plugins.micup.panel.sing;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.annotation.UiThread;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.featurelog.d;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.i;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.micup.interfaces.f;
import com.yy.hiyo.channel.plugins.micup.panel.c;
import com.yy.hiyo.channel.plugins.micup.panel.widget.MicUpHeartView;
import com.yy.hiyo.channel.plugins.micup.panel.widget.MicUpPanelCircleView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.g;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public class a extends YYConstraintLayout implements View.OnClickListener, f {
    private CountDownTimer d;
    private c f;
    private YYTextView g;
    private YYTextView h;
    private MicUpHeartView i;
    private YYTextView j;
    private YYTextView k;
    private MicUpPanelCircleView l;
    private SVGAImageView m;
    private g n;
    private YYTextView o;
    protected boolean p;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.micup.panel.sing.a$a, reason: collision with other inner class name */
    class CountDownTimerC1598a extends CountDownTimer {
        final /* synthetic */ a a;

        CountDownTimerC1598a(a r1, long r2, long r4) {
            this.a = r1;
            super(r2, r4);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (a.t3(this.a) == null) goto L6;
            a.t3(this.a).f();
            return;
        }

        @Override // android.os.CountDownTimer
        public void onTick(long r3) {
            if (a.r3(this.a) != null) goto L5;
            return;
        L5:
            if (a.r3(this.a).getVisibility() != 0) goto L11;
            int r4 = (int) ((20000 - r3) + 1);
            a.r3(this.a).jc(r4, 20000);
            if (r4 <= 6000) goto L12;
            a.s3(this.a);
            return;
        L12:
            return;
        }
    }

    public a(Context r1, AttributeSet r2, int r3, c r4) {
        super(r1, r2, r3);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setBackgroundResource(R.drawable.bg_mic_up_incomplete_panel);
        this.f = r4;
        u3(r1);
        v3();
    }

    public a(Context r2, AttributeSet r3, c r4) {
        this(r2, r3, 0, r4);
    }

    public a(Context r2, c r3) {
        this(r2, null, r3);
    }

    static /* synthetic */ MicUpPanelCircleView r3(a r0) {
        return r0.l;
    }

    static /* synthetic */ void s3(a r0) {
        r0.y3();
    }

    static /* synthetic */ c t3(a r0) {
        return r0.f;
    }

    private void u3(Context r3) {
        LayoutInflater.from(r3).inflate(R.layout.view_mic_up_sing_channel, this);
        this.g = (YYTextView) findViewById(R.id.tv_first_lead_lyric);
        this.h = (YYTextView) findViewById(R.id.tv_second_lead_lyric);
        this.i = (MicUpHeartView) findViewById(R.id.view_life_container);
        RecycleImageView r4 = (RecycleImageView) findViewById(R.id.iv_rules);
        this.j = (YYTextView) findViewById(R.id.tv_first_lyric);
        this.k = (YYTextView) findViewById(R.id.tv_second_lyric);
        MicUpPanelCircleView r0 = (MicUpPanelCircleView) findViewById(R.id.iv_function);
        this.l = r0;
        r0.hc(R.drawable.icon_mic_up_done);
        this.m = (SVGAImageView) findViewById(R.id.svga_recognizing);
        r4.setOnClickListener(this);
        this.l.setOnClickListener(this);
    }

    private void v3() {
        View r0 = View.inflate(getContext(), R.layout.view_mic_up_pop_channel, null);
        this.o = (YYTextView) r0.findViewById(R.id.tv_tip);
        BubbleStyle r1 = (BubbleStyle) r0.findViewById(R.id.pop_container);
        r1.setFillColor(i.e("#FF25D572"));
        r1.setCornerRadius(w0.d(5.0f));
        g r2 = new g(r0, r1);
        this.n = r2;
        r2.l(false);
        this.n.m(false);
    }

    private void w3(@NonNull View r2, @StringRes int r3) {
        if (this.p == false) goto L5;
        return;
    L5:
        this.o.setText(x0.k(r3));
        this.n.q(r2, BubbleStyle.ArrowDirection.Right);
    }

    private void y3() {
        g r0 = this.n;
        if (r0 == null) goto L8;
        if (r0.isShowing() == false) goto L8;
        return;
    L8:
        if (d1.g("key_mic_up_submit_tip", true) == false) goto L11;
        w3(this.l, R.string.tips_mic_up_tap_finish);
        d1.u("key_mic_up_submit_tip", false);
        return;
    }

    private void z3() {
        CountDownTimer r0 = this.d;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.d = new CountDownTimerC1598a(this, 20050, 100).start();
    }

    @UiThread
    public void B3(int r3) {
        MicUpHeartView r0 = this.i;
        if (r0 == null) goto L5;
        r0.setLeftLifeValue(r3);
        return;
    L5:
        d.a("FTMicUpPanel", "updateLeftLifeValue mMicUpHeartView == null.", new Object[0]);
    }

    @UiThread
    public void C3() {
        CountDownTimer r0 = this.d;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        MicUpPanelCircleView r1 = this.l;
        if (r1 == null) goto L8;
        r1.setVisibility(8);
    L8:
        SVGAImageView r2 = this.m;
        if (r2 == null) goto L12;
        r2.setVisibility(0);
        DyResLoader.a.m(this.m, com.yy.hiyo.channel.plugins.micup.a.g, true);
        return;
    }

    @UiThread
    public void D3(@NonNull List<String> r7, @NonNull List<String> r8) {
        if (r.f(r7) == true) goto L13;
        int r0 = r7.size();
        int r3 = 0;
    L5:
        if (r3 >= r0) goto L13;
        if (r3 != 0) goto L9;
        String r4 = r7.get(0);
        YYTextView r5 = this.g;
    L8:
        r5.setText(r4);
        r3 = r3 + 1;
        goto L5
    L9:
        if (r3 != 1) goto L13;
        r4 = r7.get(1);
        r5 = this.h;
    L13:
        if (r.f(r8) == true) goto L22;
        int r9 = r8.size();
        int r1 = 0;
    L15:
        if (r1 >= r9) goto L22;
        if (r1 != 0) goto L19;
        String r6 = r8.get(0);
        YYTextView r10 = this.j;
    L18:
        r10.setText(r6);
        r1 = r1 + 1;
        goto L15
    L19:
        if (r1 != 1) goto L22;
        r6 = r8.get(1);
        r10 = this.k;
    L22:
        SVGAImageView r11 = this.m;
        if (r11 != null) goto L25;
    L27:
        MicUpPanelCircleView r12 = this.l;
        if (r12 != null) goto L30;
    L32:
        z3();
        return;
    L30:
        if (r12.getVisibility() == 0) goto L32;
        this.l.setVisibility(0);
        goto L32
    L25:
        if (r11.getVisibility() != 0) goto L27;
        this.m.setVisibility(8);
        goto L27
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.p = false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        int r3 = r2.getId();
        if (r3 != R.id.iv_rules) goto L10;
        c r4 = this.f;
        if (r4 == null) goto L24;
        r4.g();
        return;
    L24:
        return;
    L10:
        if (r3 != R.id.iv_function) goto L26;
        MicUpPanelCircleView r5 = this.l;
        if (r5 != null) goto L14;
    L17:
        c r6 = this.f;
        if (r6 == null) goto L20;
        r6.f();
    L20:
        CountDownTimer r7 = this.d;
        if (r7 == null) goto L27;
        r7.cancel();
        return;
    L27:
        return;
    L14:
        if (r5.getProgress() > 6000) goto L17;
        ToastUtils.l(getContext(), R.string.short_tips_sing_longer);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.f
    public void onDestroy() {
        SVGAImageView r0 = this.m;
        if (r0 != null) goto L5;
    L7:
        CountDownTimer r1 = this.d;
        if (r1 == null) goto L11;
        r1.cancel();
        return;
    L11:
        return;
    L5:
        if (r0.m() == false) goto L7;
        this.m.I();
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.p = true;
        g r0 = this.n;
        if (r0 == null) goto L5;
        r0.dismiss();
    L5:
        super.onDetachedFromWindow();
    }
}
