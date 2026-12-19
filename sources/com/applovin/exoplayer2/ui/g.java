package com.applovin.exoplayer2.ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import com.applovin.impl.a1;
import com.applovin.impl.kc;
import com.applovin.impl.v2;
import com.applovin.impl.yp;
import com.applovin.impl.z4;

/* JADX INFO: loaded from: classes.dex */
final class g {
    private int A;
    private int B;
    private int C;
    private int D;
    private StaticLayout E;
    private StaticLayout F;
    private int G;
    private int H;
    private int I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private Rect f818J;
    private final float a;
    private final float b;
    private final float c;
    private final float d;
    private final float e;
    private final TextPaint f;
    private final Paint g;
    private final Paint h;
    private CharSequence i;
    private Layout.Alignment j;
    private Bitmap k;
    private float l;
    private int m;
    private int n;
    private float o;
    private int p;
    private float q;
    private float r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private float x;
    private float y;
    private float z;

    public g(Context r4) {
        TypedArray r0 = r4.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.e = r0.getDimensionPixelSize(0, 0);
        this.d = r0.getFloat(1, 1.0f);
        r0.recycle();
        float r5 = Math.round((r4.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.a = r5;
        this.b = r5;
        this.c = r5;
        TextPaint r6 = new TextPaint();
        this.f = r6;
        r6.setAntiAlias(true);
        r6.setSubpixelText(true);
        Paint r7 = new Paint();
        this.g = r7;
        r7.setAntiAlias(true);
        r7.setStyle(Paint.Style.FILL);
        Paint r8 = new Paint();
        this.h = r8;
        r8.setAntiAlias(true);
        r8.setFilterBitmap(true);
    }

    private void a() {
        Bitmap r0 = this.k;
        int r1 = this.C;
        int r2 = this.A;
        int r3 = this.D;
        int r4 = this.B;
        float r5 = r1 - r2;
        float r6 = r2 + (this.o * r5);
        float r7 = r3 - r4;
        float r8 = r4 + (this.l * r7);
        int r9 = Math.round(r5 * this.q);
        float r10 = this.r;
        if (r10 != (-3.4028235E38f)) goto L6;
        r7 = r9;
        r10 = r0.getHeight() / r0.getWidth();
    L6:
        int r11 = Math.round(r7 * r10);
        int r12 = this.p;
        if (r12 != 2) goto L10;
        float r13 = r9;
    L9:
        r6 = r6 - r13;
    L12:
        int r14 = Math.round(r6);
        int r15 = this.n;
        if (r15 != 2) goto L16;
        float r16 = r11;
    L15:
        r8 = r8 - r16;
    L18:
        int r17 = Math.round(r8);
        this.f818J = new Rect(r14, r17, r9 + r14, r11 + r17);
        return;
    L16:
        if (r15 != 1) goto L18;
        r16 = r11 / 2;
        goto L15
    L10:
        if (r12 != 1) goto L12;
        r13 = r9 / 2;
        goto L9
    }

    private void a(Canvas r5) {
        r5.drawBitmap(this.k, null, this.f818J, this.h);
    }

    private void a(Canvas r1, boolean r2) {
        if (r2 == false) goto L4;
        b(r1);
        return;
    L4:
        a1.a(this.f818J);
        a1.a(this.k);
        a(r1);
    }

    private static boolean a(CharSequence r0, CharSequence r1) {
        if (r0 == r1) goto L8;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.equals(r1) == false) goto L7;
    L8:
        return true;
    }

    private void b() {
        CharSequence r1 = this.i;
        if ((r1 instanceof SpannableStringBuilder) == false) goto L5;
        SpannableStringBuilder r2 = (SpannableStringBuilder) r1;
    L6:
        int r3 = this.C - this.A;
        int r11 = this.D - this.B;
        this.f.setTextSize(this.x);
        int r12 = (int) ((this.x * 0.125f) + 0.5f);
        int r13 = r12 * 2;
        int r4 = r3 - r13;
        float r5 = this.q;
        if (r5 == (-3.4028235E38f)) goto L9;
        r4 = (int) (r4 * r5);
    L9:
        int r15 = r4;
        if (r15 > 0) goto L14;
        kc.d("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
        return;
    L14:
        if (this.y <= 0.0f) goto L16;
        r2.setSpan(new AbsoluteSizeSpan((int) this.y), 0, r2.length(), 16711680);
    L16:
        SpannableStringBuilder r8 = new SpannableStringBuilder(r2);
        if (this.w != 1) goto L22;
        ForegroundColorSpan[] r6 = (ForegroundColorSpan[]) r8.getSpans(0, r8.length(), ForegroundColorSpan.class);
        int r7 = r6.length;
        int r9 = 0;
    L19:
        if (r9 >= r7) goto L22;
        r8.removeSpan(r6[r9]);
        r9 = r9 + 1;
    L22:
        if (Color.alpha(this.t) <= 0) goto L29;
        int r10 = this.w;
        if (r10 == 0) goto L28;
        if (r10 == 2) goto L28;
        r8.setSpan(new BackgroundColorSpan(this.t), 0, r8.length(), 16711680);
    L28:
        r2.setSpan(new BackgroundColorSpan(this.t), 0, r2.length(), 16711680);
    L29:
        Layout.Alignment r14 = this.j;
        if (r14 != null) goto L32;
        r14 = Layout.Alignment.ALIGN_CENTER;
    L32:
        Layout.Alignment r21 = r14;
        StaticLayout r16 = new StaticLayout(r2, this.f, r15, r21, this.d, this.e, true);
        this.E = r16;
        int r17 = r16.getHeight();
        int r18 = this.E.getLineCount();
        int r19 = 0;
        int r20 = 0;
    L33:
        if (r20 >= r18) goto L36;
        r19 = Math.max((int) Math.ceil(this.E.getLineWidth(r20)), r19);
        r20 = r20 + 1;
        goto L33
    L36:
        if (this.q == (-3.4028235E38f)) goto L39;
        if (r19 >= r15) goto L39;
    L40:
        int r110 = r15 + r13;
        float r22 = this.o;
        if (r22 == (-3.4028235E38f)) goto L49;
        int r23 = Math.round(r3 * r22);
        int r24 = this.A;
        int r25 = r23 + r24;
        int r26 = this.p;
        int r27 = 1;
        int r28 = 2;
        if (r26 == 1) goto L47;
        if (r26 != 2) goto L48;
        r25 = r25 - r110;
    L48:
        int r29 = Math.max(r25, r24);
        int r30 = Math.min(r110 + r29, this.C);
    L50:
        int r210 = r30 - r29;
        if (r210 > 0) goto L54;
        kc.d("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
        return;
    L54:
        float r31 = this.l;
        if (r31 != (-3.4028235E38f)) goto L57;
        int r32 = (this.D - r17) - ((int) (r11 * this.z));
    L75:
        int r111 = r32;
    L76:
        this.E = new StaticLayout(r2, this.f, r210, r21, this.d, this.e, true);
        this.F = new StaticLayout(r8, this.f, r210, r21, this.d, this.e, true);
        this.G = r29;
        this.H = r111;
        this.I = r12;
        return;
    L57:
        if (this.m != 0) goto L63;
        r32 = Math.round(r11 * r31) + this.B;
        int r33 = this.n;
        if (r33 == r28) goto L67;
        if (r33 != r27) goto L68;
        r32 = ((r32 * 2) - r17) / r28;
    L68:
        int r34 = r32 + r17;
        int r35 = this.D;
        if (r34 <= r35) goto L71;
        r32 = r35 - r17;
        goto L75
    L71:
        int r36 = this.B;
        if (r32 >= r36) goto L75;
        r111 = r36;
    L67:
        r32 = r32 - r17;
        goto L68
    L63:
        int r37 = this.E.getLineBottom(0) - this.E.getLineTop(0);
        float r38 = this.l;
        if (r38 < 0.0f) goto L66;
        r32 = Math.round(r38 * r37) + this.B;
        goto L68
    L66:
        r32 = Math.round((r38 + 1.0f) * r37) + this.D;
        goto L67
    L47:
        r25 = ((r25 * 2) - r110) / 2;
        goto L48
    L49:
        r27 = 1;
        r28 = 2;
        r29 = ((r3 - r110) / 2) + this.A;
        r30 = r29 + r110;
    L39:
        r15 = r19;
        goto L40
    L5:
        r2 = new SpannableStringBuilder(this.i);
        goto L6
    }

    private void b(Canvas r11) {
        StaticLayout r0 = this.E;
        StaticLayout r1 = this.F;
        if (r0 == null) goto L31;
        if (r1 == null) goto L32;
        int r2 = r11.save();
        r11.translate(this.G, this.H);
        if (Color.alpha(this.u) <= 0) goto L9;
        this.g.setColor(this.u);
        r11.drawRect(-this.I, 0.0f, r0.getWidth() + this.I, r0.getHeight(), this.g);
    L9:
        int r3 = this.w;
        boolean r5 = true;
        if (r3 != 1) goto L13;
        this.f.setStrokeJoin(Paint.Join.ROUND);
        this.f.setStrokeWidth(this.a);
        this.f.setColor(this.v);
        this.f.setStyle(Paint.Style.FILL_AND_STROKE);
        r1.draw(r11);
    L29:
        this.f.setColor(this.s);
        this.f.setStyle(Paint.Style.FILL);
        r0.draw(r11);
        this.f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        r11.restoreToCount(r2);
        return;
    L13:
        if (r3 != 2) goto L16;
        TextPaint r4 = this.f;
        float r6 = this.b;
        float r7 = this.c;
        r4.setShadowLayer(r6, r7, r7, this.v);
        goto L29
    L16:
        if (r3 != 3) goto L18;
    L19:
        if (r3 == 3) goto L22;
        r5 = false;
    L22:
        int r8 = -1;
        if (r5 == false) goto L25;
        int r9 = -1;
    L26:
        if (r5 == false) goto L28;
        r8 = this.v;
    L28:
        float r10 = this.b / 2.0f;
        this.f.setColor(this.s);
        this.f.setStyle(Paint.Style.FILL);
        float r12 = -r10;
        this.f.setShadowLayer(this.b, r12, r12, r9);
        r1.draw(r11);
        this.f.setShadowLayer(this.b, r10, r10, r8);
        goto L29
    L25:
        r9 = this.v;
        goto L26
    L18:
        if (r3 != 4) goto L29;
    L32:
        return;
    }

    public void a(z4 r5, v2 r6, float r7, float r8, float r9, Canvas r10, int r11, int r12, int r13, int r14) {
        if (r5.d != null) goto L5;
        boolean r0 = true;
    L6:
        int r1 = -16777216;
        if (r0 == false) goto L16;
        if (TextUtils.isEmpty(r5.a) == false) goto L12;
        return;
    L12:
        if (r5.m == false) goto L14;
        r1 = r5.n;
        goto L16
    L14:
        r1 = r6.c;
    L16:
        if (a(this.i, r5.a) == true) goto L18;
    L63:
        this.i = r5.a;
        this.j = r5.b;
        this.k = r5.d;
        this.l = r5.f;
        this.m = r5.g;
        this.n = r5.h;
        this.o = r5.i;
        this.p = r5.j;
        this.q = r5.k;
        this.r = r5.l;
        this.s = r6.a;
        this.t = r6.b;
        this.u = r1;
        this.w = r6.d;
        this.v = r6.e;
        this.f.setTypeface(r6.f);
        this.x = r7;
        this.y = r8;
        this.z = r9;
        this.A = r11;
        this.B = r12;
        this.C = r13;
        this.D = r14;
        if (r0 == false) goto L66;
        a1.a(this.i);
        b();
    L67:
        a(r10, r0);
        return;
    L66:
        a1.a(this.k);
        a();
        goto L67
    L18:
        if (yp.a(this.j, r5.b) == false) goto L63;
        if (this.k != r5.d) goto L63;
        if (this.l != r5.f) goto L63;
        if (this.m != r5.g) goto L63;
        if (yp.a(Integer.valueOf(this.n), Integer.valueOf(r5.h)) == false) goto L63;
        if (this.o != r5.i) goto L63;
        if (yp.a(Integer.valueOf(this.p), Integer.valueOf(r5.j)) == false) goto L63;
        if (this.q != r5.k) goto L63;
        if (this.r != r5.l) goto L63;
        if (this.s != r6.a) goto L63;
        if (this.t != r6.b) goto L63;
        if (this.u != r1) goto L63;
        if (this.w != r6.d) goto L63;
        if (this.v != r6.e) goto L63;
        if (yp.a(this.f.getTypeface(), r6.f) == false) goto L63;
        if (this.x != r7) goto L63;
        if (this.y != r8) goto L63;
        if (this.z != r9) goto L63;
        if (this.A != r11) goto L63;
        if (this.B != r12) goto L63;
        if (this.C != r13) goto L63;
        if (this.D != r14) goto L63;
        a(r10, r0);
        return;
    L5:
        r0 = false;
        goto L6
    }
}
