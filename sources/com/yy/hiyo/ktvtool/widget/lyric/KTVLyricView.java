package com.yy.hiyo.ktvtool.widget.lyric;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.AsyncTask;
import android.os.Looper;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.animation.LinearInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.MainThread;
import com.live.party.R;
import com.yy.base.ani.f;
import com.yy.base.ani.g;
import com.yy.base.ani.h;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class KTVLyricView extends YYView {
    float A;
    private int B;
    private Bitmap C;
    private String D;
    boolean E;
    boolean F;
    boolean G;
    private float H;
    private int I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f987J;
    private boolean K;
    private boolean L;
    private boolean M;
    private List<d> f;
    private TextPaint g;
    private TextPaint h;
    private TextPaint i;
    private float j;
    private long k;
    private int l;
    private int m;
    private int n;
    private String o;
    private float p;
    private ValueAnimator q;
    private ObjectAnimator r;
    private AnimatorSet s;
    private float t;
    private int u;
    private Object v;
    private int w;
    private Rect x;
    float y;
    float z;

    class a extends AsyncTask<File, Integer, List<d>> {
        final /* synthetic */ File a;
        final /* synthetic */ KTVLyricView b;

        a(KTVLyricView r1, File r2) {
            this.b = r1;
            this.a = r2;
        }

        protected List<d> a(File... r2) {
            return d.h(r2[0]);
        }

        protected void b(List<d> r3) {
            if (KTVLyricView.e(this.b) != this.a) goto L6;
            KTVLyricView.f(this.b, r3);
            KTVLyricView.g(this.b, null);
            return;
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ List<d> doInBackground(File[] r1) {
            return a(r1);
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ void onPostExecute(List<d> r1) {
            b(r1);
        }
    }

    public KTVLyricView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public KTVLyricView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.f = new ArrayList();
        this.g = new TextPaint();
        this.h = new TextPaint();
        this.i = new TextPaint();
        this.x = new Rect();
        this.G = false;
        this.H = i(30.0f);
        this.I = 0;
        this.f987J = 2;
        this.K = false;
        this.L = false;
        this.M = true;
        o(r2);
    }

    private void A() {
        if (isInEditMode() == false) goto L5;
        String r0 = "No Lyric";
    L6:
        this.o = r0;
        this.n = Color.parseColor("#ffffff");
        this.A = w0.d(14.0f);
        q();
        return;
    L5:
        r0 = x0.k(R.string.tip_no_lyric);
        goto L6
    }

    private void B() {
        this.o = x0.k(R.string.tip_pause);
        this.n = x0.b(R.color.red_ff4a);
        this.A = w0.d(14.0f);
        q();
    }

    public static /* synthetic */ void b(KTVLyricView r0, ValueAnimator r1) {
        r0.s(r1);
    }

    public static /* synthetic */ void c(KTVLyricView r0, File r1) {
        r0.r(r1);
    }

    public static /* synthetic */ void d(KTVLyricView r0, long r1) {
        r0.t(r1);
    }

    static /* synthetic */ Object e(KTVLyricView r0) {
        return r0.getFlag();
    }

    static /* synthetic */ void f(KTVLyricView r0, List r1) {
        r0.v(r1);
    }

    static /* synthetic */ void g(KTVLyricView r0, Object r1) {
        r0.setFlag(r1);
    }

    private int getCenterLine() {
        int r1 = 0;
        if (n() == true) goto L5;
        return 0;
    L5:
        float r0 = Float.MAX_VALUE;
        int r2 = 0;
    L7:
        if (r1 >= this.f.size()) goto L12;
        if (Math.abs(this.t - m(r1)) >= r0) goto L11;
        r0 = Math.abs(this.t - m(r1));
        r2 = r1;
    L11:
        r1 = r1 + 1;
        goto L7
    L12:
        return r2;
    }

    private Object getFlag() {
        return this.v;
    }

    private float getLrcWidth() {
        float r0 = getWidth() - (this.p * 2.0f);
        if (r0 >= 0.0f) goto L6;
        return 0.0f;
    L6:
        return r0;
    }

    private StaticLayout h(TextPaint r11, String r12, int r13, int r14) {
        int r0 = this.w;
        if (r0 != 1) goto L5;
        Layout.Alignment r1 = Layout.Alignment.ALIGN_NORMAL;
    L9:
        if (r13 >= 0) goto L11;
        int r4 = 0;
    L12:
        StaticLayout r15 = new StaticLayout(r12, r11, r4, r1, 1.0f, 0.0f, false);
        float r9 = this.y;
    L14:
        if (r15.getLineCount() <= r14) goto L16;
        r11.setTextSize(r9);
        r15 = new StaticLayout(r12, r11, (int) getLrcWidth(), r1, 1.0f, 0.0f, false);
        r9 = r9 - 1.0f;
        goto L14
    L16:
        return r15;
    L11:
        r4 = r13;
        goto L12
    L5:
        if (r0 == 3) goto L7;
        r1 = Layout.Alignment.ALIGN_CENTER;
        goto L9
    L7:
        r1 = Layout.Alignment.ALIGN_OPPOSITE;
        goto L9
    }

    private float i(float r3) {
        return TypedValue.applyDimension(1, r3, Resources.getSystem().getDisplayMetrics());
    }

    private void j(Canvas r2, StaticLayout r3, float r4, float r5) {
        r2.save();
        r2.translate(r4, r5 - (r3.getHeight() >> 1));
        r3.draw(r2);
        r2.restore();
    }

    private void k() {
        ValueAnimator r0 = this.q;
        if (r0 != null) goto L5;
    L7:
        AnimatorSet r1 = this.s;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.isRunning() == false) goto L14;
        this.s.end();
        return;
    L14:
        return;
    L5:
        if (r0.isRunning() == false) goto L7;
        this.q.end();
        goto L7
    }

    private int l(long r8) {
        int r0 = this.f.size();
        int r2 = 0;
    L3:
        if (r2 > r0) goto L12;
        int r3 = (r2 + r0) / 2;
        if (r8 < this.f.get(r3).e()) goto L6;
        r2 = r3 + 1;
        if (r2 >= this.f.size()) goto L11;
        if (r8 >= this.f.get(r2).e()) goto L3;
    L11:
        return r3;
    L6:
        r0 = r3 - 1;
        goto L3
    L12:
        return 0;
    }

    private float m(int r5) {
        if (this.f.get(r5).b() != Float.MIN_VALUE) goto L9;
        int r1 = 1;
        float r0 = getHeight() >> 1;
    L5:
        if (r1 > r5) goto L7;
        r0 = r0 - (this.H + this.j);
        r1 = r1 + 1;
        goto L5
    L7:
        this.f.get(r5).i(r0);
    L9:
        return this.f.get(r5).b();
    }

    private void o(AttributeSet r11) {
        TypedArray r12 = getContext().obtainStyledAttributes(r11, new int[]{R.attr.lrcAnimationDuration, R.attr.lrcCurrentTextColor, R.attr.lrcCurrentTextSize, R.attr.lrcDividerHeight, R.attr.lrcLabel, R.attr.lrcNormalTextColor, R.attr.lrcNormalTextSize, R.attr.lrcPadding, R.attr.lrcShowSongName, R.attr.lrcTextGravity, R.attr.lrcTextShadow, R.attr.lrcTimeTextColor, R.attr.lrcTimeTextSize});
        this.y = r12.getDimension(6, w0.d(12.0f));
        this.z = r12.getDimension(2, w0.d(14.0f));
        this.j = r12.getDimension(3, w0.d(2.0f));
        long r5 = r12.getInt(0, 800);
        this.k = r5;
        if (r5 >= 0) goto L5;
        r5 = 800;
    L5:
        this.k = r5;
        this.l = r12.getColor(5, Color.parseColor("#9E9E9E"));
        this.m = r12.getColor(1, Color.parseColor("#FF4081"));
        String r4 = r12.getString(4);
        this.o = r4;
        if (TextUtils.isEmpty(r4) == false) goto L8;
        String r6 = "暂无歌词~~~";
    L9:
        this.o = r6;
        this.p = r12.getDimension(7, i(6.0f));
        this.w = r12.getInteger(9, 2);
        this.K = r12.getBoolean(10, false);
        this.L = r12.getBoolean(8, false);
        r12.recycle();
        this.n = this.l;
        this.A = this.z;
        this.g.setAntiAlias(true);
        this.g.setTextSize(this.y);
        this.g.setTextAlign(Paint.Align.LEFT);
        if (this.K == false) goto L12;
        this.g.setShadowLayer(2.0f, 2.0f, 2.0f, Color.parseColor("#7f000000"));
    L12:
        this.j = i(6.0f);
        this.B = (int) i(14.0f);
        this.C = e.a(getContext(), R.drawable.ico_ktv_inf_music, this.B);
        q();
        return;
    L8:
        r6 = this.o;
        goto L9
    }

    private void p() {
        if (n() == true) goto L5;
        return;
    L5:
        if (getWidth() == 0) goto L15;
        Collections.sort(this.f);
        Iterator<d> r0 = this.f.iterator();
    L9:
        if (r0.hasNext() == false) goto L11;
        r0.next().f(this.g, (int) getLrcWidth(), this.w);
        goto L9
    L11:
        this.t = getHeight() >> 1;
        return;
    }

    private void q() {
        this.h.setTextSize(this.A);
        this.h.setColor(this.n);
        this.h.setTypeface(Typeface.DEFAULT_BOLD);
        this.h.setTextAlign(Paint.Align.LEFT);
    }

    private /* synthetic */ void r(File r4) {
        w();
        setFlag(r4);
        new a(this, r4).execute(new File[]{r4});
    }

    private /* synthetic */ void s(ValueAnimator r1) {
        this.t = ((Float) r1.getAnimatedValue()).floatValue();
        invalidate();
    }

    private void setFlag(Object r1) {
        this.v = r1;
    }

    private /* synthetic */ void t(long r3) {
        if (n() == true) goto L5;
        return;
    L5:
        int r4 = l(r3);
        int r5 = this.u;
        if (r4 == r5) goto L13;
        int r6 = r4 - r5;
        this.u = r4;
        if (r6 <= 1) goto L10;
        long r0 = 0;
    L11:
        y(r4, r0);
        return;
    L10:
        r0 = this.k;
        goto L11
    }

    private void v(List<d> r2) {
        if (r2 != null) goto L4;
    L6:
        p();
        invalidate();
        return;
    L4:
        if (r2.isEmpty() == true) goto L6;
        this.f.addAll(r2);
        goto L6
    }

    private void x(Runnable r3) {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        r3.run();
        return;
    L5:
        post(r3);
    }

    private void y(int r4, long r5) {
        float r6 = m(r4);
        k();
        ValueAnimator r7 = h.ofFloat(new float[]{this.t, r6});
        this.q = r7;
        com.yy.base.ani.a.c(r7, this, "");
        this.q.setDuration(r5);
        this.q.setInterpolator(new LinearInterpolator());
        this.q.addUpdateListener(new c(this));
        if (this.G == false) goto L5;
        ObjectAnimator r8 = g.b(this, "alpha", new float[]{1.0f, 0.0f, 1.0f});
        this.r = r8;
        r8.setDuration(r5);
        this.r.setInterpolator(new LinearInterpolator());
        AnimatorSet r9 = f.a();
        this.s = r9;
        com.yy.base.ani.a.c(r9, this, "");
        this.s.play(this.q).with(this.r);
        this.s.start();
        return;
    L5:
        this.q.start();
    }

    public void C() {
        this.w = 2;
        postInvalidate();
    }

    public void D() {
        this.w = 1;
        postInvalidate();
    }

    public void E() {
        this.w = 3;
        postInvalidate();
    }

    public void F(final long r2) {
        x(new b(this, r2));
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public boolean n() {
        return !this.f.isEmpty();
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas r14) {
        super.onDraw(r14);
        int r0 = this.I;
        int r2 = 0;
        if ((r0 % 2) != 0) goto L5;
        int r1 = 1;
    L6:
        float r4 = getHeight() / 2.0f;
        if (n() == false) goto L11;
        if (this.F == true) goto L11;
    L20:
        float r7 = 0.0f;
        r14.translate(0.0f, this.t);
        if (this.L == true) goto L23;
    L50:
        boolean r5 = false;
    L51:
        double r8 = getCenterLine();
        if (r1 == 0) goto L54;
        double r6 = r0 / 2.0f;
        int r3 = (int) (Math.floor(r6) + r8);
        int r9 = ((int) (r8 - Math.floor(r6))) + 1;
    L55:
        if (r5 == true) goto L63;
        if (this.u != 0) goto L63;
        if (r0 == 1) goto L63;
        if (this.M == false) goto L63;
        r14.translate(0.0f, (-this.H) - this.j);
        r3 = r3 + 1;
    L63:
        if (r2 >= this.f.size()) goto L76;
        if (r2 <= 0) goto L66;
        r7 = r7 + (this.H + this.j);
    L66:
        if (r0 <= 0) goto L71;
        if (r2 < r9) goto L75;
        if (r2 <= r3) goto L71;
    L75:
        r2 = r2 + 1;
    L71:
        if (r2 != this.u) goto L73;
        this.g.setTextSize(this.z);
        this.g.setColor(this.m);
        TextPaint r10 = this.g;
        Typeface r11 = Typeface.DEFAULT_BOLD;
    L74:
        r10.setTypeface(r11);
        d r12 = this.f.get(r2);
        r12.o(h(this.g, r12.d(), (int) getLrcWidth(), this.f987J));
        j(r14, r12.c(), this.p, r7);
        goto L75
    L73:
        this.g.setColor(this.l);
        this.g.setTextSize(this.y);
        r10 = this.g;
        r11 = Typeface.DEFAULT;
        goto L74
    L76:
        return;
    L54:
        double r13 = r0 / 2.0f;
        r3 = (int) (Math.floor(r13) + r8);
        r9 = (int) (r8 - Math.floor(r13));
        goto L55
    L23:
        if (this.E == false) goto L50;
        if (TextUtils.isEmpty(this.D) == true) goto L50;
        if (this.F == true) goto L50;
        if (r0 > 0) goto L30;
    L34:
        r0 = r0 - 1;
        float r15 = this.B + i(4.0f);
        if (n() == true) goto L37;
    L39:
        float r16 = this.H + this.j;
    L40:
        float r17 = r4 - r16;
        StaticLayout r18 = h(this.i, this.D, (int) (getLrcWidth() - r15), 1);
        int r19 = this.w;
        if (r19 != 2) goto L45;
        TextPaint r20 = this.i;
        String r110 = this.D;
        r20.getTextBounds(r110, 0, r110.length(), this.x);
        float r111 = ((getLrcWidth() / 2.0f) - (this.x.width() >> 1)) - this.p;
        Bitmap r21 = this.C;
        float r112 = ((r17 - (this.H / 2.0f)) + (r18.getHeight() >> 1)) - this.p;
    L43:
        r14.drawBitmap(r21, r111, r112, this.g);
        j(r14, r18, this.p + r15, r17);
        r5 = true;
        goto L51
    L45:
        if (r19 != 3) goto L47;
        TextPaint r22 = this.i;
        String r113 = this.D;
        r22.getTextBounds(r113, 0, r113.length(), this.x);
        r111 = (getLrcWidth() - this.x.width()) - this.p;
        r21 = this.C;
    L48:
        r112 = (r17 - (this.H / 2.0f)) + (r18.getHeight() >> 1);
        goto L43
    L47:
        r21 = this.C;
        r111 = this.p;
        goto L48
    L37:
        if (this.F == true) goto L39;
        r4 = r4 - (this.H + this.j);
        r16 = m(r1);
        goto L40
    L30:
        if ((((double) this.u) - Math.floor(r0 / 2.0f)) < 0.0d) goto L34;
        if (this.F == true) goto L34;
    L11:
        if (TextUtils.isEmpty(this.o) == true) goto L20;
        if (this.F == false) goto L16;
        B();
    L18:
        j(r14, h(this.h, this.o, (int) getLrcWidth(), 1), this.p, r4);
        return;
    L16:
        if (n() == true) goto L18;
        A();
        goto L18
    L5:
        r1 = 0;
        goto L6
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        if (r4 == r2) goto L15;
        List<d> r5 = this.f;
        if (r5 != null) goto L7;
        return;
    L7:
        if (r5.isEmpty() == true) goto L17;
        int r6 = 0;
    L10:
        if (r6 >= this.f.size()) goto L12;
        this.f.get(r6).i(Float.MIN_VALUE);
        m(r6);
        r6 = r6 + 1;
        goto L10
    L12:
        y(this.u, 0);
        return;
    L17:
        return;
    }

    public void setAlphaAnimaScrollLyric(boolean r1) {
        this.G = r1;
    }

    public void setCurrentColor(int r1) {
        this.m = r1;
        postInvalidate();
    }

    public void setDividerHeight(int r1) {
        this.j = r1;
    }

    public void setExceedLineCount(int r1) {
        this.f987J = r1;
    }

    public void setIsPause(boolean r1) {
        this.F = r1;
        postInvalidate();
    }

    public void setLineHeight(int r1) {
        this.H = r1;
    }

    public void setLrcCurrentTextSize(float r1) {
        this.z = r1;
        postInvalidate();
    }

    public void setLrcNormalTextSize(float r1) {
        this.y = r1;
        postInvalidate();
    }

    public void setLrcPadding(float r1) {
        this.p = r1;
        postInvalidate();
    }

    public void setNormalColor(int r1) {
        this.l = r1;
        postInvalidate();
    }

    public void setOffsetFirstLine(boolean r1) {
        this.M = r1;
    }

    public void setShowLineCount(int r1) {
        this.I = r1;
        requestLayout();
    }

    public void setSongNameShow(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        if (r3.equals(this.D) == true) goto L14;
        this.D = r3;
        if (TextUtils.isEmpty(r3) == false) goto L11;
        this.E = false;
        return;
    L11:
        this.i.setTextSize(w0.d(14.0f));
        this.i.setColor(x0.b(R.color.white));
        this.i.setTextAlign(Paint.Align.LEFT);
        this.i.setTypeface(Typeface.DEFAULT_BOLD);
        this.t += -(this.H + this.j);
        this.E = true;
        requestLayout();
        invalidate();
        return;
    }

    public void setUpLineSpacing(int r3) {
        if (r3 != 0) goto L8;
        float r4 = 16.0f;
    L5:
        this.H = i(r4);
        float r5 = i(3.0f);
    L6:
        this.j = r5;
        return;
    L8:
        if (r3 != 2) goto L10;
        this.H = i(20.0f);
        r5 = i(8.0f);
        goto L6
    L10:
        r4 = 30.0f;
        goto L5
    }

    public void u(final File r2) {
        x(new com.yy.hiyo.ktvtool.widget.lyric.a(this, r2));
    }

    @MainThread
    public void w() {
        k();
        this.f.clear();
        this.t = 0.0f;
        this.u = 0;
        invalidate();
    }

    public void z(float r2, float r3, float r4, @ColorInt int r5) {
        this.g.setShadowLayer(r2, r3, r4, r5);
    }
}
