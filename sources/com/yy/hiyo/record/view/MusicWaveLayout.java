package com.yy.hiyo.record.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.LinearInterpolator;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.live.party.R;
import com.yy.base.ani.h;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class MusicWaveLayout extends HorizontalScrollView {
    private LinearLayout a;
    private float b;
    private float c;
    private int d;
    private int f;
    private int g;
    private int h;
    private float i;
    private int j;
    private int k;
    private ValueAnimator l;
    private d m;
    private Handler n;
    private boolean o;
    private boolean p;
    private float q;
    private float r;
    private long s;
    private long t;
    private int u;
    private int v;
    private int w;
    private Paint x;

    @DontProguardClass
    public class PcmInfo {

        @SerializedName("smooth_strength_ratio")
        public final float smoothStrengthRatio;
        public final float strength;

        @SerializedName("strength_ratio")
        public final float strengthRatio;
        final /* synthetic */ MusicWaveLayout this$0;
        public final int time;

        public PcmInfo(MusicWaveLayout r1, int r2, float r3, float r4, float r5) {
            this.this$0 = r1;
            this.time = r2;
            this.strength = r3;
            this.strengthRatio = r4;
            this.smoothStrengthRatio = r5;
        }
    }

    class a implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ MusicWaveLayout a;

        a(MusicWaveLayout r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r5) {
            float r6 = ((Float) r5.getAnimatedValue()).floatValue();
            int r0 = (int) (r6 / MusicWaveLayout.b(this.a));
            m.l("MusicWaveLayout", "Index: " + r0 + " Progress: " + r6, new Object[0]);
            if (r0 < MusicWaveLayout.c(this.a).getChildCount()) goto L5;
            return;
        L5:
            int r7 = (int) (r6 % MusicWaveLayout.b(this.a));
            if (r7 >= MusicWaveLayout.d(this.a)) goto L9;
            if (r0 <= 0) goto L9;
            MusicWaveLayout.e(this.a, r0 - 1).setCurProgress(MusicWaveLayout.b(this.a));
        L9:
            MusicWaveLayout.e(this.a, r0).setCurProgress(r7);
        }
    }

    class b implements Animator.AnimatorListener {
        final /* synthetic */ MusicWaveLayout a;

        b(MusicWaveLayout r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            if (MusicWaveLayout.f(this.a) == true) goto L6;
            MusicWaveLayout.g(this.a, null);
            MusicWaveLayout.h(this.a);
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r4) {
            int r5 = MusicWaveLayout.c(this.a).getChildCount();
            int r1 = 0;
        L3:
            if (r1 >= r5) goto L5;
            MusicWaveLayout.e(this.a, r1).setCurProgress(0);
            r1 = r1 + 1;
            goto L3
        }
    }

    class c implements Runnable {
        final /* synthetic */ MusicWaveLayout a;

        c(MusicWaveLayout r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            MusicWaveLayout.h(this.a);
        }
    }

    public interface d {
        void a(int r1);

        void b(int r1, int r2);
    }

    public MusicWaveLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public MusicWaveLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.b = 20.0f;
        this.c = 15.0f;
        n(r1);
        m(r1, r2);
    }

    public static /* synthetic */ void a(MusicWaveLayout r0, int r1) {
        r0.o(r1);
    }

    static /* synthetic */ int b(MusicWaveLayout r0) {
        return r0.f;
    }

    static /* synthetic */ LinearLayout c(MusicWaveLayout r0) {
        return r0.a;
    }

    static /* synthetic */ int d(MusicWaveLayout r0) {
        return r0.w;
    }

    static /* synthetic */ MusicWaveView e(MusicWaveLayout r0, int r1) {
        return r0.l(r1);
    }

    static /* synthetic */ boolean f(MusicWaveLayout r0) {
        return r0.o;
    }

    static /* synthetic */ ValueAnimator g(MusicWaveLayout r0, ValueAnimator r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ void h(MusicWaveLayout r0) {
        r0.i();
    }

    private void i() {
        if (this.i == 0.0f) goto L8;
        m.l("MusicWaveLayout", "callMuiscPosition...", new Object[0]);
        int r0 = this.h;
        int r1 = (int) ((r0 / this.i) * this.d);
        d r2 = this.m;
        if (r2 == null) goto L9;
        r2.b(r1, r0);
        return;
    L9:
        return;
    }

    private Bitmap j(int r13) {
        float r0 = getResources().getDisplayMetrics().density;
        int r14 = (int) Math.max(1.0f, r13 / r0);
        int r1 = (int) (this.j / r0);
        Bitmap r2 = ((BitmapDrawable) androidx.appcompat.content.res.a.b(getContext(), R.drawable.music_default_pcm)).getBitmap();
        Bitmap r3 = com.yy.base.memoryrecycle.b.a(r14, r1, Bitmap.Config.ARGB_4444);
        Canvas r4 = new Canvas(r3);
        int r7 = 0;
        Rect r5 = new Rect(0, 0, r2.getWidth(), r2.getHeight());
        float r15 = r14;
        RectF r6 = new RectF(0.0f, 0.0f, r15, r1);
        double r8 = r15 / r2.getWidth();
    L4:
        if (r7 > r8) goto L6;
        r6.left = r2.getWidth() * r7;
        r6.right = Math.min(r2.getWidth() + r6.left, r15);
        r4.drawBitmap(r2, r5, r6, this.x);
        r7 = r7 + 1;
        goto L4
    L6:
        r4.save();
        r4.restore();
        return r3;
    }

    private Bitmap k(int r11, List<PcmInfo> r12) {
        RectF r0 = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        float r2 = this.f / this.g;
        Bitmap r13 = com.yy.base.memoryrecycle.b.a(Math.max(1, r11), Math.max(1, this.j), Bitmap.Config.ARGB_4444);
        Canvas r3 = new Canvas(r13);
        int r4 = 0;
        float r5 = 0.0f;
    L4:
        if (r4 >= r12.size()) goto L9;
        float r7 = r5 + r2;
        float r6 = r12.get(r4).strengthRatio;
        int r8 = this.j;
        float r9 = (r6 * r8) / 100.0f;
        float r10 = (r8 - r9) / 2.0f;
        float r14 = r10 + r9;
        if (r9 <= 0.0f) goto L8;
        r0.left = r5;
        r0.top = r10;
        r0.right = r7;
        r0.bottom = r14;
        r3.drawRect(r0, this.x);
    L8:
        r4 = r4 + 1;
        r5 = r7;
        goto L4
    L9:
        r3.save();
        r3.restore();
        return r13;
    }

    private MusicWaveView l(int r2) {
        return (MusicWaveView) this.a.getChildAt(r2);
    }

    private void m(Context r3, AttributeSet r4) {
        TypedArray r5 = r3.obtainStyledAttributes(r4, new int[]{R.attr.wave_end_margin, R.attr.wave_height, R.attr.wave_start_margin, R.attr.wave_width}, 0, 0);
        this.j = r5.getDimensionPixelOffset(1, 0);
        int r6 = r5.getDimensionPixelOffset(3, 0);
        this.k = r6;
        if (r6 != 0) goto L5;
        this.k = w0.j(getContext());
    L5:
        this.u = r5.getDimensionPixelOffset(2, 0);
        this.v = r5.getDimensionPixelOffset(0, 0);
    }

    private void n(Context r3) {
        this.n = new Handler();
        YYLinearLayout r0 = new YYLinearLayout(r3);
        this.a = r0;
        r0.setOrientation(0);
        addView(this.a, -2, -2);
        Paint r1 = new Paint();
        this.x = r1;
        r1.setAntiAlias(false);
        this.x.setColor(i.e("#3f3f3f"));
    }

    private /* synthetic */ void o(int r4) {
        if ((this.i - r4) >= this.w) goto L5;
        q(0, 0, 0, 0);
        return;
    L5:
        scrollTo(r4, 0);
    }

    private void q(int r2, int r3, int r4, int r5) {
        this.h = r2;
        int r6 = this.f;
        int r7 = r2 / r6;
        int r8 = r2 % r6;
        int r9 = this.w + r8;
        if (r7 <= 0) goto L6;
        MusicWaveView r10 = l(r7 - 1);
        int r0 = this.f;
        r10.h(r0, r0);
    L6:
        if (r7 < this.a.getChildCount()) goto L8;
    L11:
        int r11 = r7 + 1;
        if (r11 >= this.a.getChildCount()) goto L14;
        l(r11).h(0, Math.max(r9 - this.f, 0));
    L14:
        d r12 = this.m;
        if (r12 == null) goto L18;
        r12.a((int) ((this.h / this.i) * this.d));
    L18:
        if (this.p == true) goto L21;
        r();
        return;
    L21:
        return;
    L8:
        if (r9 <= this.f) goto L10;
        l(r7).h(r8, this.f);
        goto L11
    L10:
        l(r7).h(r8, r9);
        goto L11
    }

    private void r() {
        this.n.removeCallbacksAndMessages(null);
        this.n.postDelayed(new c(this), 100);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int r0 = 0;
        m.l("MusicWaveLayout", "Detached From Window!", new Object[0]);
    L4:
        if (r0 >= this.a.getChildCount()) goto L6;
        l(r0).g();
        r0 = r0 + 1;
        goto L4
    L6:
        this.a.removeAllViews();
    }

    @Override // android.view.View
    protected void onScrollChanged(int r1, int r2, int r3, int r4) {
        super.onScrollChanged(r1, r2, r3, r4);
        q(r1, r2, r3, r4);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        if (r3.getAction() != 1) goto L6;
        r();
        this.p = false;
    L9:
        return super.onTouchEvent(r3);
    L6:
        if (r3.getAction() != 0) goto L9;
        this.p = true;
        goto L9
    }

    public void p() {
        u(false);
    }

    public void s(int r5) {
        final int r6 = (int) (((r5 / 1.0f) / this.d) * this.i);
        this.n.removeCallbacksAndMessages(null);
        this.n.postDelayed(new com.yy.hiyo.record.view.d(this, r6), 380);
    }

    public void setBeatData(@Nullable List<PcmInfo> r12) {
        if (r12 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        float r3 = (this.d / 1000.0f) / this.b;
        int r4 = (int) Math.ceil(r3);
        if (r2 == true) goto L12;
        this.g = (int) (r12.size() / r3);
    L12:
        this.i = this.f * r3;
        Bitmap r5 = null;
        int r6 = 0;
        int r7 = 0;
    L13:
        if (r6 >= r4) goto L25;
        if (r6 != (r4 - 1)) goto L17;
        float r8 = this.i - (this.f * r6);
    L18:
        int r9 = (int) r8;
        MusicWaveView r10 = new MusicWaveView(getContext());
        if (r2 == false) goto L23;
        r10.setScaleType(ImageView.ScaleType.CENTER_CROP);
        if (r5 != null) goto L24;
        r5 = j(r9);
    L24:
        r10.setImageBitmap(r5);
        r7 = r7 + r9;
        this.a.addView(r10, r9, this.j);
        r6 = r6 + 1;
        goto L13
    L23:
        int r11 = this.g;
        int r13 = r6 * r11;
        r5 = k(r9, r12.subList(r13, Math.min(r11 + r13, r12.size())));
        goto L24
    L17:
        r8 = this.f;
        goto L18
    L25:
        this.i = r7;
        if (this.a.getChildCount() <= 0) goto L28;
        ((LinearLayout.LayoutParams) l(0).getLayoutParams()).leftMargin = this.u;
        ((LinearLayout.LayoutParams) l(this.a.getChildCount() - 1).getLayoutParams()).rightMargin = this.v;
    L28:
        MusicWaveView r14 = l(0);
        if (r14 == null) goto L36;
        r14.h(0, this.w);
        return;
    L36:
        return;
    L5:
        if (r12.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    public void setCutMusicDuring(float r4) {
        m.l("MusicWaveLayout", "setCutMusicDuring [" + r4 + "]", new Object[0]);
        if (r4 <= 0.0f) goto L6;
        this.c = r4;
        int r0 = this.k;
        int r1 = (r0 - this.u) - this.v;
        this.w = r1;
        this.b = (r4 * r0) / r1;
        return;
    }

    public void setMusicDurtion(int r1) {
        this.d = r1;
    }

    public void setOnMusicScrollListener(d r1) {
        this.m = r1;
    }

    public void setOnePageWidth(int r1) {
        this.f = r1;
    }

    public void setWaveHeight(int r1) {
        this.j = r1;
    }

    public void t(int r7) {
        if (this.d <= 0) goto L30;
        float r8 = r7;
        if (r8 >= this.i) goto L31;
        u(false);
        if (this.s <= 0) goto L12;
        float r1 = this.r;
        if (r1 <= r8) goto L12;
    L18:
        this.r = r1;
        ValueAnimator r9 = h.ofFloat(new float[]{r8, r1});
        this.l = r9;
        com.yy.base.ani.a.c(r9, this, "");
        this.l.addUpdateListener(new a(this));
        this.l.addListener(new b(this));
        long r2 = this.s;
        if (r2 <= 0) goto L23;
        long r3 = this.t;
        if (r2 >= r3) goto L23;
        long r4 = r3 - r2;
    L28:
        this.o = false;
        this.l.setDuration(r4);
        this.l.setInterpolator(new LinearInterpolator());
        this.l.start();
        return;
    L23:
        int r10 = this.d;
        float r5 = r10;
        float r6 = this.c;
        if (r5 <= (r6 * 1000.0f)) goto L26;
        long r11 = (long) (r6 * 1000.0f);
    L27:
        r4 = r11;
        goto L28
    L26:
        r11 = r10;
    L12:
        if (r8 != 0.0f) goto L16;
        float r12 = this.i;
        if (r12 >= this.w) goto L16;
    L17:
        r1 = r12 + r8;
    L16:
        r12 = this.w;
        goto L17
    L31:
        return;
    }

    public void u(boolean r5) {
        ValueAnimator r0 = this.l;
        if (r0 != null) goto L5;
    L10:
        this.n.removeCallbacksAndMessages(null);
        return;
    L5:
        if (r0.isRunning() == false) goto L10;
        this.o = true;
        if (r5 == false) goto L9;
        this.q = ((Float) this.l.getAnimatedValue()).floatValue();
        this.s = this.l.getCurrentPlayTime();
        this.t = this.l.getDuration();
    L9:
        m.l("MusicWaveLayout", "stop : " + r5 + ", stopPosition : " + this.q + ", curPlayTime : " + this.s + ", totalPlayTime : " + this.t, new Object[0]);
        this.l.cancel();
        this.l = null;
        goto L10
    }
}
