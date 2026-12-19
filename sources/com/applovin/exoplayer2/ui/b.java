package com.applovin.exoplayer2.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.ColorInt;
import androidx.core.view.o2;
import com.applovin.impl.a1;
import com.applovin.impl.yp;
import com.live.party.R;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class b extends View implements i {
    private final float A;
    private int B;
    private long C;
    private int D;
    private Rect E;
    private ValueAnimator F;
    private float G;
    private boolean H;
    private boolean I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f816J;
    private long K;
    private long L;
    private long M;
    private int N;
    private long[] O;
    private boolean[] P;
    private final Rect a;
    private final Rect b;
    private final Rect c;
    private final Rect d;
    private final Paint f;
    private final Paint g;
    private final Paint h;
    private final Paint i;
    private final Paint j;
    private final Paint k;
    private final Drawable l;
    private final int m;
    private final int n;
    private final int o;
    private final int p;
    private final int q;
    private final int r;
    private final int s;
    private final int t;
    private final int u;
    private final StringBuilder v;
    private final Formatter w;
    private final Runnable x;
    private final CopyOnWriteArraySet y;
    private final Point z;

    public b(Context r7, AttributeSet r8, int r9, AttributeSet r10) {
        this(r7, r8, r9, r10, 0);
    }

    public b(Context r19, AttributeSet r20, int r21, AttributeSet r22, int r23) {
        super(r19, r20, r21);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new Rect();
        this.d = new Rect();
        Paint r2 = new Paint();
        this.f = r2;
        Paint r3 = new Paint();
        this.g = r3;
        Paint r4 = new Paint();
        this.h = r4;
        Paint r5 = new Paint();
        this.i = r5;
        Paint r6 = new Paint();
        this.j = r6;
        Paint r7 = new Paint();
        this.k = r7;
        r7.setAntiAlias(true);
        this.y = new CopyOnWriteArraySet();
        this.z = new Point();
        float r9 = r19.getResources().getDisplayMetrics().density;
        this.A = r9;
        this.u = a(r9, -50);
        int r11 = a(r9, 4);
        int r12 = a(r9, 26);
        int r13 = a(r9, 4);
        int r15 = a(r9, 12);
        int r8 = a(r9, 0);
        int r10 = a(r9, 16);
        if (r22 == null) goto L13;
        TypedArray r14 = r19.getTheme().obtainStyledAttributes(r22, new int[]{R.attr.al_ad_marker_color, R.attr.al_ad_marker_width, R.attr.al_bar_gravity, R.attr.al_bar_height, R.attr.al_buffered_color, R.attr.al_played_ad_marker_color, R.attr.al_played_color, R.attr.al_scrubber_color, R.attr.al_scrubber_disabled_size, R.attr.al_scrubber_dragged_size, R.attr.al_scrubber_drawable, R.attr.al_scrubber_enabled_size, R.attr.al_touch_target_height, R.attr.al_unplayed_color}, r21, r23);
        Drawable r0 = r14.getDrawable(10);     // Catch: Throwable -> L10
        this.l = r0;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        a(r0);     // Catch: Throwable -> L10
        r12 = Math.max(r0.getMinimumHeight(), r12);     // Catch: Throwable -> L10
    L8:
        this.m = r14.getDimensionPixelSize(3, r11);     // Catch: Throwable -> L10
        this.n = r14.getDimensionPixelSize(12, r12);     // Catch: Throwable -> L10
        this.o = r14.getInt(2, 0);     // Catch: Throwable -> L10
        this.p = r14.getDimensionPixelSize(1, r13);     // Catch: Throwable -> L10
        this.q = r14.getDimensionPixelSize(11, r15);     // Catch: Throwable -> L10
        this.r = r14.getDimensionPixelSize(8, r8);     // Catch: Throwable -> L10
        this.s = r14.getDimensionPixelSize(9, r10);     // Catch: Throwable -> L10
        int r1 = r14.getInt(6, -1);     // Catch: Throwable -> L10
        int r16 = r14.getInt(7, -1);     // Catch: Throwable -> L10
        int r17 = r14.getInt(4, -855638017);     // Catch: Throwable -> L10
        int r18 = r14.getInt(13, 872415231);     // Catch: Throwable -> L10
        int r110 = r14.getInt(0, -1291845888);     // Catch: Throwable -> L10
        int r111 = r14.getInt(5, 872414976);     // Catch: Throwable -> L10
        r2.setColor(r1);     // Catch: Throwable -> L10
        r7.setColor(r16);     // Catch: Throwable -> L10
        r3.setColor(r17);     // Catch: Throwable -> L10
        r4.setColor(r18);     // Catch: Throwable -> L10
        r5.setColor(r110);     // Catch: Throwable -> L10
        r6.setColor(r111);     // Catch: Throwable -> L10
        r14.recycle();
    L14:
        StringBuilder r24 = new StringBuilder();
        this.v = r24;
        this.w = new Formatter(r24, Locale.getDefault());
        this.x = new k(this);
        Drawable r25 = this.l;
        if (r25 == null) goto L17;
        int r26 = r25.getMinimumWidth() + 1;
        int r27 = 2;
    L18:
        this.t = r26 / r27;
        this.G = 1.0f;
        ValueAnimator r28 = new ValueAnimator();
        this.F = r28;
        r28.addUpdateListener(new l(this));
        this.K = -9223372036854775807L;
        this.C = -9223372036854775807L;
        this.B = 20;
        setFocusable(true);
        if (getImportantForAccessibility() != 0) goto L24;
        setImportantForAccessibility(1);
        return;
    L24:
        return;
    L17:
        r27 = 2;
        r26 = Math.max(this.r, Math.max(this.q, this.s)) + 1;
    L10:
        th = move-exception;
        r14.recycle();
        throw th;
    L13:
        this.m = r11;
        this.n = r12;
        this.o = 0;
        this.p = r13;
        this.q = r15;
        this.r = r8;
        this.s = r10;
        r2.setColor(-1);
        r7.setColor(-1);
        r3.setColor(-855638017);
        r4.setColor(872415231);
        r5.setColor(-1291845888);
        r6.setColor(872414976);
        this.l = null;
        goto L14
    }

    private static int a(float r0, int r1) {
        return (int) ((r1 * r0) + 0.5f);
    }

    private Point a(MotionEvent r3) {
        this.z.set((int) r3.getX(), (int) r3.getY());
        return this.z;
    }

    private /* synthetic */ void a() {
        a(false);
    }

    private void a(float r4) {
        Rect r0 = this.d;
        Rect r1 = this.b;
        r0.right = yp.a((int) r4, r1.left, r1.right);
    }

    private void a(int r3, int r4) {
        Rect r0 = this.E;
        if (r0 != null) goto L5;
    L9:
        Rect r1 = new Rect(0, 0, r3, r4);
        this.E = r1;
        o2.a(this, Collections.singletonList(r1));
        return;
    L5:
        if (r0.width() != r3) goto L9;
        if (this.E.height() != r4) goto L9;
    }

    private /* synthetic */ void a(ValueAnimator r1) {
        this.G = ((Float) r1.getAnimatedValue()).floatValue();
        invalidate(this.a);
    }

    private void a(Canvas r8) {
        if (this.K > 0) goto L5;
        return;
    L5:
        Rect r0 = this.d;
        int r1 = yp.a(r0.right, r0.left, this.b.right);
        int r2 = this.d.centerY();
        Drawable r3 = this.l;
        if (r3 == null) goto L8;
        int r4 = (int) (r3.getIntrinsicWidth() * this.G);
        int r5 = r4 / 2;
        int r6 = ((int) (this.l.getIntrinsicHeight() * this.G)) / 2;
        this.l.setBounds(r1 - r5, r2 - r6, r1 + r5, r2 + r6);
        this.l.draw(r8);
        return;
    L8:
        if (this.I == false) goto L10;
    L16:
        int r7 = this.s;
    L17:
        r8.drawCircle(r1, r2, (int) ((r7 * this.G) / 2.0f), this.k);
        return;
    L10:
        if (isFocused() == true) goto L16;
        if (isEnabled() == false) goto L15;
        r7 = this.q;
        goto L17
    L15:
        r7 = this.r;
        goto L17
    }

    public static /* synthetic */ void a(b r0, ValueAnimator r1) {
        r0.a(r1);
    }

    private void a(boolean r5) {
        removeCallbacks(this.x);
        this.I = false;
        setPressed(false);
        ViewParent r1 = getParent();
        if (r1 == null) goto L5;
        r1.requestDisallowInterceptTouchEvent(false);
    L5:
        invalidate();
        Iterator r0 = this.y.iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        ((i.a) r0.next()).a(this, this.f816J, r5);
        goto L7
    }

    private boolean a(float r2, float r3) {
        return this.a.contains((int) r2, (int) r3);
    }

    private boolean a(long r10) {
        long r4 = this.K;
        if (r4 > 0) goto L6;
        return false;
    L6:
        if (this.I == false) goto L8;
        long r0 = this.f816J;
    L9:
        long r7 = r0;
        long r11 = yp.b(r7 + r10, 0, r4);
        if (r11 != r7) goto L13;
        return false;
    L13:
        if (this.I == true) goto L15;
        b(r11);
    L16:
        b();
        return true;
    L15:
        c(r11);
        goto L16
    L8:
        r0 = this.L;
        goto L9
    }

    private boolean a(Drawable r3) {
        if (yp.a >= 23) goto L5;
    L7:
        return false;
    L5:
        if (a(r3, getLayoutDirection()) == false) goto L7;
        return true;
    }

    private static boolean a(Drawable r2, int r3) {
        if (yp.a >= 23) goto L5;
    L7:
        return false;
    L5:
        if (androidx.core.graphics.drawable.b.a(r2, r3) == false) goto L7;
        return true;
    }

    private static int b(float r0, int r1) {
        return (int) (r1 / r0);
    }

    private void b() {
        this.c.set(this.b);
        this.d.set(this.b);
        if (this.I == false) goto L5;
        long r0 = this.f816J;
    L7:
        if (this.K <= 0) goto L9;
        int r3 = (int) ((((long) this.b.width()) * this.M) / this.K);
        Rect r2 = this.c;
        Rect r4 = this.b;
        r2.right = Math.min(r4.left + r3, r4.right);
        int r1 = (int) ((((long) this.b.width()) * r0) / this.K);
        Rect r5 = this.d;
        Rect r6 = this.b;
        r5.right = Math.min(r6.left + r1, r6.right);
    L10:
        invalidate(this.a);
        return;
    L9:
        Rect r7 = this.c;
        int r8 = this.b.left;
        r7.right = r8;
        this.d.right = r8;
        goto L10
    L5:
        r0 = this.L;
        goto L7
    }

    private void b(long r3) {
        this.f816J = r3;
        this.I = true;
        setPressed(true);
        ViewParent r1 = getParent();
        if (r1 == null) goto L5;
        r1.requestDisallowInterceptTouchEvent(true);
    L5:
        Iterator r0 = this.y.iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        ((i.a) r0.next()).a(this, r3);
        goto L7
    }

    private void b(Canvas r18) {
        int r1 = this.b.height();
        int r2 = this.b.centerY() - (r1 / 2);
        int r3 = r1 + r2;
        if (this.K > 0) goto L6;
        Rect r4 = this.b;
        r18.drawRect(r4.left, r2, r4.right, r3, this.h);
        return;
    L6:
        Rect r5 = this.c;
        int r6 = r5.left;
        int r7 = r5.right;
        int r8 = Math.max(Math.max(this.b.left, r7), this.d.right);
        int r9 = this.b.right;
        if (r8 >= r9) goto L9;
        r18.drawRect(r8, r2, r9, r3, this.h);
    L9:
        int r10 = Math.max(r6, this.d.right);
        if (r7 <= r10) goto L13;
        r18.drawRect(r10, r2, r7, r3, this.g);
    L13:
        if (this.d.width() <= 0) goto L16;
        Rect r11 = this.d;
        r18.drawRect(r11.left, r2, r11.right, r3, this.f);
    L16:
        if (this.N != 0) goto L18;
        return;
    L18:
        long[] r12 = (long[]) a1.a(this.O);
        boolean[] r13 = (boolean[]) a1.a(this.P);
        int r14 = this.p / 2;
        int r15 = 0;
    L20:
        if (r15 >= this.N) goto L26;
        int r16 = ((int) ((((long) this.b.width()) * yp.b(r12[r15], 0, this.K)) / this.K)) - r14;
        Rect r17 = this.b;
        int r19 = r17.left + Math.min(r17.width() - this.p, Math.max(0, r16));
        if (r13[r15] == false) goto L24;
        Paint r20 = this.j;
    L25:
        r18.drawRect(r19, r2, r19 + this.p, r3, r20);
        r15 = r15 + 1;
        goto L20
    L24:
        r20 = this.i;
        goto L25
    }

    public static /* synthetic */ void b(b r0) {
        r0.a();
    }

    private void c() {
        Drawable r0 = this.l;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isStateful() == true) goto L7;
        return;
    L7:
        if (this.l.setState(getDrawableState()) == false) goto L12;
        invalidate();
        return;
    }

    private void c(long r4) {
        if (this.f816J != r4) goto L5;
        return;
    L5:
        this.f816J = r4;
        Iterator r0 = this.y.iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        ((i.a) r0.next()).b(this, r4);
        goto L7
    }

    private long getPositionIncrement() {
        long r0 = this.C;
        if (r0 != (-9223372036854775807L)) goto L9;
        long r1 = this.K;
        if (r1 != (-9223372036854775807L)) goto L8;
        return 0;
    L8:
        return r1 / ((long) this.B);
    L9:
        return r0;
    }

    private String getProgressText() {
        return yp.a(this.v, this.w, this.L);
    }

    private long getScrubberPosition() {
        if (this.b.width() > 0) goto L5;
        return 0;
    L5:
        if (this.K != (-9223372036854775807L)) goto L8;
        return 0;
    L8:
        return (((long) this.d.width()) * this.K) / ((long) this.b.width());
    }

    @Override // com.applovin.exoplayer2.ui.i
    public void a(i.a r2) {
        a1.a(r2);
        this.y.add(r2);
    }

    @Override // com.applovin.exoplayer2.ui.i
    public void a(long[] r2, boolean[] r3, int r4) {
        if (r4 == 0) goto L7;
        if (r2 == null) goto L6;
        if (r3 != null) goto L7;
    L6:
        boolean r0 = false;
    L8:
        a1.a(r0);
        this.N = r4;
        this.O = r2;
        this.P = r3;
        b();
        return;
    L7:
        r0 = true;
        goto L8
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        c();
    }

    @Override // com.applovin.exoplayer2.ui.i
    public long getPreferredUpdateDelay() {
        int r0 = b(this.A, this.b.width());
        if (r0 == 0) goto L10;
        long r1 = this.K;
        if (r1 == 0) goto L10;
        if (r1 == (-9223372036854775807L)) goto L10;
        return r1 / ((long) r0);
    L10:
        return Long.MAX_VALUE;
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable r0 = this.l;
        if (r0 == null) goto L6;
        r0.jumpToCurrentState();
        return;
    }

    @Override // android.view.View
    public void onDraw(Canvas r1) {
        r1.save();
        b(r1);
        a(r1);
        r1.restore();
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean r1, int r2, Rect r3) {
        super.onFocusChanged(r1, r2, r3);
        if (this.I == false) goto L7;
        if (r1 == true) goto L8;
        a(false);
        return;
    L8:
        return;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent r3) {
        super.onInitializeAccessibilityEvent(r3);
        if (r3.getEventType() != 4) goto L5;
        r3.getText().add(getProgressText());
    L5:
        r3.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo r6) {
        super.onInitializeAccessibilityNodeInfo(r6);
        r6.setClassName("android.widget.SeekBar");
        r6.setContentDescription(getProgressText());
        if (this.K > 0) goto L6;
        return;
    L6:
        if (yp.a < 21) goto L8;
        r6.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
        r6.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        return;
    L8:
        r6.addAction(4096);
        r6.addAction(Segment.SIZE);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r5, KeyEvent r6) {
        if (isEnabled() == false) goto L18;
        long r0 = getPositionIncrement();
        if (r5 == 66) goto L14;
        switch(r5) {
            case 21: goto L8;
            case 22: goto L10;
            case 23: goto L14;
            default: goto L18;
        };
    L8:
        r0 = -r0;
    L10:
        if (a(r0) == false) goto L18;
        removeCallbacks(this.x);
        postDelayed(this.x, 1000);
        return true;
    L14:
        if (this.I == false) goto L18;
        a(false);
        return true;
    L18:
        return super.onKeyDown(r5, r6);
    }

    @Override // android.view.View
    protected void onLayout(boolean r5, int r6, int r7, int r8, int r9) {
        int r10 = r8 - r6;
        int r11 = r9 - r7;
        int r12 = getPaddingLeft();
        int r13 = r10 - getPaddingRight();
        if (this.H == false) goto L5;
        int r14 = 0;
    L7:
        if (this.o != 1) goto L9;
        int r1 = (r11 - getPaddingBottom()) - this.n;
        int r2 = r11 - getPaddingBottom();
        int r3 = this.m;
        int r4 = (r2 - r3) - Math.max(r14 - (r3 / 2), 0);
    L10:
        this.a.set(r12, r1, r13, this.n + r1);
        Rect r15 = this.b;
        Rect r16 = this.a;
        r15.set(r16.left + r14, r4, r16.right - r14, this.m + r4);
        if (yp.a < 29) goto L13;
        a(r10, r11);
    L13:
        b();
        return;
    L9:
        r1 = (r11 - this.n) / 2;
        r4 = (r11 - this.m) / 2;
        goto L10
    L5:
        r14 = this.t;
        goto L7
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        int r0 = View.MeasureSpec.getMode(r4);
        int r5 = View.MeasureSpec.getSize(r4);
        if (r0 != 0) goto L6;
        r5 = this.n;
    L9:
        setMeasuredDimension(View.MeasureSpec.getSize(r3), r5);
        c();
        return;
    L6:
        if (r0 == 1073741824) goto L9;
        r5 = Math.min(this.n, r5);
        goto L9
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int r2) {
        Drawable r0 = this.l;
        if (r0 != null) goto L5;
        return;
    L5:
        if (a(r0, r2) == false) goto L9;
        invalidate();
        return;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r8) {
        boolean r1 = false;
        if (isEnabled() == true) goto L5;
    L34:
        return false;
    L5:
        if (this.K <= 0) goto L34;
        Point r0 = a(r8);
        int r2 = r0.x;
        int r3 = r0.y;
        int r4 = r8.getAction();
        if (r4 != 0) goto L10;
        float r9 = r2;
        if (a(r9, r3) == false) goto L34;
        a(r9);
        b(getScrubberPosition());
    L22:
        b();
        invalidate();
        return true;
    L10:
        if (r4 == 1) goto L25;
        if (r4 == 2) goto L16;
        if (r4 == 3) goto L25;
    L16:
        if (this.I == false) goto L34;
        if (r3 >= this.u) goto L20;
        int r10 = this.D;
        float r11 = r10 + ((r2 - r10) / 3);
    L21:
        a(r11);
        c(getScrubberPosition());
        goto L22
    L20:
        this.D = r2;
        r11 = r2;
    L25:
        if (this.I == false) goto L34;
        if (r8.getAction() != 3) goto L29;
        r1 = true;
    L29:
        a(r1);
        return true;
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int r7, Bundle r8) {
        if (super.performAccessibilityAction(r7, r8) == false) goto L6;
        return true;
    L6:
        if (this.K > 0) goto L9;
        return false;
    L9:
        if (r7 != 8192) goto L14;
        if (a(-getPositionIncrement()) == false) goto L18;
    L12:
        a(false);
    L18:
        sendAccessibilityEvent(4);
        return true;
    L14:
        if (r7 == 4096) goto L16;
        return false;
    L16:
        if (a(getPositionIncrement()) == false) goto L18;
        goto L18
    }

    public void setAdMarkerColor(@ColorInt int r2) {
        this.i.setColor(r2);
        invalidate(this.a);
    }

    public void setBufferedColor(@ColorInt int r2) {
        this.g.setColor(r2);
        invalidate(this.a);
    }

    @Override // com.applovin.exoplayer2.ui.i
    public void setBufferedPosition(long r4) {
        if (this.M != r4) goto L5;
        return;
    L5:
        this.M = r4;
        b();
    }

    @Override // com.applovin.exoplayer2.ui.i
    public void setDuration(long r4) {
        if (this.K != r4) goto L5;
        return;
    L5:
        this.K = r4;
        if (this.I == true) goto L8;
    L10:
        b();
        return;
    L8:
        if (r4 != (-9223372036854775807L)) goto L10;
        a(true);
        goto L10
    }

    @Override // android.view.View, com.applovin.exoplayer2.ui.i
    public void setEnabled(boolean r2) {
        super.setEnabled(r2);
        if (this.I == false) goto L7;
        if (r2 == true) goto L8;
        a(true);
        return;
    L8:
        return;
    }

    public void setKeyCountIncrement(int r3) {
        if (r3 <= 0) goto L4;
        boolean r0 = true;
    L5:
        a1.a(r0);
        this.B = r3;
        this.C = -9223372036854775807L;
        return;
    L4:
        r0 = false;
        goto L5
    }

    public void setKeyTimeIncrement(long r4) {
        if (r4 <= 0) goto L5;
        boolean r0 = true;
    L6:
        a1.a(r0);
        this.B = -1;
        this.C = r4;
        return;
    L5:
        r0 = false;
        goto L6
    }

    public void setPlayedAdMarkerColor(@ColorInt int r2) {
        this.j.setColor(r2);
        invalidate(this.a);
    }

    public void setPlayedColor(@ColorInt int r2) {
        this.f.setColor(r2);
        invalidate(this.a);
    }

    @Override // com.applovin.exoplayer2.ui.i
    public void setPosition(long r4) {
        if (this.L != r4) goto L5;
        return;
    L5:
        this.L = r4;
        setContentDescription(getProgressText());
        b();
    }

    public void setScrubberColor(@ColorInt int r2) {
        this.k.setColor(r2);
        invalidate(this.a);
    }

    public void setUnplayedColor(@ColorInt int r2) {
        this.h.setColor(r2);
        invalidate(this.a);
    }
}
