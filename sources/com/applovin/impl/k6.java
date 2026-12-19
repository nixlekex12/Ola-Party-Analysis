package com.applovin.impl;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class k6 extends oc {
    private static final int[] f = null;
    private static final tg g = null;
    private static final tg h = null;
    private final f8.b d;
    private final AtomicReference e;

    static /* synthetic */ class a {
    }

    protected static final class b implements Comparable {
        public final boolean a;
        private final String b;
        private final d c;
        private final boolean d;
        private final int f;
        private final int g;
        private final int h;
        private final int i;
        private final int j;
        private final boolean k;
        private final int l;
        private final int m;
        private final int n;
        private final int o;

        public b(d9 r7, d r8, int r9) {
            this.c = r8;
            this.b = k6.a(r7.c);
            int r0 = 0;
            this.d = k6.a(r9, false);
            int r10 = 0;
        L3:
            int r2 = Integer.MAX_VALUE;
            if (r10 >= r8.n.size()) goto L9;
            int r1 = k6.a(r7, (String) r8.n.get(r10), false);
            if (r1 > 0) goto L10;
            r10 = r10 + 1;
        L10:
            this.g = r10;
            this.f = r1;
            this.h = Integer.bitCount(r7.f & r8.o);
            boolean r3 = true;
            if ((r7.d & 1) == 0) goto L13;
            boolean r11 = true;
        L14:
            this.k = r11;
            int r12 = r7.z;
            this.l = r12;
            this.m = r7.A;
            int r4 = r7.i;
            this.n = r4;
            if (r4 != (-1)) goto L17;
        L18:
            if (r12 != (-1)) goto L20;
        L23:
            this.a = r3;
            String[] r13 = yp.e();
            int r5 = 0;
        L25:
            if (r5 >= r13.length) goto L30;
            int r6 = k6.a(r7, r13[r5], false);
            if (r6 > 0) goto L31;
            r5 = r5 + 1;
        L31:
            this.i = r5;
            this.j = r6;
        L33:
            if (r0 >= r8.r.size()) goto L40;
            String r14 = r7.m;
            if (r14 == null) goto L39;
            if (r14.equals(r8.r.get(r0)) == false) goto L39;
            r2 = r0;
        L39:
            r0 = r0 + 1;
        L40:
            this.o = r2;
            return;
        L30:
            r5 = Integer.MAX_VALUE;
            r6 = 0;
            goto L31
        L20:
            if (r12 <= r8.p) goto L23;
        L22:
            r3 = false;
            goto L23
        L17:
            if (r4 > r8.q) goto L22;
        L13:
            r11 = false;
            goto L14
        L9:
            r10 = Integer.MAX_VALUE;
            r1 = 0;
            goto L10
        }

        public int a(b r6) {
            if (this.a == true) goto L5;
        L7:
            tg r0 = k6.c().c();
        L8:
            w3 r1 = w3.e().a(this.d, r6.d).a(Integer.valueOf(this.g), Integer.valueOf(r6.g), tg.a().c()).a(this.f, r6.f).a(this.h, r6.h).a(this.a, r6.a).a(Integer.valueOf(this.o), Integer.valueOf(r6.o), tg.a().c());
            Integer r2 = Integer.valueOf(this.n);
            Integer r3 = Integer.valueOf(r6.n);
            if (this.c.v == false) goto L11;
            tg r4 = k6.c().c();
        L12:
            w3 r5 = r1.a(r2, r3, r4).a(this.k, r6.k).a(Integer.valueOf(this.i), Integer.valueOf(r6.i), tg.a().c()).a(this.j, r6.j).a(Integer.valueOf(this.l), Integer.valueOf(r6.l), r0).a(Integer.valueOf(this.m), Integer.valueOf(r6.m), r0);
            Integer r7 = Integer.valueOf(this.n);
            Integer r8 = Integer.valueOf(r6.n);
            if (yp.a(this.b, r6.b) == true) goto L17;
            r0 = k6.d();
        L17:
            return r5.a(r7, r8, r0).d();
        L11:
            r4 = k6.d();
            goto L12
        L5:
            if (this.d == false) goto L7;
            r0 = k6.c();
            goto L8
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object r1) {
            return a((b) r1);
        }
    }

    protected static final class c implements Comparable {
        private final boolean a;
        private final boolean b;

        public c(d9 r3, int r4) {
            boolean r0 = true;
            if ((r3.d & 1) != 0) goto L6;
            r0 = false;
        L6:
            this.a = r0;
            this.b = k6.a(r4, false);
        }

        public int a(c r4) {
            return w3.e().a(this.b, r4.b).a(this.a, r4.a).d();
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object r1) {
            return a((c) r1);
        }
    }

    public static final class d extends vo {
        public static final d O = null;
        public static final d P = null;
        public static final m2.a Q = null;
        public final int B;
        public final boolean C;
        public final boolean D;
        public final boolean E;
        public final boolean F;
        public final boolean G;
        public final boolean H;
        public final boolean I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public final boolean f823J;
        public final boolean K;
        public final boolean L;
        private final SparseArray M;
        private final SparseBooleanArray N;

        static {
            d r0 = new e().b();
            O = r0;
            P = r0;
            Q = new fz();
        }

        private d(e r2) {
            super(r2);
            this.C = e.h(r2);
            this.D = e.i(r2);
            this.E = e.j(r2);
            this.F = e.k(r2);
            this.G = e.l(r2);
            this.H = e.m(r2);
            this.I = e.a(r2);
            this.B = e.b(r2);
            this.f823J = e.c(r2);
            this.K = e.d(r2);
            this.L = e.e(r2);
            this.M = e.f(r2);
            this.N = e.g(r2);
        }

        /* synthetic */ d(e r1, a r2) {
            this(r1);
        }

        public static d a(Context r1) {
            return new e(r1).b();
        }

        private static boolean a(SparseArray r5, SparseArray r6) {
            int r0 = r5.size();
            if (r6.size() == r0) goto L5;
            return false;
        L5:
            int r1 = 0;
        L6:
            if (r1 >= r0) goto L14;
            int r3 = r6.indexOfKey(r5.keyAt(r1));
            if (r3 < 0) goto L13;
            if (a((Map) r5.valueAt(r1), (Map) r6.valueAt(r3)) == false) goto L13;
            r1 = r1 + 1;
        L13:
            return false;
        L14:
            return true;
        }

        private static boolean a(SparseBooleanArray r4, SparseBooleanArray r5) {
            int r0 = r4.size();
            if (r5.size() == r0) goto L5;
            return false;
        L5:
            int r1 = 0;
        L6:
            if (r1 >= r0) goto L11;
            if (r5.indexOfKey(r4.keyAt(r1)) < 0) goto L9;
            r1 = r1 + 1;
            goto L6
        L9:
            return false;
        L11:
            return true;
        }

        private static boolean a(Map r4, Map r5) {
            int r0 = r4.size();
            if (r5.size() == r0) goto L5;
            return false;
        L5:
            Iterator r6 = r4.entrySet().iterator();
        L7:
            if (r6.hasNext() == false) goto L13;
            Map.Entry r1 = (Map.Entry) r6.next();
            qo r2 = (qo) r1.getKey();
            if (r5.containsKey(r2) == false) goto L12;
            if (yp.a(r1.getValue(), r5.get(r2)) == true) goto L7;
        L12:
            return false;
        L13:
            return true;
        }

        private static /* synthetic */ d b(Bundle r2) {
            return new e(r2, null).b();
        }

        private static String b(int r1) {
            return Integer.toString(r1, 36);
        }

        static /* synthetic */ String c(int r0) {
            return b(r0);
        }

        public static /* synthetic */ d d(Bundle r0) {
            return b(r0);
        }

        public final f a(int r2, qo r3) {
            Map r4 = (Map) this.M.get(r2);
            if (r4 != null) goto L7;
            return null;
        L7:
            return (f) r4.get(r3);
        }

        public final boolean b(int r2, qo r3) {
            Map r4 = (Map) this.M.get(r2);
            if (r4 != null) goto L5;
        L7:
            return false;
        L5:
            if (r4.containsKey(r3) == false) goto L7;
            return true;
        }

        public final boolean d(int r2) {
            return this.N.get(r2);
        }

        @Override // com.applovin.impl.vo
        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L41:
            return false;
        L8:
            if (d.class != r5.getClass()) goto L41;
            d r6 = (d) r5;
            if (super.equals(r6) == true) goto L13;
        L39:
            return false;
        L13:
            if (this.C != r6.C) goto L39;
            if (this.D != r6.D) goto L39;
            if (this.E != r6.E) goto L39;
            if (this.F != r6.F) goto L39;
            if (this.G != r6.G) goto L39;
            if (this.H != r6.H) goto L39;
            if (this.I != r6.I) goto L39;
            if (this.B != r6.B) goto L39;
            if (this.f823J != r6.f823J) goto L39;
            if (this.K != r6.K) goto L39;
            if (this.L != r6.L) goto L39;
            if (a(this.N, r6.N) == false) goto L39;
            if (a(this.M, r6.M) == false) goto L39;
            return true;
        }

        @Override // com.applovin.impl.vo
        public int hashCode() {
            return ((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.C ? 1 : 0)) * 31) + (this.D ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31) + (this.G ? 1 : 0)) * 31) + (this.H ? 1 : 0)) * 31) + (this.I ? 1 : 0)) * 31) + this.B) * 31) + (this.f823J ? 1 : 0)) * 31) + (this.K ? 1 : 0)) * 31) + (this.L ? 1 : 0);
        }
    }

    public static final class e extends vo.a {
        private boolean A;
        private boolean B;
        private boolean C;
        private boolean D;
        private int E;
        private boolean F;
        private boolean G;
        private boolean H;
        private final SparseArray I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        private final SparseBooleanArray f824J;
        private boolean x;
        private boolean y;
        private boolean z;

        public e() {
            this.I = new SparseArray();
            this.f824J = new SparseBooleanArray();
            c();
        }

        public e(Context r1) {
            super(r1);
            this.I = new SparseArray();
            this.f824J = new SparseBooleanArray();
            c();
        }

        private e(Bundle r4) {
            super(r4);
            d r0 = d.O;
            i(r4.getBoolean(d.c(1000), r0.C));
            e(r4.getBoolean(d.c(1001), r0.D));
            f(r4.getBoolean(d.c(1002), r0.E));
            g(r4.getBoolean(d.c(1003), r0.F));
            b(r4.getBoolean(d.c(1004), r0.G));
            c(r4.getBoolean(d.c(1005), r0.H));
            a(r4.getBoolean(d.c(1006), r0.I));
            a(r4.getInt(d.c(1007), r0.B));
            h(r4.getBoolean(d.c(1008), r0.f823J));
            j(r4.getBoolean(d.c(1009), r0.K));
            d(r4.getBoolean(d.c(1010), r0.L));
            this.I = new SparseArray();
            a(r4);
            this.f824J = a(r4.getIntArray(d.c(1014)));
        }

        /* synthetic */ e(Bundle r1, a r2) {
            this(r1);
        }

        private SparseBooleanArray a(int[] r6) {
            if (r6 == null) goto L4;
            SparseBooleanArray r0 = new SparseBooleanArray(r6.length);
            int r1 = r6.length;
            int r2 = 0;
        L6:
            if (r2 >= r1) goto L8;
            r0.append(r6[r2], true);
            r2 = r2 + 1;
            goto L6
        L8:
            return r0;
        L4:
            return new SparseBooleanArray();
        }

        private void a(Bundle r7) {
            int[] r0 = r7.getIntArray(d.c(1011));
            List r1 = n2.a(qo.f, r7.getParcelableArrayList(d.c(1012)), ab.h());
            SparseArray r8 = n2.a(f.f, r7.getSparseParcelableArray(d.c(1013)), new SparseArray());
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.length != r1.size()) goto L13;
            int r2 = 0;
        L9:
            if (r2 >= r0.length) goto L14;
            a(r0[r2], (qo) r1.get(r2), (f) r8.get(r2));
            r2 = r2 + 1;
            goto L9
        L14:
            return;
        }

        static /* synthetic */ boolean a(e r0) {
            return r0.D;
        }

        static /* synthetic */ int b(e r0) {
            return r0.E;
        }

        private void c() {
            this.x = true;
            this.y = false;
            this.z = true;
            this.A = true;
            this.B = false;
            this.C = false;
            this.D = false;
            this.E = 0;
            this.F = true;
            this.G = false;
            this.H = true;
        }

        static /* synthetic */ boolean c(e r0) {
            return r0.F;
        }

        static /* synthetic */ boolean d(e r0) {
            return r0.G;
        }

        static /* synthetic */ boolean e(e r0) {
            return r0.H;
        }

        static /* synthetic */ SparseArray f(e r0) {
            return r0.I;
        }

        static /* synthetic */ SparseBooleanArray g(e r0) {
            return r0.f824J;
        }

        static /* synthetic */ boolean h(e r0) {
            return r0.x;
        }

        static /* synthetic */ boolean i(e r0) {
            return r0.y;
        }

        static /* synthetic */ boolean j(e r0) {
            return r0.z;
        }

        static /* synthetic */ boolean k(e r0) {
            return r0.A;
        }

        static /* synthetic */ boolean l(e r0) {
            return r0.B;
        }

        static /* synthetic */ boolean m(e r0) {
            return r0.C;
        }

        public e a(int r1) {
            this.E = r1;
            return this;
        }

        public final e a(int r3, qo r4, f r5) {
            Map r0 = (Map) this.I.get(r3);
            if (r0 != null) goto L6;
            r0 = new HashMap();
            this.I.put(r3, r0);
        L6:
            if (r0.containsKey(r4) == true) goto L8;
        L10:
            r0.put(r4, r5);
            return this;
        L8:
            if (yp.a(r0.get(r4), r5) == false) goto L10;
            return this;
        }

        public e a(boolean r1) {
            this.D = r1;
            return this;
        }

        @Override // com.applovin.impl.vo.a
        public /* bridge */ /* synthetic */ vo.a a(int r1, int r2, boolean r3) {
            return b(r1, r2, r3);
        }

        @Override // com.applovin.impl.vo.a
        public /* bridge */ /* synthetic */ vo.a a(Context r1) {
            return c(r1);
        }

        @Override // com.applovin.impl.vo.a
        public /* bridge */ /* synthetic */ vo.a a(Context r1, boolean r2) {
            return b(r1, r2);
        }

        @Override // com.applovin.impl.vo.a
        public /* bridge */ /* synthetic */ vo a() {
            return b();
        }

        public d b() {
            return new d(this, null);
        }

        public e b(int r1, int r2, boolean r3) {
            super.a(r1, r2, r3);
            return this;
        }

        public e b(Context r1, boolean r2) {
            super.a(r1, r2);
            return this;
        }

        public e b(boolean r1) {
            this.B = r1;
            return this;
        }

        public e c(Context r1) {
            super.a(r1);
            return this;
        }

        public e c(boolean r1) {
            this.C = r1;
            return this;
        }

        public e d(boolean r1) {
            this.H = r1;
            return this;
        }

        public e e(boolean r1) {
            this.y = r1;
            return this;
        }

        public e f(boolean r1) {
            this.z = r1;
            return this;
        }

        public e g(boolean r1) {
            this.A = r1;
            return this;
        }

        public e h(boolean r1) {
            this.F = r1;
            return this;
        }

        public e i(boolean r1) {
            this.x = r1;
            return this;
        }

        public e j(boolean r1) {
            this.G = r1;
            return this;
        }
    }

    public static final class f implements m2 {
        public static final m2.a f = null;
        public final int a;
        public final int[] b;
        public final int c;
        public final int d;

        static {
            f = new gz();
        }

        public f(int r1, int[] r2, int r3) {
            this.a = r1;
            int[] r4 = Arrays.copyOf(r2, r2.length);
            this.b = r4;
            this.c = r2.length;
            this.d = r3;
            Arrays.sort(r4);
        }

        private static /* synthetic */ f a(Bundle r6) {
            boolean r0 = false;
            int r1 = r6.getInt(a(0), -1);
            int[] r4 = r6.getIntArray(a(1));
            int r7 = r6.getInt(a(2), -1);
            if (r1 < 0) goto L6;
            if (r7 < 0) goto L6;
            r0 = true;
        L6:
            a1.a(r0);
            a1.a(r4);
            return new f(r1, r4, r7);
        }

        private static String a(int r1) {
            return Integer.toString(r1, 36);
        }

        public static /* synthetic */ f b(Bundle r0) {
            return a(r0);
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L19:
            return false;
        L8:
            if (f.class != r5.getClass()) goto L19;
            f r6 = (f) r5;
            if (this.a == r6.a) goto L13;
        L17:
            return false;
        L13:
            if (Arrays.equals(this.b, r6.b) == false) goto L17;
            if (this.d != r6.d) goto L17;
            return true;
        }

        public int hashCode() {
            return (((this.a * 31) + Arrays.hashCode(this.b)) * 31) + this.d;
        }
    }

    protected static final class g implements Comparable {
        public final boolean a;
        private final boolean b;
        private final boolean c;
        private final boolean d;
        private final int f;
        private final int g;
        private final int h;
        private final int i;
        private final boolean j;

        public g(d9 r7, d r8, int r9, String r10) {
            boolean r0 = false;
            this.b = k6.a(r9, false);
            int r11 = r7.d & (~r8.B);
            if ((r11 & 1) == 0) goto L5;
            boolean r1 = true;
        L6:
            this.c = r1;
            if ((r11 & 2) == 0) goto L9;
            boolean r12 = true;
        L10:
            this.d = r12;
            int r13 = Integer.MAX_VALUE;
            if (r8.s.isEmpty() == false) goto L13;
            ab r2 = ab.a("");
        L14:
            int r3 = 0;
        L16:
            if (r3 >= r2.size()) goto L21;
            int r4 = k6.a(r7, (String) r2.get(r3), r8.u);
            if (r4 > 0) goto L19;
            r3 = r3 + 1;
            goto L16
        L19:
            r13 = r3;
        L22:
            this.f = r13;
            this.g = r4;
            int r14 = Integer.bitCount(r7.f & r8.t);
            this.h = r14;
            if ((r7.f & 1088) == 0) goto L25;
            boolean r5 = true;
        L26:
            this.j = r5;
            if (k6.a(r10) != null) goto L29;
            boolean r6 = true;
        L30:
            int r15 = k6.a(r7, r10, r6);
            this.i = r15;
            if (r4 <= 0) goto L33;
        L40:
            r0 = true;
        L41:
            this.a = r0;
            return;
        L33:
            if (r8.s.isEmpty() == false) goto L36;
            if (r14 > 0) goto L40;
        L36:
            if (this.c == true) goto L40;
            if (this.d == false) goto L41;
            if (r15 <= 0) goto L41;
        L29:
            r6 = false;
            goto L30
        L25:
            r5 = false;
            goto L26
        L21:
            r4 = 0;
            goto L22
        L13:
            r2 = r8.s;
            goto L14
        L9:
            r12 = false;
            goto L10
        L5:
            r1 = false;
            goto L6
        }

        public int a(g r5) {
            w3 r0 = w3.e().a(this.b, r5.b).a(Integer.valueOf(this.f), Integer.valueOf(r5.f), tg.a().c()).a(this.g, r5.g).a(this.h, r5.h).a(this.c, r5.c);
            Boolean r1 = Boolean.valueOf(this.d);
            Boolean r2 = Boolean.valueOf(r5.d);
            if (this.g != 0) goto L5;
            tg r3 = tg.a();
        L6:
            w3 r4 = r0.a(r1, r2, r3).a(this.i, r5.i);
            if (this.h != 0) goto L10;
            r4 = r4.b(this.j, r5.j);
        L10:
            return r4.d();
        L5:
            r3 = tg.a().c();
            goto L6
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object r1) {
            return a((g) r1);
        }
    }

    protected static final class h implements Comparable {
        public final boolean a;
        private final d b;
        private final boolean c;
        private final boolean d;
        private final int f;
        private final int g;
        private final int h;

        public h(d9 r7, d r8, int r9, boolean r10) {
            this.b = r8;
            boolean r1 = true;
            int r2 = 0;
            if (r10 == false) goto L21;
            int r4 = r7.r;
            if (r4 != (-1)) goto L7;
        L8:
            int r5 = r7.s;
            if (r5 != (-1)) goto L11;
        L12:
            float r6 = r7.t;
            if (r6 != (-1.0f)) goto L15;
        L16:
            int r11 = r7.i;
            if (r11 != (-1)) goto L19;
        L20:
            boolean r12 = true;
        L22:
            this.a = r12;
            if (r10 == false) goto L41;
            int r13 = r7.r;
            if (r13 != (-1)) goto L27;
        L28:
            int r14 = r7.s;
            if (r14 != (-1)) goto L31;
        L32:
            float r15 = r7.t;
            if (r15 != (-1.0f)) goto L35;
        L36:
            int r16 = r7.i;
            if (r16 != (-1)) goto L39;
        L42:
            this.c = r1;
            this.d = k6.a(r9, false);
            this.f = r7.i;
            this.g = r7.b();
            int r17 = Integer.MAX_VALUE;
        L44:
            if (r2 >= r8.m.size()) goto L51;
            String r18 = r7.m;
            if (r18 == null) goto L50;
            if (r18.equals(r8.m.get(r2)) == false) goto L50;
            r17 = r2;
        L50:
            r2 = r2 + 1;
        L51:
            this.h = r17;
            return;
        L39:
            if (r16 < r8.i) goto L41;
        L35:
            if (r15 < r8.h) goto L41;
        L31:
            if (r14 < r8.g) goto L41;
        L27:
            if (r13 >= r8.f) goto L28;
        L41:
            r1 = false;
            goto L42
        L19:
            if (r11 > r8.d) goto L21;
        L15:
            if (r6 > r8.c) goto L21;
        L11:
            if (r5 > r8.b) goto L21;
        L7:
            if (r4 <= r8.a) goto L8;
        L21:
            r12 = false;
            goto L22
        }

        public int a(h r6) {
            if (this.a == true) goto L5;
        L7:
            tg r0 = k6.c().c();
        L8:
            w3 r1 = w3.e().a(this.d, r6.d).a(this.a, r6.a).a(this.c, r6.c).a(Integer.valueOf(this.h), Integer.valueOf(r6.h), tg.a().c());
            Integer r2 = Integer.valueOf(this.f);
            Integer r3 = Integer.valueOf(r6.f);
            if (this.b.v == false) goto L11;
            tg r4 = k6.c().c();
        L13:
            return r1.a(r2, r3, r4).a(Integer.valueOf(this.g), Integer.valueOf(r6.g), r0).a(Integer.valueOf(this.f), Integer.valueOf(r6.f), r0).d();
        L11:
            r4 = k6.d();
            goto L13
        L5:
            if (this.d == false) goto L7;
            r0 = k6.c();
            goto L8
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object r1) {
            return a((h) r1);
        }
    }

    static {
        f = new int[0];
        g = tg.a(new dz());
        h = tg.a(new ez());
    }

    public k6(Context r2) {
        this(r2, new i0.b());
    }

    public k6(Context r1, f8.b r2) {
        this(d.a(r1), r2);
    }

    public k6(d r1, f8.b r2) {
        this.d = r2;
        this.e = new AtomicReference(r1);
    }

    protected static int a(d9 r1, String r2, boolean r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
    L8:
        String r4 = a(r2);
        String r5 = a(r1.c);
        if (r5 == null) goto L24;
        if (r4 == null) goto L24;
        if (r5.startsWith(r4) == false) goto L15;
        return 3;
    L15:
        if (r4.startsWith(r5) == false) goto L18;
        return 3;
    L18:
        if (yp.b(r5, "-")[0].equals(yp.b(r4, "-")[0]) == false) goto L21;
        return 2;
    L21:
        return 0;
    L24:
        if (r3 == false) goto L28;
        if (r5 != null) goto L29;
        return 1;
    L29:
        return 0;
    L28:
        return 0;
    L5:
        if (r2.equals(r1.c) == false) goto L8;
        return 4;
    }

    private static /* synthetic */ int a(Integer r2, Integer r3) {
        if (r2.intValue() != (-1)) goto L8;
        if (r3.intValue() != (-1)) goto L12;
        return 0;
    L12:
        return -1;
    L8:
        if (r3.intValue() != (-1)) goto L11;
        return 1;
    L11:
        return r2.intValue() - r3.intValue();
    }

    private static Point a(boolean r3, int r4, int r5, int r6, int r7) {
        if (r3 == false) goto L12;
        boolean r8 = true;
        if (r6 <= r7) goto L6;
        boolean r1 = true;
    L7:
        if (r4 > r5) goto L10;
        r8 = false;
    L10:
        if (r1 == r8) goto L12;
    L13:
        int r9 = r6 * r4;
        int r0 = r7 * r5;
        if (r9 < r0) goto L18;
        return new Point(r5, yp.a(r0, r6));
    L18:
        return new Point(yp.a(r9, r7), r4);
    L6:
        r1 = false;
    L12:
        r5 = r4;
        r4 = r5;
        goto L13
    }

    private static f8.a a(qo r20, int[][] r21, int r22, d r23) {
        d r1 = r23;
        if (r1.E == false) goto L5;
        int r2 = 24;
    L7:
        if (r1.D == true) goto L9;
    L11:
        boolean r18 = false;
    L12:
        int r15 = 0;
    L14:
        if (r15 >= r20.a) goto L20;
        po r14 = r20.a(r15);
        boolean r5 = r18;
        int r6 = r2;
        int r19 = r15;
        int[] r0 = a(r14, r21[r15], r5, r6, r1.a, r1.b, r1.c, r1.d, r1.f, r1.g, r1.h, r1.i, r1.j, r1.k, r1.l);
        if (r0.length > 0) goto L18;
        r15 = r19 + 1;
        r1 = r23;
        goto L14
    L18:
        return new f8.a(r14, r0);
    L20:
        return null;
    L9:
        if ((r22 & r2) == 0) goto L11;
        r18 = true;
        goto L12
    L5:
        r2 = 16;
        goto L7
    }

    private static f8.a a(qo r16, int[][] r17, d r18) {
        int r4 = -1;
        po r6 = null;
        h r7 = null;
        int r5 = 0;
    L4:
        if (r5 >= r16.a) goto L24;
        po r8 = r16.a(r5);
        List r9 = a(r8, r18.j, r18.k, r18.l);
        int[] r10 = r17[r5];
        int r11 = 0;
    L7:
        if (r11 >= r8.a) goto L23;
        d9 r12 = r8.a(r11);
        if ((r12.f & 16384) != 0) goto L22;
        if (a(r10[r11], r18.f823J) == false) goto L22;
        h r13 = new h(r12, r18, r10[r11], r9.contains(Integer.valueOf(r11)));
        if (r13.a == false) goto L16;
    L18:
        if (r7 != null) goto L20;
    L21:
        r6 = r8;
        r4 = r11;
        r7 = r13;
        goto L22
    L20:
        if (r13.a(r7) <= 0) goto L22;
    L16:
        if (r18.C == true) goto L18;
    L22:
        r11 = r11 + 1;
        goto L7
    L23:
        r5 = r5 + 1;
        goto L4
    L24:
        if (r6 != null) goto L27;
        return null;
    L27:
        return new f8.a(r6, new int[]{r4});
    }

    protected static String a(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L6:
        return null;
    L5:
        if (TextUtils.equals(r1, "und") == true) goto L6;
        return r1;
    }

    private static List a(po r10, int r11, int r12, boolean r13) {
        ArrayList r0 = new ArrayList(r10.a);
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r2 >= r10.a) goto L7;
        r0.add(Integer.valueOf(r2));
        r2 = r2 + 1;
        goto L4
    L7:
        if (r11 == Integer.MAX_VALUE) goto L32;
        if (r12 == Integer.MAX_VALUE) goto L32;
        int r3 = Integer.MAX_VALUE;
    L12:
        if (r1 >= r10.a) goto L24;
        d9 r4 = r10.a(r1);
        int r5 = r4.r;
        if (r5 <= 0) goto L23;
        int r6 = r4.s;
        if (r6 <= 0) goto L23;
        Point r7 = a(r13, r11, r12, r5, r6);
        int r8 = r4.r;
        int r9 = r4.s;
        int r14 = r8 * r9;
        if (r8 < ((int) (r7.x * 0.98f))) goto L23;
        if (r9 < ((int) (r7.y * 0.98f))) goto L23;
        if (r14 >= r3) goto L23;
        r3 = r14;
    L23:
        r1 = r1 + 1;
        goto L12
    L24:
        if (r3 == Integer.MAX_VALUE) goto L32;
        int r15 = r0.size() - 1;
    L26:
        if (r15 < 0) goto L32;
        int r16 = r10.a(((Integer) r0.get(r15)).intValue()).b();
        if (r16 == (-1)) goto L30;
        if (r16 > r3) goto L30;
    L31:
        r15 = r15 - 1;
    L30:
        r0.remove(r15);
    L32:
        return r0;
    }

    private static void a(oc.a r10, int[][][] r11, ni[] r12, f8[] r13) {
        boolean r0 = false;
        int r2 = 0;
        int r3 = -1;
        int r4 = -1;
    L4:
        if (r2 >= r10.a()) goto L20;
        int r5 = r10.a(r2);
        f8 r7 = r13[r2];
        if (r5 != 1) goto L8;
    L9:
        if (r7 == null) goto L19;
        if (a(r11[r2], r10.b(r2), r7) == false) goto L19;
        if (r5 != 1) goto L16;
        if (r4 != (-1)) goto L17;
        r4 = r2;
    L17:
        boolean r14 = false;
    L21:
        if (r4 == (-1)) goto L25;
        if (r3 == (-1)) goto L25;
        r0 = true;
    L25:
        if ((r14 & r0) == false) goto L36;
        ni r15 = new ni(true);
        r12[r4] = r15;
        r12[r3] = r15;
        return;
    L36:
        return;
    L16:
        if (r3 != (-1)) goto L17;
        r3 = r2;
    L19:
        r2 = r2 + 1;
        goto L4
    L8:
        if (r5 != 2) goto L19;
    L20:
        r14 = true;
        goto L21
    }

    private static void a(po r16, int[] r17, int r18, String r19, int r20, int r21, int r22, int r23, int r24, int r25, int r26, int r27, List r28) {
        int r1 = r28.size() - 1;
    L3:
        if (r1 < 0) goto L8;
        int r2 = ((Integer) r28.get(r1)).intValue();
        if (a(r16.a(r2), r19, r17[r2], r18, r20, r21, r22, r23, r24, r25, r26, r27) == true) goto L7;
        r28.remove(r1);
    L7:
        r1 = r1 - 1;
        goto L3
    }

    protected static boolean a(int r1, boolean r2) {
        int r3 = a00.d(r1);
        if (r3 == 4) goto L9;
        if (r2 == true) goto L6;
    L8:
        return false;
    L6:
        if (r3 != 3) goto L8;
    L9:
        return true;
    }

    private static boolean a(d9 r2, int r3, d9 r4, int r5, boolean r6, boolean r7, boolean r8) {
        if (a(r3, false) == false) goto L24;
        int r9 = r2.i;
        if (r9 == (-1)) goto L25;
        if (r9 > r5) goto L26;
        if (r8 == true) goto L12;
        int r10 = r2.z;
        if (r10 != (-1)) goto L11;
        return false;
    L11:
        if (r10 == r4.z) goto L12;
        return false;
    L12:
        if (r6 == true) goto L17;
        String r11 = r2.m;
        if (r11 != null) goto L16;
        return false;
    L16:
        if (TextUtils.equals(r11, r4.m) == true) goto L17;
        return false;
    L17:
        if (r7 == true) goto L22;
        int r12 = r2.A;
        if (r12 != (-1)) goto L21;
        return false;
    L21:
        if (r12 == r4.A) goto L22;
        return false;
    L22:
        return true;
    L26:
        return false;
    L25:
        return false;
    L24:
        return false;
    }

    private static boolean a(d9 r2, String r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, int r13) {
        if ((r2.f & 16384) == 0) goto L6;
        return false;
    L6:
        if (a(r4, false) == true) goto L8;
        return false;
    L8:
        if ((r4 & r5) == 0) goto L33;
        if (r3 != null) goto L11;
    L12:
        int r14 = r2.r;
        if (r14 == (-1)) goto L16;
        if (r10 > r14) goto L35;
        if (r14 <= r6) goto L16;
        return false;
    L35:
        return false;
    L16:
        int r15 = r2.s;
        if (r15 == (-1)) goto L20;
        if (r11 > r15) goto L37;
        if (r15 <= r7) goto L20;
        return false;
    L37:
        return false;
    L20:
        float r16 = r2.t;
        if (r16 != (-1.0f)) goto L23;
    L26:
        int r17 = r2.i;
        if (r17 == (-1)) goto L41;
        if (r13 > r17) goto L42;
        if (r17 > r9) goto L43;
        return true;
    L43:
        return false;
    L42:
        return false;
    L41:
        return false;
    L23:
        if (r12 <= r16) goto L25;
        return false;
    L25:
        if (r16 <= r8) goto L26;
        return false;
    L11:
        if (yp.a(r2.m, r3) == true) goto L12;
        return false;
    L33:
        return false;
    }

    private static boolean a(int[][] r4, qo r5, f8 r6) {
        if (r6 != null) goto L5;
        return false;
    L5:
        int r7 = r5.a(r6.a());
        int r1 = 0;
    L7:
        if (r1 >= r6.b()) goto L12;
        if (a00.c(r4[r7][r6.b(r1)]) != 32) goto L10;
        r1 = r1 + 1;
        goto L7
    L10:
        return false;
    L12:
        return true;
    }

    private static int[] a(po r13, int[] r14, int r15, int r16, boolean r17, boolean r18, boolean r19) {
        d9 r9 = r13.a(r15);
        int[] r10 = new int[r13.a];
        int r11 = 0;
        int r12 = 0;
    L4:
        if (r11 >= r13.a) goto L11;
        if (r11 != r15) goto L7;
    L8:
        r10[r12] = r11;
        r12 = r12 + 1;
    L9:
        r11 = r11 + 1;
        goto L4
    L7:
        if (a(r13.a(r11), r14[r11], r9, r16, r17, r18, r19) == false) goto L9;
    L11:
        return Arrays.copyOf(r10, r12);
    }

    private static int[] a(po r20, int[] r21, boolean r22, int r23, int r24, int r25, int r26, int r27, int r28, int r29, int r30, int r31, int r32, int r33, boolean r34) {
        if (r20.a < 2) goto L5;
        List r15 = a(r20, r32, r33, r34);
        if (r15.size() >= 2) goto L11;
        return f;
    L11:
        if (r22 == true) goto L24;
        HashSet r12 = new HashSet();
        String r16 = null;
        int r10 = 0;
        int r11 = 0;
    L14:
        if (r11 >= r15.size()) goto L23;
        String r9 = r20.a(((Integer) r15.get(r11)).intValue()).m;
        if (r12.add(r9) == false) goto L20;
        int r14 = r10;
        int r18 = r11;
        HashSet r19 = r12;
        int r0 = b(r20, r21, r23, r9, r24, r25, r26, r27, r28, r29, r30, r31, r15);
        if (r0 <= r14) goto L21;
        r10 = r0;
        r16 = r9;
    L22:
        r11 = r18 + 1;
        r12 = r19;
    L21:
        r10 = r14;
        goto L22
    L20:
        r14 = r10;
        r18 = r11;
        r19 = r12;
        goto L21
    L23:
        String r3 = r16;
    L25:
        a(r20, r21, r23, r3, r24, r25, r26, r27, r28, r29, r30, r31, r15);
        if (r15.size() >= 2) goto L29;
        return f;
    L29:
        return pb.a(r15);
    L24:
        r3 = null;
        goto L25
    L5:
        return f;
    }

    private static int b(po r17, int[] r18, int r19, String r20, int r21, int r22, int r23, int r24, int r25, int r26, int r27, int r28, List r29) {
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r0 >= r29.size()) goto L9;
        int r3 = ((Integer) r29.get(r0)).intValue();
        if (a(r17.a(r3), r20, r18[r3], r19, r21, r22, r23, r24, r25, r26, r27, r28) == false) goto L8;
        r1 = r1 + 1;
    L8:
        r0 = r0 + 1;
        goto L4
    L9:
        return r1;
    }

    private static /* synthetic */ int b(Integer r0, Integer r1) {
        return 0;
    }

    public static /* synthetic */ int c(Integer r0, Integer r1) {
        return a(r0, r1);
    }

    static /* synthetic */ tg c() {
        return g;
    }

    public static /* synthetic */ int d(Integer r0, Integer r1) {
        return b(r0, r1);
    }

    static /* synthetic */ tg d() {
        return h;
    }

    @Override // com.applovin.impl.oc
    protected final Pair a(oc.a r9, int[][][] r10, int[] r11, wd.a r12, go r13) {
        d r0 = (d) this.e.get();
        int r1 = r9.a();
        f8.a[] r14 = a(r9, r10, r11, r0);
        int r2 = 0;
        int r3 = 0;
    L3:
        f8.a r4 = null;
        if (r3 >= r1) goto L19;
        int r5 = r9.a(r3);
        if (r0.d(r3) == false) goto L8;
    L17:
        r14[r3] = null;
    L18:
        r3 = r3 + 1;
        goto L3
    L8:
        if (r0.x.contains(Integer.valueOf(r5)) == true) goto L17;
        qo r6 = r9.b(r3);
        if (r0.b(r3, r6) == false) goto L18;
        f r7 = r0.a(r3, r6);
        if (r7 == null) goto L16;
        r4 = new f8.a(r6.a(r7.a), r7.b, r7.d);
    L16:
        r14[r3] = r4;
        goto L18
    L19:
        f8[] r15 = this.d.a(r14, a(), r12, r13);
        ni[] r16 = new ni[r1];
    L20:
        if (r2 >= r1) goto L34;
        int r17 = r9.a(r2);
        if (r0.d(r2) == false) goto L24;
    L31:
        ni r18 = null;
    L32:
        r16[r2] = r18;
        r2 = r2 + 1;
        goto L20
    L24:
        if (r0.x.contains(Integer.valueOf(r17)) == true) goto L31;
        if (r9.a(r2) != (-2)) goto L29;
    L30:
        r18 = ni.b;
        goto L32
    L29:
        if (r15[r2] == null) goto L31;
    L34:
        if (r0.K == false) goto L37;
        a(r9, r10, r16, r15);
    L37:
        return Pair.create(r16, r15);
    }

    protected Pair a(qo r17, int[][] r18, int r19, d r20, boolean r21) {
        f8.a r3 = null;
        b r15 = null;
        int r5 = 0;
        int r6 = -1;
        int r14 = -1;
    L4:
        if (r5 >= r17.a) goto L21;
        po r7 = r17.a(r5);
        int[] r8 = r18[r5];
        int r9 = 0;
    L7:
        if (r9 >= r7.a) goto L20;
        if (a(r8[r9], r20.f823J) == false) goto L19;
        b r11 = new b(r7.a(r9), r20, r8[r9]);
        if (r11.a == false) goto L13;
    L15:
        if (r15 != null) goto L17;
    L18:
        r6 = r5;
        r14 = r9;
        r15 = r11;
        goto L19
    L17:
        if (r11.a(r15) <= 0) goto L19;
    L13:
        if (r20.F == true) goto L15;
    L19:
        r9 = r9 + 1;
        goto L7
    L20:
        r5 = r5 + 1;
        goto L4
    L21:
        if (r6 != (-1)) goto L23;
        return null;
    L23:
        po r0 = r17.a(r6);
        if (r20.w == false) goto L26;
    L31:
        if (r3 != null) goto L34;
        r3 = new f8.a(r0, new int[]{r14});
    L34:
        return Pair.create(r3, (b) a1.a(r15));
    L26:
        if (r20.v == true) goto L31;
        if (r21 == false) goto L31;
        int[] r1 = a(r0, r18[r6], r14, r20.q, r20.G, r20.H, r20.I);
        if (r1.length <= 1) goto L31;
        r3 = new f8.a(r0, r1);
        goto L31
    }

    protected Pair a(qo r16, int[][] r17, d r18, String r19) {
        int r4 = -1;
        po r6 = null;
        g r7 = null;
        int r5 = 0;
    L4:
        if (r5 >= r16.a) goto L19;
        po r8 = r16.a(r5);
        int[] r9 = r17[r5];
        int r10 = 0;
    L7:
        if (r10 >= r8.a) goto L18;
        if (a(r9[r10], r18.f823J) == false) goto L17;
        g r12 = new g(r8.a(r10), r18, r9[r10], r19);
        if (r12.a == false) goto L17;
        if (r7 != null) goto L14;
    L15:
        r6 = r8;
        r4 = r10;
        r7 = r12;
        goto L17
    L14:
        if (r12.a(r7) > 0) goto L15;
    L17:
        r10 = r10 + 1;
        goto L7
    L18:
        r5 = r5 + 1;
        goto L4
    L19:
        if (r6 != null) goto L22;
        return null;
    L22:
        return Pair.create(new f8.a(r6, new int[]{r4}), (g) a1.a(r7));
    }

    protected f8.a a(int r12, qo r13, int[][] r14, d r15) {
        po r2 = null;
        c r4 = null;
        int r1 = 0;
        int r3 = 0;
    L4:
        if (r1 >= r13.a) goto L17;
        po r5 = r13.a(r1);
        int[] r6 = r14[r1];
        int r7 = 0;
    L7:
        if (r7 >= r5.a) goto L16;
        if (a(r6[r7], r15.f823J) == false) goto L15;
        c r9 = new c(r5.a(r7), r6[r7]);
        if (r4 != null) goto L13;
    L14:
        r2 = r5;
        r3 = r7;
        r4 = r9;
        goto L15
    L13:
        if (r9.a(r4) > 0) goto L14;
    L15:
        r7 = r7 + 1;
        goto L7
    L16:
        r1 = r1 + 1;
        goto L4
    L17:
        if (r2 != null) goto L20;
        return null;
    L20:
        return new f8.a(r2, new int[]{r3});
    }

    protected f8.a[] a(oc.a r22, int[][][] r23, int[] r24, d r25) {
        int r9 = r22.a();
        f8.a[] r10 = new f8.a[r9];
        int r11 = 0;
        boolean r0 = false;
        int r12 = 0;
        int r13 = 0;
    L3:
        int r15 = 1;
        if (r12 >= r9) goto L18;
        if (2 != r22.a(r12)) goto L17;
        if (r0 == true) goto L13;
        f8.a r1 = b(r22.b(r12), r23[r12], r24[r12], r25, true);
        r10[r12] = r1;
        if (r1 == null) goto L11;
        r0 = true;
        goto L13
    L11:
        r0 = false;
    L13:
        if (r22.b(r12).a > 0) goto L16;
        r15 = 0;
    L16:
        r13 = r13 | r15;
    L17:
        r12 = r12 + 1;
        goto L3
    L18:
        String r3 = null;
        b r4 = null;
        int r2 = -1;
        int r5 = 0;
    L19:
        if (r5 >= r9) goto L39;
        if (r15 == r22.a(r5)) goto L23;
        int r14 = r2;
        String r20 = r3;
        b r16 = r4;
        int r19 = r5;
    L37:
        r2 = r14;
        r4 = r16;
        r3 = r20;
    L38:
        r5 = r19 + 1;
        r15 = 1;
        goto L19
    L23:
        if (r25.L == true) goto L27;
        if (r13 == 0) goto L27;
        boolean r17 = false;
    L28:
        r14 = r2;
        r20 = r3;
        r16 = r4;
        r19 = r5;
        Pair r6 = a(r22.b(r5), r23[r5], r24[r5], r25, r17);
        if (r6 == null) goto L37;
        if (r16 != null) goto L32;
    L33:
        if (r14 == (-1)) goto L35;
        r10[r14] = null;
    L35:
        f8.a r7 = (f8.a) r6.first;
        r10[r19] = r7;
        r3 = r7.a.a(r7.b[0]).c;
        r4 = (b) r6.second;
        r2 = r19;
        goto L38
    L32:
        if (((b) r6.second).a(r16) <= 0) goto L37;
    L27:
        r17 = true;
        goto L28
    L39:
        String r21 = r3;
        g r8 = null;
        int r18 = -1;
    L40:
        if (r11 >= r9) goto L59;
        int r26 = r22.a(r11);
        if (r26 != 1) goto L44;
        String r110 = r21;
    L58:
        r11 = r11 + 1;
        r21 = r110;
        goto L40
    L44:
        if (r26 != 2) goto L46;
    L56:
        r110 = r21;
        goto L58
    L46:
        if (r26 == 3) goto L48;
        r10[r11] = a(r26, r22.b(r11), r23[r11], r25);
        goto L56
    L48:
        r110 = r21;
        Pair r27 = a(r22.b(r11), r23[r11], r25, r110);
        if (r27 == null) goto L58;
        if (r8 != null) goto L52;
    L53:
        if (r18 == (-1)) goto L55;
        r10[r18] = null;
    L55:
        r10[r11] = (f8.a) r27.first;
        r8 = (g) r27.second;
        r18 = r11;
        goto L58
    L52:
        if (((g) r27.second).a(r8) <= 0) goto L58;
    L59:
        return r10;
    }

    protected f8.a b(qo r2, int[][] r3, int r4, d r5, boolean r6) {
        if (r5.w == false) goto L5;
    L8:
        f8.a r7 = null;
    L9:
        if (r7 == null) goto L11;
        return r7;
    L11:
        return a(r2, r3, r5);
    L5:
        if (r5.v == true) goto L8;
        if (r6 == false) goto L8;
        r7 = a(r2, r3, r4, r5);
        goto L9
    }

    @Override // com.applovin.impl.wo
    public boolean b() {
        return true;
    }
}
