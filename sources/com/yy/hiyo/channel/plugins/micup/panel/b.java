package com.yy.hiyo.channel.plugins.micup.panel;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.yy.base.ani.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.plugins.micup.interfaces.f;
import com.yy.hiyo.channel.plugins.micup.panel.countdown.MicUpCountDownView;
import com.yy.hiyo.channel.plugins.micup.panel.determine.MicUpAudienceDetermineView;
import com.yy.hiyo.channel.plugins.micup.panel.determine.MicUpDetermineView;
import com.yy.hiyo.channel.plugins.micup.panel.flyingscreen.MicUpGetChanceView;
import com.yy.hiyo.channel.plugins.micup.panel.flyingscreen.MicUpNextSongView;
import com.yy.hiyo.channel.plugins.micup.panel.flyingscreen.MicUpNoChanceView;
import com.yy.hiyo.channel.plugins.micup.panel.leadsing.MicUpAudienceLeadSingView;
import com.yy.hiyo.channel.plugins.micup.panel.sing.MicUpAudienceSingView;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public class b extends YYFrameLayout implements f {
    private static final FrameLayout.LayoutParams m = null;
    private static final int n = 0;
    private c a;
    private MicUpCountDownView b;
    private com.yy.hiyo.channel.plugins.micup.panel.leadsing.c c;
    private MicUpAudienceLeadSingView d;
    private com.yy.hiyo.channel.plugins.micup.panel.sing.a f;
    private MicUpAudienceSingView g;
    private MicUpGetChanceView h;
    private MicUpNextSongView i;
    private MicUpNoChanceView j;
    private MicUpDetermineView k;
    private MicUpAudienceDetermineView l;

    class a extends com.yy.appbase.callback.f {
        final /* synthetic */ int a;
        final /* synthetic */ b b;

        a(b r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void a(a r0, int r1) {
            r0.b(r1);
        }

        private /* synthetic */ void b(int r2) {
            if (r2 == 0) goto L20;
            if (r2 == 1) goto L17;
            if (r2 == 2) goto L14;
            if (r2 == 3) goto L11;
            return;
        L11:
            if (b.gc(this.b) == null) goto L23;
            b.gc(this.b).m();
            return;
        L23:
            return;
        L14:
            if (b.gc(this.b) == null) goto L25;
            b.gc(this.b).k();
            return;
        L25:
            return;
        L17:
            if (b.gc(this.b) == null) goto L27;
            b.gc(this.b).j();
            return;
        L27:
            return;
        L20:
            if (b.gc(this.b) == null) goto L29;
            b.gc(this.b).h();
            return;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r5) {
            b r6 = this.b;
            final int r0 = this.a;
            r6.postDelayed(new com.yy.hiyo.channel.plugins.micup.panel.a(this, r0), 3000);
        }
    }

    static {
        m = new FrameLayout.LayoutParams(-1, -1, 17);
        n = w0.d(10.0f);
    }

    public b(Context r1, AttributeSet r2, int r3, c r4) {
        super(r1, r2, r3);
        setClipChildren(false);
        setClipToPadding(false);
        this.a = r4;
        createView(r1);
    }

    public b(Context r2, AttributeSet r3, c r4) {
        this(r2, r3, 0, r4);
    }

    public b(Context r2, c r3) {
        this(r2, null, r3);
    }

    private void Ic(@NonNull View r3, int r4) {
        ObjectAnimator r5 = g.b(r3, "translationX", new float[]{-400.0f, 0.0f});
        r5.setDuration(400);
        r5.setInterpolator(new AccelerateDecelerateInterpolator());
        r5.addListener(new a(this, r4));
        r5.start();
    }

    private void Jc() {
        MicUpCountDownView r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isAttachToWindow() == false) goto L9;
        this.b.jc();
        return;
    }

    private void createView(Context r3) {
        this.b = new MicUpCountDownView(r3);
        this.c = new com.yy.hiyo.channel.plugins.micup.panel.leadsing.c(r3, this.a);
        MicUpAudienceLeadSingView r0 = new MicUpAudienceLeadSingView(r3);
        this.d = r0;
        r0.setUICallback(this.a);
        this.h = new MicUpGetChanceView(r3);
        this.i = new MicUpNextSongView(r3);
        this.j = new MicUpNoChanceView(r3);
        this.f = new com.yy.hiyo.channel.plugins.micup.panel.sing.a(r3, this.a);
        MicUpAudienceSingView r1 = new MicUpAudienceSingView(r3);
        this.g = r1;
        r1.setUICallback(this.a);
        MicUpDetermineView r2 = new MicUpDetermineView(r3);
        this.k = r2;
        r2.setUICallback(this.a);
        MicUpAudienceDetermineView r4 = new MicUpAudienceDetermineView(r3);
        this.l = r4;
        r4.setUICallback(this.a);
    }

    static /* synthetic */ c gc(b r0) {
        return r0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void jc(ViewGroup r4) {
        if ((r4 instanceof f) == false) goto L5;
        ((f) r4).onDestroy();
    L5:
        int r0 = 0;
    L7:
        if (r0 >= r4.getChildCount()) goto L15;
        KeyEvent.Callback r1 = r4.getChildAt(r0);
        if ((r1 instanceof ViewGroup) == false) goto L12;
        jc((ViewGroup) r1);
    L14:
        r0 = r0 + 1;
        goto L7
    L12:
        if ((r1 instanceof f) == false) goto L14;
        ((f) r1).onDestroy();
        goto L14
    }

    public void Ac(@NonNull String r3, @NonNull String r4) {
        removeAllViews();
        addView(this.h, m);
        this.h.s3(r3, true, r4);
        Ic(this.h, 0);
    }

    public void Bc(int r3, int r4) {
        removeAllViews();
        addView(this.i, m);
        this.i.gc(r3, r4);
        Ic(this.i, 3);
    }

    public void Cc(@NonNull String r3, @NonNull String r4) {
        removeAllViews();
        addView(this.h, m);
        this.h.s3(r3, false, r4);
        Ic(this.h, 1);
    }

    public void Ec() {
        com.yy.hiyo.channel.plugins.micup.panel.sing.a r0 = this.f;
        if (r0 == null) goto L6;
        r0.C3();
        return;
    }

    public void Fc(List<String> r3, List<String> r4, int r5) {
        removeAllViews();
        addView(this.f, m);
        this.f.D3(r3, r4);
        this.f.B3(r5);
    }

    @Override // android.view.ViewGroup
    public void addView(View r3, int r4, ViewGroup.LayoutParams r5) {
        if ((r3 instanceof com.yy.hiyo.channel.plugins.micup.panel.leadsing.c) == false) goto L5;
    L12:
        int r0 = n;
        setPadding(r0, 0, r0, 0);
    L13:
        super.addView(r3, r4, r5);
        return;
    L5:
        if ((r3 instanceof MicUpAudienceLeadSingView) == true) goto L12;
        if ((r3 instanceof com.yy.hiyo.channel.plugins.micup.panel.sing.a) == true) goto L12;
        if ((r3 instanceof MicUpAudienceSingView) == true) goto L12;
        setPadding(0, 0, 0, 0);
        goto L13
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void hc() {
        com.yy.hiyo.channel.plugins.micup.panel.leadsing.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.D3();
        return;
    }

    public void lc() {
        removeAllViews();
        addView(this.j, m);
        Ic(this.j, 2);
    }

    public void mc(long r3, int r5, @NonNull String r6) {
        removeAllViews();
        addView(this.l, m);
        this.l.setUid(r3);
        this.l.startPlaySvga(r5, r6);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.f
    public void onDestroy() {
    }

    public void pc(com.yy.hiyo.channel.plugins.micup.bean.f r3, int r4, int r5) {
        removeAllViews();
        addView(this.d, m);
        this.d.y3(r3);
        this.d.setMaxRound(r5);
        this.d.setCurrentRound(r4);
    }

    public void qc(@NonNull String r3, long r4) {
        removeAllViews();
        addView(this.g, m);
        this.g.startPlaySvga(0, r3);
        this.g.setUid(r4);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup
    public void removeAllViews() {
        Jc();
        jc(this);
        super.removeAllViews();
    }

    public void uc(com.yy.hiyo.channel.plugins.micup.panel.countdown.a r3) {
        removeAllViews();
        addView(this.b, m);
        this.b.hc(r3);
    }

    public void wc(int r4, @NonNull String r5, int r6) {
        removeAllViews();
        addView(this.k, m);
        this.k.setUid(com.yy.appbase.account.b.n());
        this.k.startPlaySvga(r4, r5);
        this.k.updateUI(r6);
    }

    public void xc(com.yy.hiyo.channel.plugins.micup.bean.b r3) {
        removeAllViews();
        addView(this.c, m);
        this.c.O3(r3.a);
        this.c.N3(r3.b);
        this.c.setMaxRound(r3.d);
        this.c.setCurrentRound(r3.c);
    }
}
