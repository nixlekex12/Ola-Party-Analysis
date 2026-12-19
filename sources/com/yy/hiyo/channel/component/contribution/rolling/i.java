package com.yy.hiyo.channel.component.contribution.rolling;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.yy.hiyo.channel.component.contribution.rolling.strategy.Direction;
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
public final class i {

    @NotNull
    public static final a j = null;

    @NotNull
    private final Paint a;

    @NotNull
    private final com.yy.hiyo.channel.component.contribution.rolling.a b;

    @NotNull
    private final Map<Character, Float> c;

    @NotNull
    private final List<h> d;

    @NotNull
    private List<? extends List<Character>> e;
    private int f;

    @NotNull
    private final Map<Integer, h> g;
    private float h;
    private float i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public i(@NotNull Paint r2, @NotNull com.yy.hiyo.channel.component.contribution.rolling.a r3) {
        Intrinsics.checkNotNullParameter(r2, "textPaint");
        Intrinsics.checkNotNullParameter(r3, "charOrderManager");
        this.a = r2;
        this.b = r3;
        this.c = new LinkedHashMap(36);
        this.d = new ArrayList();
        List<? extends List<Character>> r4 = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(r4, "emptyList()");
        this.e = r4;
        this.g = new LinkedHashMap(8);
        p();
    }

    private final void m(float r1) {
        this.i = r1;
    }

    private final void n(float r1) {
        this.h = r1;
    }

    public final void a(int r4, char r5) {
        ArrayList r0 = new ArrayList();
        r0.add(Character.valueOf(r5));
        h r6 = new h(this, this.a, r0, Direction.SCROLL_UP);
        Integer r7 = Integer.valueOf(r4);
        this.g.put(r7, r6);
    }

    public final float b(char r3, @NotNull Paint r4) {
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

    public final void c() {
        this.g.clear();
        this.d.clear();
    }

    public final void d(@NotNull Canvas r7) {
        Intrinsics.checkNotNullParameter(r7, "canvas");
        Iterator<T> r0 = this.d.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L14;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L8;
        r.v();
    L8:
        h r4 = (h) r2;
        if (this.g.containsKey(Integer.valueOf(r1)) == false) goto L13;
        h r5 = this.g.get(Integer.valueOf(r1));
        if (r5 == null) goto L13;
        r5.a(r7);
        r7.translate(r5.f() + this.f, 0.0f);
    L13:
        r4.a(r7);
        r7.translate(r4.f() + this.f, 0.0f);
        r1 = r3;
        goto L4
    }

    @NotNull
    public final char[] e() {
        int r0 = this.d.size();
        char[] r1 = new char[r0];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1[r2] = this.d.get(r2).e();
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    public final float f() {
        int r0 = this.f * Math.max(0, this.d.size() - 1);
        List<h> r1 = this.d;
        ArrayList r2 = new ArrayList(r.w(r1, 10));
        Iterator<T> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r2.add(Float.valueOf(((h) r3.next()).f()));
        goto L4
    L6:
        float r4 = 0.0f;
        Iterator r5 = r2.iterator();
    L8:
        if (r5.hasNext() == false) goto L10;
        r4 = r4 + ((Number) r5.next()).floatValue();
        goto L8
    L10:
        float r6 = r0 + r4;
        Iterator<Map.Entry<Integer, h>> r7 = this.g.entrySet().iterator();
    L12:
        if (r7.hasNext() == false) goto L14;
        r6 = r6 + (r7.next().getValue().f() + this.f);
        goto L12
    L14:
        return r6;
    }

    public final int g() {
        return this.f;
    }

    public final float h() {
        return this.i;
    }

    public final float i() {
        return this.h;
    }

    public final void j() {
        Iterator<T> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((h) r0.next()).l();
        goto L4
    L6:
        this.b.b();
    }

    public final void k(int r1) {
        this.f = r1;
    }

    public final void l(@NotNull CharSequence r9) {
        Intrinsics.checkNotNullParameter(r9, "targetText");
        String r0 = new String(e());
        int r1 = Math.max(r0.length(), r9.length());
        this.b.c(r0, r9);
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        Pair<List<Character>, Direction> r3 = this.b.d(r0, r9, r2);
        List<Character> r4 = r3.component1();
        Direction r5 = r3.component2();
        if (r2 < (r1 - r0.length())) goto L7;
        this.d.get(r2).n(r4, r5);
    L8:
        r2 = r2 + 1;
        goto L3
    L7:
        this.d.add(r2, new h(this, this.a, r4, r5));
        goto L8
    L9:
        List<h> r10 = this.d;
        ArrayList r6 = new ArrayList(r.w(r10, 10));
        Iterator<T> r11 = r10.iterator();
    L11:
        if (r11.hasNext() == false) goto L13;
        r6.add(((h) r11.next()).d());
        goto L11
    L13:
        this.e = r6;
    }

    public final void o(float r12) {
        c r10 = new c(0, 0.0d, r12, 0, 0.0f, 24, null);
        List<h> r13 = this.d;
        if (r13.isEmpty() == true) goto L8;
        ListIterator<h> r14 = r13.listIterator(r13.size());
    L6:
        if (r14.hasPrevious() == false) goto L10;
        int r0 = r14.previousIndex();
        h r2 = r14.previous();
        b r1 = this.b.f(r10, r0, this.e, r2.g());
        r10 = r2.m(r1.a(), r1.b(), r1.c());
        goto L6
    L10:
        return;
    }

    public final void p() {
        this.c.clear();
        Paint.FontMetrics r0 = this.a.getFontMetrics();
        n(r0.bottom - r0.top);
        m(-r0.top);
        Iterator<T> r1 = this.d.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((h) r1.next()).k();
        goto L4
    }
}
