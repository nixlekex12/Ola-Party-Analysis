package com.yy.hiyo.bbs.widget.ticker;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hiyo.bbs.widget.ticker.strategy.Direction;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class f {

    @NotNull
    private final g a;

    @NotNull
    private final Paint b;

    @NotNull
    private List<Character> c;

    @NotNull
    private Direction d;
    private float e;
    private char f;
    private float g;
    private float h;
    private double i;
    private double j;
    private int k;
    private char l;
    private float m;
    private char n;
    private float o;

    public f(@NotNull g r2, @NotNull Paint r3, @NotNull List<Character> r4, @NotNull Direction r5) {
        Intrinsics.checkNotNullParameter(r2, "manager");
        Intrinsics.checkNotNullParameter(r3, "textPaint");
        Intrinsics.checkNotNullParameter(r4, "changeCharList");
        Intrinsics.checkNotNullParameter(r5, HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        k();
    }

    private static final void b(f r8, Canvas r9, int r10, float r11, float r12) {
        if (r10 >= 0) goto L4;
        return;
    L4:
        if (r10 < r8.c.size()) goto L6;
        return;
    L6:
        if (r8.c.get(r10).charValue() == 0) goto L11;
        r9.drawText(c(r8, r10), 0, 1, r11, r12, r8.b);
        return;
    }

    private static final char[] c(f r4, int r5) {
        char[] r1 = new char[1];
        int r2 = 0;
    L3:
        if (r2 >= 1) goto L5;
        r1[r2] = r4.c.get(r5).charValue();
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    static /* synthetic */ void d(f r1, Canvas r2, int r3, float r4, float r5, int r6, Object r7) {
        if ((r6 & 8) == 0) goto L6;
        r4 = 0.0f;
    L6:
        if ((r6 & 16) == 0) goto L8;
        r5 = 0.0f;
    L8:
        b(r1, r2, r3, r4, r5);
    }

    private final void k() {
        if (this.c.size() >= 2) goto L5;
        this.f = j();
    L5:
        Iterator<T> r0 = this.c.iterator();
    L6:
        Character r3 = null;
        char r4 = 0;
        if (r0.hasNext() == false) goto L14;
        Object r1 = r0.next();
        if (((Character) r1).charValue() == 0) goto L11;
        boolean r5 = true;
    L12:
        if (r5 == false) goto L6;
    L15:
        Character r2 = (Character) r1;
        if (r2 == null) goto L18;
        char r6 = r2.charValue();
    L19:
        this.l = r6;
        this.m = this.a.a(r6, this.b);
        List<Character> r7 = this.c;
        ListIterator<Character> r8 = r7.listIterator(r7.size());
    L21:
        if (r8.hasPrevious() == false) goto L28;
        Character r9 = r8.previous();
        if (r9.charValue() == 0) goto L25;
        boolean r10 = true;
    L26:
        if (r10 == false) goto L21;
        r3 = r9;
        goto L28
    L25:
        r10 = false;
    L28:
        Character r11 = r3;
        if (r11 == null) goto L31;
        r4 = r11.charValue();
    L31:
        this.n = r4;
        this.o = this.a.a(r4, this.b);
        l();
        return;
    L18:
        r6 = 0;
        goto L19
    L11:
        r5 = false;
        goto L12
    L14:
        r1 = null;
        goto L15
    }

    public final void a(@NotNull Canvas r9) {
        Intrinsics.checkNotNullParameter(r9, "canvas");
        int r7 = r9.save();
        Rect r0 = r9.getClipBounds();
        Intrinsics.checkNotNullExpressionValue(r0, "canvas.clipBounds");
        r9.clipRect(0, r0.top, (int) this.e, r0.bottom);
        if (this.d.getOrientation() != 0) goto L5;
        float r4 = 0.0f;
        int r5 = 16;
        Object r6 = null;
        d(this, r9, this.k + 1, ((float) this.j) - (this.e * this.d.getValue()), 0.0f, 16, null);
        d(this, r9, this.k, (float) this.j, 0.0f, 16, null);
        int r2 = this.k - 1;
        float r3 = ((float) this.j) + (this.e * this.d.getValue());
    L6:
        d(this, r9, r2, r3, r4, r5, r6);
        r9.restoreToCount(r7);
        return;
    L5:
        r3 = 0.0f;
        r5 = 8;
        r6 = null;
        d(this, r9, this.k + 1, 0.0f, ((float) this.j) - (this.a.g() * this.d.getValue()), 8, null);
        d(this, r9, this.k, 0.0f, (float) this.j, 8, null);
        r2 = this.k - 1;
        r4 = ((float) this.j) + (this.a.g() * this.d.getValue());
        goto L6
    }

    @NotNull
    public final List<Character> e() {
        return this.c;
    }

    public final char f() {
        return this.f;
    }

    public final float g() {
        return this.e;
    }

    public final int h() {
        return this.k;
    }

    public final char i() {
        if (this.c.size() >= 2) goto L6;
        return 0;
    L6:
        return ((Character) r.h0(this.c)).charValue();
    }

    public final char j() {
        if (this.c.isEmpty() == false) goto L6;
        return 0;
    L6:
        return ((Character) r.t0(this.c)).charValue();
    }

    public final void l() {
        this.g = this.a.a(i(), this.b);
        this.h = this.a.a(j(), this.b);
        this.e = Math.max(this.g, this.m);
    }

    public final void m() {
        this.f = j();
        this.j = 0.0d;
        this.i = 0.0d;
    }

    @NotNull
    public final c n(int r10, double r11, double r13) {
        this.k = r10;
        this.f = this.c.get(r10).charValue();
        double r0 = this.i * (1.0d - r13);
        if (this.d.getOrientation() != 0) goto L5;
        float r12 = this.e;
    L6:
        this.j = ((((double) r12) * r11) * ((double) this.d.getValue())) + r0;
        float r14 = this.o;
        float r1 = this.m;
        float r8 = ((r14 - r1) * ((float) r13)) + r1;
        this.e = r8;
        return new c(this.k, r11, r13, this.f, r8);
    L5:
        r12 = this.a.g();
        goto L6
    }

    public final void o(@NotNull List<Character> r2, @NotNull Direction r3) {
        Intrinsics.checkNotNullParameter(r2, "charList");
        Intrinsics.checkNotNullParameter(r3, "dir");
        this.c = r2;
        this.d = r3;
        k();
        this.k = 0;
        this.i = this.j;
        this.j = 0.0d;
    }
}
