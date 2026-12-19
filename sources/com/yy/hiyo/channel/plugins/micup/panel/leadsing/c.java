package com.yy.hiyo.channel.plugins.micup.panel.leadsing;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.CountDownTimer;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import com.live.party.R;
import com.yy.appbase.util.a0;
import com.yy.appbase.util.b0;
import com.yy.base.featurelog.d;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.d1;
import com.yy.base.utils.q1;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.plugins.micup.interfaces.f;
import com.yy.hiyo.channel.plugins.micup.panel.widget.MicUpHeartView;
import com.yy.hiyo.channel.plugins.micup.panel.widget.MicUpPanelCircleView;
import com.yy.weight.image.CircleImageView;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public class c extends BaseMicUpLeadSingView implements View.OnClickListener, f {
    private com.yy.hiyo.channel.plugins.micup.panel.c k;
    private CountDownTimer l;
    private CircleImageView m;
    private YYTextView n;
    private RecycleImageView o;
    private YYTextView p;
    private MicUpHeartView q;
    private YYTextView r;
    private YYTextView s;
    private MicUpPanelCircleView t;
    private int u;
    private boolean v;

    class a extends CountDownTimer {
        final /* synthetic */ c a;

        a(c r1, long r2, long r4) {
            this.a = r1;
            super(r2, r4);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.a.s3();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long r3) {
            if (c.B3(this.a) == null) goto L6;
            c.B3(this.a).setProgressVisibility(true);
            int r4 = (int) (((long) c.C3(this.a)) - r3);
            c.B3(this.a).jc(r4, c.C3(this.a));
            return;
        }
    }

    public c(Context r1, AttributeSet r2, int r3, com.yy.hiyo.channel.plugins.micup.panel.c r4) {
        super(r1, r2, r3);
        this.u = 7000;
        setBackgroundResource(R.drawable.bg_mic_up_incomplete_panel);
        this.k = r4;
    }

    public c(Context r2, AttributeSet r3, com.yy.hiyo.channel.plugins.micup.panel.c r4) {
        this(r2, r3, 0, r4);
    }

    public c(Context r2, com.yy.hiyo.channel.plugins.micup.panel.c r3) {
        this(r2, null, r3);
    }

    static /* synthetic */ MicUpPanelCircleView B3(c r0) {
        return r0.t;
    }

    static /* synthetic */ int C3(c r0) {
        return r0.u;
    }

    private /* synthetic */ void H3() {
        M3(1, 0);
    }

    private void J3() {
        if (d1.g("key_micup_first_play_get_guide", true) == false) goto L6;
        v3(this.t, R.string.short_tips_tap_get);
        return;
    }

    @SuppressLint({"MissingPermission"})
    private void K3() {
        Vibrator r0 = q1.p(getContext());
        if (r0 != null) goto L5;
        return;
    L5:
        if (Build.VERSION.SDK_INT < 26) goto L7;
        b0.a(r0, a0.a(200, -1));
        return;
    L7:
        r0.vibrate(200);
    }

    private void L3() {
        CountDownTimer r0 = this.l;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.l = new a(this, this.u + 50, 100).start();
    }

    public static /* synthetic */ void y3(c r0) {
        r0.L3();
    }

    public static /* synthetic */ void z3(c r0) {
        r0.H3();
    }

    @UiThread
    public void D3() {
        MicUpPanelCircleView r0 = this.t;
        if (r0 == null) goto L6;
        r0.setClickable(true);
        return;
    }

    @UiThread
    public void M3(int r3, int r4) {
        if (r3 != 0) goto L6;
        this.t.hc(0);
        this.t.setTag(0);
        this.t.setClickable(false);
        this.t.setProgressVisibility(false);
        this.t.gc(new com.yy.hiyo.channel.plugins.micup.panel.leadsing.a(this));
        return;
    L6:
        if (r3 != 1) goto L15;
        com.yy.hiyo.channel.plugins.micup.panel.c r5 = this.k;
        if (r5 != null) goto L10;
        return;
    L10:
        if (r5.getState() != 1) goto L21;
        this.t.setTag(1);
        J3();
        this.t.setClickable(true);
        this.t.hc(R.drawable.icon_mic_up_get);
    L19:
        L3();
        return;
    L21:
        return;
    L15:
        if (r3 != 2) goto L23;
        this.t.setTag(2);
        this.t.hc(R.drawable.icon_mic_up_out);
        this.t.setClickable(false);
        if (this.v == false) goto L19;
        this.t.setProgressVisibility(false);
        postDelayed(new b(this), 3000);
        this.v = false;
        return;
    }

    @UiThread
    public void N3(int r2) {
        this.q.setLeftLifeValue(r2);
        if (r2 > 0) goto L5;
        this.v = true;
        M3(2, 0);
        return;
    L5:
        M3(0, 0);
    }

    @UiThread
    public void O3(@NonNull com.yy.hiyo.channel.plugins.micup.bean.f r6) {
        if (r6 != null) goto L6;
        d.a("FTMicUpPanel", "updateSongInfo songInfo == null.", new Object[0]);
        return;
    L6:
        int r1 = r6.f * 1000;
        if (r1 <= 0) goto L9;
        this.u = r1;
    L9:
        g.S(this.m, r6.c, R.drawable.icon_avatar_default_male, R.drawable.icon_avatar_default_male);
        this.n.setText(r6.d);
        this.p.setText(r6.b);
        this.r.setText("");
        this.s.setText("");
        List<String> r7 = r6.g;
        if (r.f(r7) == false) goto L12;
        return;
    L12:
        int r2 = r7.size();
        int r3 = 0;
    L13:
        if (r3 >= r2) goto L24;
        if (r3 != 0) goto L18;
        String r4 = r7.get(0);
        YYTextView r5 = this.r;
    L16:
        r5.setText(r4);
        r3 = r3 + 1;
        goto L13
    L18:
        if (r3 != 1) goto L21;
        r4 = r7.get(1);
        r5 = this.s;
        goto L16
    L21:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.leadsing.BaseMicUpLeadSingView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        int r3 = r2.getId();
        if (r3 != R.id.iv_copyright) goto L8;
        w3(this.o, R.string.tips_mic_up_copy_right);
        return;
    L8:
        if (r3 != R.id.iv_rules) goto L13;
        com.yy.hiyo.channel.plugins.micup.panel.c r4 = this.k;
        if (r4 == null) goto L24;
        r4.g();
        return;
    L24:
        return;
    L13:
        if (r3 != R.id.iv_function) goto L26;
        MicUpPanelCircleView r5 = this.t;
        if (r5 != null) goto L17;
    L19:
        com.yy.hiyo.channel.plugins.micup.panel.c r6 = this.k;
        if (r6 == null) goto L27;
        r6.c();
        return;
    L27:
        return;
    L17:
        if (((Integer) r5.getTag()).intValue() != 1) goto L19;
        K3();
        this.t.setClickable(false);
        goto L19
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.f
    public void onDestroy() {
        CountDownTimer r0 = this.l;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.v = false;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.leadsing.BaseMicUpLeadSingView, com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        s3();
        super.onDetachedFromWindow();
    }

    @Override // com.yy.hiyo.channel.plugins.micup.panel.leadsing.BaseMicUpLeadSingView
    protected void r3(Context r2) {
        LayoutInflater.from(r2).inflate(R.layout.layout_mic_up_lead_sing_channel, this);
        this.m = (CircleImageView) findViewById(R.id.iv_avatar);
        this.n = (YYTextView) findViewById(R.id.tv_song_name);
        this.o = (RecycleImageView) findViewById(R.id.iv_copyright);
        this.p = (YYTextView) findViewById(R.id.tv_singer_name);
        this.q = (MicUpHeartView) findViewById(R.id.view_life_container);
        RecycleImageView r3 = (RecycleImageView) findViewById(R.id.iv_rules);
        this.r = (YYTextView) findViewById(R.id.tv_first_lyric);
        this.s = (YYTextView) findViewById(R.id.tv_second_lyric);
        this.t = (MicUpPanelCircleView) findViewById(R.id.iv_function);
        r3.setOnClickListener(this);
        this.o.setOnClickListener(this);
        this.t.setOnClickListener(this);
        this.t.setClickable(false);
    }

    @UiThread
    public void setCurrentRound(int r1) {
        setProgress(r1);
    }

    @UiThread
    public void setMaxRound(int r1) {
        setMaxProgress(r1);
    }
}
