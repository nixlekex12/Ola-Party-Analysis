package com.yy.hiyo.wallet.prop.common.combo;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.h;
import com.opensource.svgaplayer.z;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.CircleProgressView;

/* JADX INFO: loaded from: classes9.dex */
public class ComboBtnView extends YYFrameLayout {
    private SVGAImageView a;
    private com.yy.hiyo.wallet.prop.common.combo.c b;
    private h c;
    private h d;
    private CircleProgressView f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private YYTextView k;
    private ConstraintLayout l;
    private ProgressBar m;
    private YYTextView n;
    private ValueAnimator o;
    private Runnable p;
    private Runnable q;
    private Runnable r;
    private ValueAnimator.AnimatorUpdateListener s;

    class a implements Runnable {
        final /* synthetic */ ComboBtnView a;

        a(ComboBtnView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ComboBtnView.hc(this.a) == false) goto L5;
            return;
        L5:
            if (ComboBtnView.jc(this.a) == null) goto L9;
            ComboBtnView.jc(this.a).onFinish();
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ ComboBtnView a;

        b(ComboBtnView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ComboBtnView.mc(this.a) == null) goto L6;
            ComboBtnView.qc(this.a).setImageDrawable(ComboBtnView.mc(this.a));
            ComboBtnView.qc(this.a).A();
            ComboBtnView.uc(this.a).setVisibility(0);
            ComboBtnView.uc(this.a).g(CrashConfig.DEFAULT_ANR_WATCHDOG_INTERVAL);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ ComboBtnView a;

        c(ComboBtnView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ComboBtnView.wc(this.a).setVisibility(4);
            ComboBtnView.xc(this.a).setVisibility(4);
        }
    }

    class d implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ ComboBtnView a;

        d(ComboBtnView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r3) {
            ComboBtnView.pc(this.a, new h(r3));
            if (ComboBtnView.Ac(this.a) == false) goto L5;
            return;
        L5:
            if (ComboBtnView.qc(this.a) == null) goto L9;
            ComboBtnView.qc(this.a).setImageDrawable(ComboBtnView.mc(this.a));
            ComboBtnView.qc(this.a).A();
            ComboBtnView.uc(this.a).g(CrashConfig.DEFAULT_ANR_WATCHDOG_INTERVAL);
            return;
        }
    }

    class e implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ ComboBtnView a;

        e(ComboBtnView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r3) {
            ComboBtnView.Cc(this.a, new h(r3));
            if (ComboBtnView.Ac(this.a) == true) goto L5;
            return;
        L5:
            if (ComboBtnView.qc(this.a) == null) goto L9;
            ComboBtnView.qc(this.a).setImageDrawable(ComboBtnView.Bc(this.a));
            ComboBtnView.qc(this.a).A();
            return;
        }
    }

    class f implements View.OnTouchListener {
        final /* synthetic */ ComboBtnView a;

        f(ComboBtnView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View r3, MotionEvent r4) {
            int r5 = r4.getAction();
            if (r5 == 0) goto L9;
            if (r5 != 1) goto L6;
        L8:
            ComboBtnView.lc(this.a, r3);
        L10:
            return true;
        L6:
            if (r5 == 3) goto L8;
        L9:
            ComboBtnView.Ec(this.a, r3);
            goto L10
        }
    }

    class g implements Runnable {
        final /* synthetic */ ComboBtnView a;

        g(ComboBtnView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ComboBtnView.jc(this.a).onClick();
        }
    }

    public ComboBtnView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.p = new a(this);
        this.q = new b(this);
        this.r = new c(this);
        this.s = new com.yy.hiyo.wallet.prop.common.combo.b(this);
        Jc(r1);
    }

    public ComboBtnView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.p = new a(this);
        this.q = new b(this);
        this.r = new c(this);
        this.s = new com.yy.hiyo.wallet.prop.common.combo.b(this);
        Jc(r1);
    }

    public ComboBtnView(Context r2, boolean r3, boolean r4) {
        super(r2);
        this.p = new a(this);
        this.q = new b(this);
        this.r = new c(this);
        this.s = new com.yy.hiyo.wallet.prop.common.combo.b(this);
        this.i = r3;
        this.j = r4;
        Jc(r2);
    }

    static /* synthetic */ boolean Ac(ComboBtnView r0) {
        return r0.g;
    }

    static /* synthetic */ h Bc(ComboBtnView r0) {
        return r0.d;
    }

    static /* synthetic */ h Cc(ComboBtnView r0, h r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ void Ec(ComboBtnView r0, View r1) {
        r0.Fc(r1);
    }

    private void Fc(View r4) {
        this.g = true;
        u.Z(this.r);
        this.k.setVisibility(4);
        if (this.f.getVisibility() != 0) goto L5;
        this.f.setVisibility(8);
    L5:
        this.f.d();
        h r5 = this.d;
        if (r5 == null) goto L8;
        this.a.setImageDrawable(r5);
        this.a.A();
    L8:
        ValueAnimator r6 = this.o;
        if (r6 == null) goto L11;
        r6.end();
    L11:
        ValueAnimator r7 = com.yy.base.ani.h.ofFloat(new float[]{1.0f, 1.5f, 1.0f});
        this.o = r7;
        com.yy.base.ani.a.c(r7, this, "");
        this.o.addUpdateListener(this.s);
        this.o.setDuration(200);
        this.o.start();
        if (this.i == false) goto L15;
        this.b.a(100, 10);
        return;
    }

    private void Ic(View r3) {
        this.g = false;
        if (this.c == null) goto L6;
        u.Z(this.q);
        u.X(this.q, 200);
    L6:
        if (this.h == false) goto L8;
        return;
    L8:
        if (this.b == null) goto L12;
        Sc();
        post(new g(this));
        return;
    }

    private void Jc(Context r4) {
        LayoutInflater.from(r4).inflate(R.layout.layout_combo_btn, this);
        if (this.j == false) goto L5;
        int r0 = w0.d(16.0f);
        setPadding(r0, 0, r0, 0);
    L5:
        this.a = (SVGAImageView) findViewById(R.id.combo_btn);
        this.l = (ConstraintLayout) findViewById(R.id.ll_new_combo_tips);
        this.m = (ProgressBar) findViewById(R.id.progressBar);
        this.n = (YYTextView) findViewById(R.id.tv_progress);
        this.f = (CircleProgressView) findViewById(R.id.circle_progress_fill_in);
        this.k = (YYTextView) findViewById(R.id.combo_tips_tv);
        FontUtils.d(this.n, FontUtils.b(FontUtils.FontType.HagoNumber));
        Tc();
        DyResLoader r1 = DyResLoader.a;
        r1.j(r4, com.yy.hiyo.wallet.a.b, new d(this));
        r1.j(r4, com.yy.hiyo.wallet.a.c, new e(this));
        Sc();
    }

    private /* synthetic */ void Mc(ValueAnimator r3) {
        Float r4 = (Float) r3.getAnimatedValue();
        if (Float.isNaN(r4.floatValue()) == false) goto L5;
        return;
    L5:
        if (Float.isInfinite(r4.floatValue()) == true) goto L10;
        this.a.setScaleX(r4.floatValue());
        this.a.setScaleY(r4.floatValue());
        this.f.setScaleX(r4.floatValue());
        this.f.setScaleY(r4.floatValue());
        return;
    }

    private void Sc() {
        u.Z(this.p);
        u.X(this.p, 5000);
    }

    private void Tc() {
        this.a.setOnTouchListener(new f(this));
    }

    public static /* synthetic */ void gc(ComboBtnView r0, ValueAnimator r1) {
        r0.Mc(r1);
    }

    static /* synthetic */ boolean hc(ComboBtnView r0) {
        return r0.h;
    }

    static /* synthetic */ com.yy.hiyo.wallet.prop.common.combo.c jc(ComboBtnView r0) {
        return r0.b;
    }

    static /* synthetic */ void lc(ComboBtnView r0, View r1) {
        r0.Ic(r1);
    }

    static /* synthetic */ h mc(ComboBtnView r0) {
        return r0.c;
    }

    static /* synthetic */ h pc(ComboBtnView r0, h r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ SVGAImageView qc(ComboBtnView r0) {
        return r0.a;
    }

    static /* synthetic */ CircleProgressView uc(ComboBtnView r0) {
        return r0.f;
    }

    static /* synthetic */ YYTextView wc(ComboBtnView r0) {
        return r0.k;
    }

    static /* synthetic */ ConstraintLayout xc(ComboBtnView r0) {
        return r0.l;
    }

    public void Kc() {
        this.k.setVisibility(4);
        this.l.setVisibility(4);
    }

    public void Nc(Spanned r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        this.k.setVisibility(4);
        return;
    L6:
        this.l.setVisibility(4);
        this.k.setVisibility(0);
        this.k.setText(r3);
        u.Z(this.r);
        u.X(this.r, 5000);
    }

    public void Oc(String r3, int r4) {
        this.k.setVisibility(4);
        this.l.setVisibility(0);
        this.n.setText(r3);
        this.m.setProgress(r4);
    }

    public void destroy() {
        this.h = true;
        u.Z(this.p);
        SVGAImageView r0 = this.a;
        if (r0 == null) goto L7;
        r0.I();
        ValueAnimator r1 = this.o;
        if (r1 == null) goto L7;
        r1.end();
    L7:
        this.a = null;
        this.d = null;
        this.c = null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r2) {
        if (this.k.getVisibility() != 0) goto L7;
        this.k.setVisibility(4);
        u.Z(this.r);
        return false;
    L7:
        return false;
    }

    public void setCallback(com.yy.hiyo.wallet.prop.common.combo.c r1) {
        this.b = r1;
    }
}
