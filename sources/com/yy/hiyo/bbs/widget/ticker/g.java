package com.yy.hiyo.bbs.widget.ticker;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.yy.base.utils.w0;
import com.yy.hiyo.bbs.widget.ticker.strategy.Direction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class g {

    @NotNull
    public static final a i = null;

    @NotNull
    private final Paint a;

    @NotNull
    private final com.yy.hiyo.bbs.widget.ticker.a b;

    @NotNull
    private final Map<Character, Float> c;

    @NotNull
    private final List<f> d;

    @NotNull
    private List<? extends List<Character>> e;
    private int f;
    private float g;
    private float h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public g(@NotNull Paint r2, @NotNull com.yy.hiyo.bbs.widget.ticker.a r3) {
        Intrinsics.checkNotNullParameter(r2, "textPaint");
        Intrinsics.checkNotNullParameter(r3, "charOrderManager");
        this.a = r2;
        this.b = r3;
        this.c = new LinkedHashMap(36);
        this.d = new ArrayList();
        List<? extends List<Character>> r4 = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(r4, "emptyList()");
        this.e = r4;
        m();
    }

    private final void k(float r1) {
        this.h = r1;
    }

    public final float a(char r3, @NotNull Paint r4) {
        Intrinsics.checkNotNullParameter(r4, "textPaint");
        if (r3 != 0) goto L5;
        return 0.0f;
    L5:
        Float r0 = this.c.get(Character.valueOf(r3));
        if (r0 != null) goto L11;
        float r5 = r4.measureText(String.valueOf(r3));
        Character r6 = Character.valueOf(r3);
        Float r1 = Float.valueOf(r5);
        this.c.put(r6, r1);
        return r5;
    L11:
        return r0.floatValue();
    }

    public final void b(@NotNull Canvas r4) {
        Intrinsics.checkNotNullParameter(r4, "canvas");
        Iterator<T> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        f r1 = (f) r0.next();
        r1.a(r4);
        r4.translate(r1.g() + this.f, 0.0f);
        goto L4
    }

    @NotNull
    public final char[] c() {
        int r0 = this.d.size();
        char[] r1 = new char[r0];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1[r2] = this.d.get(r2).f();
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    public final float d() {
        int r0 = this.f * Math.max(0, this.d.size() - 1);
        List<f> r1 = this.d;
        ArrayList r2 = new ArrayList(r.w(r1, 10));
        Iterator<T> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r2.add(Float.valueOf(((f) r3.next()).g()));
        goto L4
    L6:
        float r4 = 0.0f;
        Iterator r5 = r2.iterator();
    L8:
        if (r5.hasNext() == false) goto L11;
        r4 = r4 + ((Number) r5.next()).floatValue();
        goto L8
    L11:
        return r4 + r0;
    }

    public final int e() {
        return this.f;
    }

    public final float f() {
        return this.h;
    }

    public final float g() {
        return this.g;
    }

    public final void h() {
        Iterator<T> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((f) r0.next()).m();
        goto L4
    L6:
        this.b.b();
    }

    public final void i(int r1) {
        this.f = r1;
    }

    public final void j(@NotNull CharSequence r9) {
        Intrinsics.checkNotNullParameter(r9, "targetText");
        String r0 = new String(c());
        int r1 = Math.max(r0.length(), r9.length());
        this.b.c(r0, r9);
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        Pair<List<Character>, Direction> r3 = this.b.d(r0, r9, r2);
        List<Character> r4 = r3.component1();
        Direction r5 = r3.component2();
        if (r2 < (r1 - r0.length())) goto L7;
        this.d.get(r2).o(r4, r5);
    L8:
        r2 = r2 + 1;
        goto L3
    L7:
        this.d.add(r2, new f(this, this.a, r4, r5));
        goto L8
    L9:
        List<f> r10 = this.d;
        ArrayList r6 = new ArrayList(r.w(r10, 10));
        Iterator<T> r11 = r10.iterator();
    L11:
        if (r11.hasNext() == false) goto L13;
        r6.add(((f) r11.next()).e());
        goto L11
    L13:
        this.e = r6;
    }

    public final void l(float r12) {
        c r10 = new c(0, 0.0d, r12, 0, 0.0f, 24, null);
        List<f> r13 = this.d;
        if (r13.isEmpty() == true) goto L8;
        ListIterator<f> r14 = r13.listIterator(r13.size());
    L6:
        if (r14.hasPrevious() == false) goto L10;
        int r0 = r14.previousIndex();
        f r2 = r14.previous();
        b r1 = this.b.f(r10, r0, this.e, r2.h());
        r10 = r2.n(r1.a(), r1.b(), r1.c());
        goto L6
    L10:
        return;
    }

    public final void m() {
        this.c.clear();
        Paint.FontMetrics r0 = this.a.getFontMetrics();
        float r1 = r0.bottom;
        float r2 = r0.top;
        this.g = r1 - r2;
        k((-r2) - w0.d(1.0f));
        Iterator<T> r3 = this.d.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((f) r3.next()).l();
        goto L4
    }
}
