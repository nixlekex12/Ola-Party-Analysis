package com.yy.hiyo.channel.component.contribution.rolling;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hiyo.channel.component.contribution.rolling.strategy.Direction;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class h {

    @NotNull
    private final i a;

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

    public h(@NotNull i r2, @NotNull Paint r3, @NotNull List<Character> r4, @NotNull Direction r5) {
        Intrinsics.checkNotNullParameter(r2, "manager");
        Intrinsics.checkNotNullParameter(r3, "textPaint");
        Intrinsics.checkNotNullParameter(r4, "changeCharList");
        Intrinsics.checkNotNullParameter(r5, HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        j();
    }

    private static final void b(h r8, Canvas r9, int r10, float r11) {
        if (r10 >= 0) goto L4;
        return;
    L4:
        if (r10 < r8.c.size()) goto L6;
        return;
    L6:
        if (r8.c.get(r10).charValue() == 0) goto L11;
        r9.drawText(c(r8, r10), 0, 1, 0.0f, r11, r8.b);
        return;
    }

    private static final char[] c(h r4, int r5) {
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

    private final void j() {
        if (this.c.size() >= 2) goto L5;
        o(i());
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
        this.m = this.a.b(r6, this.b);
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
        this.o = this.a.b(r4, this.b);
        k();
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

    private final void o(char r1) {
        this.f = r1;
    }

    public final void a(@NotNull Canvas r5) {
        Intrinsics.checkNotNullParameter(r5, "canvas");
        b(this, r5, this.k + 1, ((float) this.j) - (this.a.i() * this.d.getValue()));
        b(this, r5, this.k, (float) this.j);
        b(this, r5, this.k - 1, ((float) this.j) + (this.a.i() * this.d.getValue()));
    }

    @NotNull
    public final List<Character> d() {
        return this.c;
    }

    public final char e() {
        return this.f;
    }

    public final float f() {
        return this.e;
    }

    public final int g() {
        return this.k;
    }

    public final char h() {
        if (this.c.size() >= 2) goto L6;
        return 0;
    L6:
        return ((Character) r.h0(this.c)).charValue();
    }

    public final char i() {
        if (this.c.isEmpty() == false) goto L6;
        return 0;
    L6:
        return ((Character) r.t0(this.c)).charValue();
    }

    public final void k() {
        this.g = this.a.b(h(), this.b);
        this.h = this.a.b(i(), this.b);
        this.e = Math.max(this.g, this.m);
    }

    public final void l() {
        o(i());
        this.j = 0.0d;
        this.i = 0.0d;
    }

    @NotNull
    public final c m(int r10, double r11, double r13) {
        this.k = r10;
        o(this.c.get(r10).charValue());
        double r0 = this.i * (1.0d - r13);
        this.j = ((((double) this.a.i()) * r11) * ((double) this.d.getValue())) + r0;
        float r12 = this.o;
        float r1 = this.m;
        float r8 = ((r12 - r1) * ((float) r13)) + r1;
        this.e = r8;
        return new c(this.k, r11, r13, this.f, r8);
    }

    public final void n(@NotNull List<Character> r2, @NotNull Direction r3) {
        Intrinsics.checkNotNullParameter(r2, "charList");
        Intrinsics.checkNotNullParameter(r3, "dir");
        this.c = r2;
        this.d = r3;
        j();
        this.k = 0;
        this.i = this.j;
        this.j = 0.0d;
    }
}
