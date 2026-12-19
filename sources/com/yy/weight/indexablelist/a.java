package com.yy.weight.indexablelist;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.Adapter;
import android.widget.ListView;
import android.widget.SectionIndexer;
import com.yy.base.utils.e0;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private float a;
    private float b;
    private float c;
    private float d;
    private float e;
    private float f;
    private int g;
    private int h;
    private int i;
    private int j;
    private boolean k;
    private ListView l;
    private SectionIndexer m;
    private String[] n;
    private RectF o;
    private int p;
    private int q;
    private Handler r;

    /* JADX INFO: renamed from: com.yy.weight.indexablelist.a$a, reason: collision with other inner class name */
    class C2726a implements Handler.Callback {
        final /* synthetic */ a a;

        C2726a(a r1) {
            this.a = r1;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r13) {
            int r14 = a.c(this.a);
            if (r14 != 1) goto L5;
            a r15 = this.a;
            a.d(r15, (float) (((double) a.a(r15)) + (((double) (1.0f - a.a(this.a))) * 0.2d)));
            if (a.a(this.a) <= 0.9d) goto L15;
            a.d(this.a, 1.0f);
            a.f(this.a, 2);
        L15:
            a.b(this.a).invalidate();
            a.e(this.a, 10);
        L16:
            return true;
        L5:
            if (r14 == 2) goto L11;
            if (r14 == 3) goto L8;
            return true;
        L8:
            a r16 = this.a;
            a.d(r16, (float) (((double) a.a(r16)) - (((double) a.a(this.a)) * 0.2d)));
            if (a.a(this.a) >= 0.1d) goto L15;
            a.d(this.a, 0.0f);
            a.f(this.a, 0);
            goto L15
        L11:
            a.f(this.a, 3);
            goto L16
        }
    }

    public a(Context r3, ListView r4) {
        this.j = -1;
        this.p = -1;
        this.q = -16777216;
        this.r = new Handler(new C2726a(this));
        this.d = r3.getResources().getDisplayMetrics().density;
        this.e = r3.getResources().getDisplayMetrics().scaledDensity;
        this.l = r4;
        n(r4.getAdapter());
        float r5 = this.d;
        this.a = 20.0f * r5;
        this.b = 10.0f * r5;
        this.c = r5 * 5.0f;
    }

    static /* bridge */ /* synthetic */ float a(a r0) {
        return r0.f;
    }

    static /* bridge */ /* synthetic */ ListView b(a r0) {
        return r0.l;
    }

    static /* bridge */ /* synthetic */ int c(a r0) {
        return r0.g;
    }

    static /* bridge */ /* synthetic */ void d(a r0, float r1) {
        r0.f = r1;
    }

    static /* bridge */ /* synthetic */ void e(a r0, long r1) {
        r0.i(r1);
    }

    static /* bridge */ /* synthetic */ void f(a r0, int r1) {
        r0.o(r1);
    }

    private void i(long r5) {
        this.r.removeMessages(0);
        this.r.sendEmptyMessageAtTime(0, SystemClock.uptimeMillis() + r5);
    }

    private int j(float r5) {
        String[] r0 = this.n;
        if (r0 != null) goto L5;
    L16:
        return 0;
    L5:
        if (r0.length == 0) goto L16;
        RectF r1 = this.o;
        float r2 = r1.top;
        if (r5 >= (this.b + r2)) goto L10;
        return 0;
    L10:
        float r3 = r2 + r1.height();
        float r4 = this.b;
        if (r5 >= (r3 - r4)) goto L13;
        RectF r6 = this.o;
        return (int) (((r5 - r6.top) - r4) / ((r6.height() - (this.b * 2.0f)) / this.n.length));
    L13:
        return this.n.length - 1;
    }

    private void o(int r4) {
        if (r4 >= 0) goto L4;
        return;
    L4:
        if (r4 > 3) goto L21;
        this.g = r4;
        if (r4 != 0) goto L9;
    L17:
        this.r.removeMessages(0);
        return;
    L9:
        if (r4 != 1) goto L11;
        this.f = 0.0f;
        long r0 = 0;
    L16:
        i(r0);
        return;
    L11:
        if (r4 == 2) goto L17;
        if (r4 == 3) goto L14;
        return;
    L14:
        this.f = 1.0f;
        r0 = 3000;
        goto L16
    }

    public boolean g(float r2, float r3) {
        return this.o.contains(r2, r3);
    }

    public void h(Canvas r14) {
        if (this.g != 0) goto L5;
        return;
    L5:
        Paint r0 = new Paint();
        r0.setColor(this.q);
        r0.setAlpha((int) (this.f * 64.0f));
        r0.setAntiAlias(true);
        RectF r2 = this.o;
        float r3 = this.d;
        r14.drawRoundRect(r2, r3 * 5.0f, r3 * 5.0f, r0);
        String[] r1 = this.n;
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.length <= 0) goto L18;
        int r4 = 0;
        if (this.j < 0) goto L12;
        Paint r5 = new Paint();
        r5.setColor(this.q);
        r5.setAlpha(96);
        r5.setAntiAlias(true);
        r5.setShadowLayer(3.0f, 0.0f, 0.0f, Color.argb(64, 0, 0, 0));
        Paint r6 = new Paint();
        r6.setColor(this.p);
        r6.setAntiAlias(true);
        r6.setTextSize(this.e * 50.0f);
        float r7 = r6.measureText(this.n[this.j]);
        float r8 = ((this.c * 2.0f) + r6.descent()) - r6.ascent();
        int r9 = this.h;
        int r11 = this.i;
        RectF r10 = new RectF((r9 - r8) / 2.0f, (r11 - r8) / 2.0f, ((r9 - r8) / 2.0f) + r8, ((r11 - r8) / 2.0f) + r8);
        float r12 = this.d;
        r14.drawRoundRect(r10, r12 * 5.0f, r12 * 5.0f, r5);
        r14.drawText(this.n[this.j], (r10.left + ((r8 - r7) / 2.0f)) - 1.0f, ((r10.top + this.c) - r6.ascent()) + 1.0f, r6);
    L12:
        Paint r13 = new Paint();
        r13.setColor(this.p);
        r13.setAlpha((int) (this.f * 255.0f));
        r13.setAntiAlias(true);
        r13.setTextSize(this.e * 12.0f);
        float r15 = (this.o.height() - (this.b * 2.0f)) / this.n.length;
        float r16 = (r15 - (r13.descent() - r13.ascent())) / 2.0f;
    L13:
        String[] r17 = this.n;
        if (r4 >= r17.length) goto L19;
        float r18 = (this.a - r13.measureText(r17[r4])) / 2.0f;
        String r19 = this.n[r4];
        RectF r20 = this.o;
        r14.drawText(r19, r20.left + r18, (((r20.top + this.b) + (r4 * r15)) + r16) - r13.ascent(), r13);
        r4 = r4 + 1;
        goto L13
    L19:
        return;
    }

    public void k() {
        if (this.g != 2) goto L6;
        o(3);
        return;
    }

    public void l(int r3, int r4, int r5, int r6) {
        this.h = r3;
        this.i = r4;
        if (e0.f() == false) goto L5;
        float r7 = r3;
        float r8 = this.b;
        this.o = new RectF((r7 - r8) - this.a, r8, r7 - r8, r4 - r8);
        return;
    L5:
        float r9 = this.b;
        this.o = new RectF(r9, r9, this.a + r9, r4 - r9);
    }

    public boolean m(MotionEvent r6) {
        int r0 = r6.getAction();
        if (r0 == 0) goto L22;
        if (r0 == 1) goto L16;
        if (r0 == 2) goto L8;
        return false;
    L8:
        if (this.k == true) goto L10;
    L29:
        return false;
    L10:
        if (g(r6.getX(), r6.getY()) == false) goto L14;
        int r7 = j(r6.getY());
        this.j = r7;
        SectionIndexer r1 = this.m;
        if (r1 == null) goto L14;
        this.l.setSelection(r1.getPositionForSection(r7));
    L14:
        return true;
    L16:
        if (this.k == false) goto L19;
        this.k = false;
        this.j = -1;
    L19:
        if (this.g != 2) goto L29;
        o(3);
        goto L29
    L22:
        if (this.g == 0) goto L29;
        if (g(r6.getX(), r6.getY()) == false) goto L29;
        o(2);
        this.k = true;
        int r8 = j(r6.getY());
        this.j = r8;
        SectionIndexer r2 = this.m;
        if (r2 == null) goto L28;
        this.l.setSelection(r2.getPositionForSection(r8));
    L28:
        return true;
    }

    public void n(Adapter r2) {
        if ((r2 instanceof SectionIndexer) == false) goto L6;
        SectionIndexer r3 = (SectionIndexer) r2;
        this.m = r3;
        this.n = (String[]) r3.getSections();
        return;
    }

    public void p(int r1) {
        this.q = r1;
    }

    public void q(int r1) {
        this.p = r1;
    }

    public void r() {
        int r0 = this.g;
        if (r0 != 0) goto L6;
        o(1);
        return;
    L6:
        if (r0 != 3) goto L10;
        o(3);
        return;
    }
}
