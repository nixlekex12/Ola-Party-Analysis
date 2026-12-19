package com.yy.hiyo.channel.module.recommend.base.bean;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class g1 {

    @NotNull
    private final List<n> a;

    @NotNull
    private final List<com.yy.appbase.recommend.bean.a> b;

    @Nullable
    private z0 c;

    @Nullable
    private u0 d;

    @Nullable
    private h e;

    @Nullable
    private j1 f;

    @Nullable
    private l g;

    @Nullable
    private List<String> h;

    @Nullable
    private List<String> i;

    @SourceDebugExtension
    public static final class a<T> implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d(Integer.valueOf(((com.yy.appbase.recommend.bean.o) r1).getPosition()), Integer.valueOf(((com.yy.appbase.recommend.bean.o) r2).getPosition()));
        }
    }

    public g1() {
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    @NotNull
    public final List<com.yy.appbase.recommend.bean.a> a() {
        return this.b;
    }

    @Nullable
    public final List<String> b() {
        return this.h;
    }

    @Nullable
    public final List<String> c() {
        return this.i;
    }

    @NotNull
    public final Map<Integer, Object> d(boolean r9) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = this.a.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.add((n) r1.next());
        goto L4
    L6:
        Iterator<T> r2 = this.b.iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        r0.add((com.yy.appbase.recommend.bean.a) r2.next());
        goto L8
    L10:
        z0 r3 = this.c;
        if (r3 == null) goto L13;
        r0.add(r3);
    L13:
        u0 r4 = this.d;
        if (r4 == null) goto L16;
        r0.add(r4);
    L16:
        l r5 = this.g;
        if (r5 == null) goto L19;
        r0.add(r5);
    L19:
        h r6 = this.e;
        if (r6 == null) goto L22;
        r0.add(r6);
    L22:
        j1 r7 = this.f;
        if (r7 == null) goto L26;
        r0.add(r7);
    L26:
        if (r0.size() <= 1) goto L28;
        kotlin.collections.r.z(r0, new a());
    L28:
        LinkedHashMap r8 = new LinkedHashMap();
        Iterator r10 = r0.iterator();
        int r11 = -1;
    L30:
        if (r10.hasNext() == false) goto L86;
        com.yy.appbase.recommend.bean.o r12 = (com.yy.appbase.recommend.bean.o) r10.next();
        int r13 = r12.getPosition();
        if (r13 > r11) goto L34;
        r13 = r11 + 1;
    L71:
        if ((r12 instanceof r) == true) goto L85;
        if ((r12 instanceof e1) == true) goto L85;
        if ((r12 instanceof s0) == true) goto L85;
        if ((r12 instanceof b0) == true) goto L85;
        if ((r12 instanceof y) == true) goto L85;
        if ((r12 instanceof m) == true) goto L85;
        if ((r12 instanceof i1) == true) goto L85;
        r11 = r13;
    L85:
        r8.put(Integer.valueOf(r13), r12);
        goto L30
    L34:
        if (r9 == false) goto L54;
        if (r11 != (-1)) goto L54;
        if ((((r13 - r11) - 1) % 2) != 0) goto L71;
        if ((r12 instanceof r) == true) goto L71;
        if ((r12 instanceof e1) == true) goto L71;
        if ((r12 instanceof s0) == true) goto L71;
        if ((r12 instanceof b0) == true) goto L71;
        if ((r12 instanceof y) == true) goto L71;
        if ((r12 instanceof m) == true) goto L71;
        if ((r12 instanceof i1) == true) goto L71;
    L69:
        r13 = r13 + 1;
    L54:
        if ((((r13 - r11) - 1) % 2) != 1) goto L71;
        if ((r12 instanceof r) == true) goto L71;
        if ((r12 instanceof e1) == true) goto L71;
        if ((r12 instanceof s0) == true) goto L71;
        if ((r12 instanceof b0) == true) goto L71;
        if ((r12 instanceof y) == true) goto L71;
        if ((r12 instanceof m) == true) goto L71;
        if ((r12 instanceof i1) == true) goto L71;
    L86:
        return r8;
    }

    @NotNull
    public final List<n> e() {
        return this.a;
    }

    public final boolean f() {
        if (this.a.isEmpty() == true) goto L5;
    L15:
        return false;
    L5:
        if (this.b.isEmpty() == false) goto L15;
        if (this.c != null) goto L15;
        if (this.d != null) goto L15;
        if (this.e != null) goto L15;
        if (this.f != null) goto L15;
        return true;
    }

    public final void g(@Nullable List<String> r1) {
        this.h = r1;
    }

    public final void h(@Nullable List<String> r1) {
        this.i = r1;
    }

    public final void i(@Nullable h r1) {
        this.e = r1;
    }

    public final void j(@Nullable l r1) {
        this.g = r1;
    }

    public final void k(@Nullable u0 r1) {
        this.d = r1;
    }

    public final void l(@Nullable z0 r1) {
        this.c = r1;
    }

    public final void m(@Nullable j1 r1) {
        this.f = r1;
    }

    @NotNull
    public String toString() {
        return "TabExtraData(groupList=" + this.a + ", bannerList=" + this.b + ", ranking=" + this.c + ", quickJoin=" + this.d + ", followReminder=" + this.e + ", title=" + this.f + ')';
    }
}
