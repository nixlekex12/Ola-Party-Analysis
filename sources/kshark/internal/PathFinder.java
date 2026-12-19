package kshark.internal;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kshark.HeapObject;
import kshark.LeakTraceReference;
import kshark.OnAnalysisProgressListener;
import kshark.PrimitiveType;
import kshark.ReferencePattern;
import kshark.c0;
import kshark.p;
import kshark.q;
import kshark.y;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class PathFinder {

    @NotNull
    private final kshark.i a;

    @NotNull
    private final OnAnalysisProgressListener b;

    @NotNull
    private final Map<String, Map<String, y>> c;

    @NotNull
    private final Map<String, Map<String, y>> d;

    @NotNull
    private final Map<String, y> e;

    @NotNull
    private final Map<String, y> f;
    private final int g;

    @NotNull
    private Map<Long, Short> h;

    @Metadata
    private static final class a {
        private final long a;
        private final long b;

        @NotNull
        private final String c;

        public a(long r2, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "fieldName");
            this.a = r2;
            this.b = r4;
            this.c = r6;
        }

        public final long a() {
            return this.a;
        }

        @NotNull
        public final String b() {
            return this.c;
        }

        public final long c() {
            return this.b;
        }
    }

    @Metadata
    public static final class b {

        @NotNull
        private final List<l> a;

        @Nullable
        private final kshark.internal.e b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull List<? extends l> r2, @Nullable kshark.internal.e r3) {
            Intrinsics.checkNotNullParameter(r2, "pathsToLeakingObjects");
            this.a = r2;
            this.b = r3;
        }

        @Nullable
        public final kshark.internal.e a() {
            return this.b;
        }

        @NotNull
        public final List<l> b() {
            return this.a;
        }
    }

    @Metadata
    private static final class c {

        @NotNull
        private final kshark.internal.hppc.e a;
        private final int b;
        private final boolean c;
        private final long d;

        @NotNull
        private final Deque<l> e;

        @NotNull
        private final Deque<l> f;

        @NotNull
        private final kshark.internal.hppc.e g;

        @NotNull
        private final kshark.internal.hppc.e h;

        @NotNull
        private final d i;
        private boolean j;

        public c(@NotNull kshark.internal.hppc.e r2, int r3, boolean r4, long r5, int r7) {
            Intrinsics.checkNotNullParameter(r2, "leakingObjectIds");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = new ArrayDeque();
            this.f = new ArrayDeque();
            this.g = new kshark.internal.hppc.e(0, 1, null);
            this.h = new kshark.internal.hppc.e(0, 1, null);
            if (r4 == false) goto L5;
            d r6 = new d.a(r7);
        L6:
            this.i = r6;
            return;
        L5:
            r6 = new d.b(r7);
            goto L6
        }

        public final boolean a() {
            return this.c;
        }

        public final long b() {
            return this.d;
        }

        @NotNull
        public final kshark.internal.hppc.e c() {
            return this.a;
        }

        public final boolean d() {
            if ((!this.e.isEmpty()) == false) goto L5;
            return true;
        L5:
            if ((!this.f.isEmpty()) == true) goto L10;
            return false;
        L10:
            return true;
        }

        public final int e() {
            return this.b;
        }

        @NotNull
        public final Deque<l> f() {
            return this.f;
        }

        @NotNull
        public final kshark.internal.hppc.e g() {
            return this.h;
        }

        @NotNull
        public final Deque<l> h() {
            return this.e;
        }

        @NotNull
        public final kshark.internal.hppc.e i() {
            return this.g;
        }

        @NotNull
        public final d j() {
            return this.i;
        }

        public final boolean k() {
            return this.j;
        }

        public final void l(boolean r1) {
            this.j = r1;
        }
    }

    @Metadata
    public static abstract class d {

        @Metadata
        public static final class a extends d {

            @NotNull
            private final kshark.internal.e a;

            public a(int r2) {
                super(null);
                this.a = new kshark.internal.e(r2);
            }

            @Override // kshark.internal.PathFinder.d
            public boolean a(long r2, long r4) {
                return this.a.c(r2, r4);
            }

            @NotNull
            public final kshark.internal.e b() {
                return this.a;
            }
        }

        @Metadata
        public static final class b extends d {

            @NotNull
            private final kshark.internal.hppc.e a;

            public b(int r2) {
                super(null);
                this.a = new kshark.internal.hppc.e(r2);
            }

            @Override // kshark.internal.PathFinder.d
            public boolean a(long r1, long r3) {
                return !this.a.a(r1);
            }
        }

        private d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker r1) {
            this();
        }

        public abstract boolean a(long r1, long r3);
    }

    @Metadata
    public static final class e<T> implements Comparator {
        public e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d(((a) r1).b(), ((a) r2).b());
        }
    }

    public PathFinder(@NotNull kshark.i r7, @NotNull OnAnalysisProgressListener r8, @NotNull List<? extends y> r9) {
        Intrinsics.checkNotNullParameter(r7, "graph");
        Intrinsics.checkNotNullParameter(r8, "listener");
        Intrinsics.checkNotNullParameter(r9, "referenceMatchers");
        this.a = r7;
        this.b = r8;
        LinkedHashMap r10 = new LinkedHashMap();
        LinkedHashMap r11 = new LinkedHashMap();
        LinkedHashMap r0 = new LinkedHashMap();
        LinkedHashMap r1 = new LinkedHashMap();
        ArrayList r2 = new ArrayList();
        Iterator<T> r12 = r9.iterator();
    L4:
        if (r12.hasNext() == false) goto L16;
        Object r3 = r12.next();
        y r4 = (y) r3;
        if ((r4 instanceof p) == false) goto L8;
    L13:
        boolean r5 = true;
    L14:
        if (r5 == false) goto L4;
        r2.add(r3);
        goto L4
    L8:
        if ((r4 instanceof q) == true) goto L10;
    L12:
        r5 = false;
        goto L14
    L10:
        if (((q) r4).c().invoke(this.a).booleanValue() == false) goto L12;
    L16:
        Iterator r13 = r2.iterator();
    L18:
        if (r13.hasNext() == false) goto L38;
        y r6 = (y) r13.next();
        ReferencePattern r14 = r6.a();
        if ((r14 instanceof ReferencePattern.JavaLocalPattern) == true) goto L21;
        if ((r14 instanceof ReferencePattern.StaticFieldPattern) == true) goto L24;
        if ((r14 instanceof ReferencePattern.InstanceFieldPattern) == true) goto L31;
        if ((r14 instanceof ReferencePattern.NativeGlobalVariablePattern) == false) goto L18;
        r1.put(((ReferencePattern.NativeGlobalVariablePattern) r14).getClassName(), r6);
        goto L18
    L31:
        ReferencePattern.InstanceFieldPattern r15 = (ReferencePattern.InstanceFieldPattern) r14;
        Map r16 = (Map) r10.get(r15.getClassName());
        if (r16 != null) goto L34;
        r16 = new LinkedHashMap();
        r10.put(r15.getClassName(), r16);
    L34:
        String r17 = r15.getFieldName();
    L28:
        r16.put(r17, r6);
        goto L18
    L24:
        ReferencePattern.StaticFieldPattern r18 = (ReferencePattern.StaticFieldPattern) r14;
        r16 = (Map) r11.get(r18.getClassName());
        if (r16 != null) goto L27;
        r16 = new LinkedHashMap();
        r11.put(r18.getClassName(), r16);
    L27:
        r17 = r18.getFieldName();
        goto L28
    L21:
        r0.put(((ReferencePattern.JavaLocalPattern) r14).getThreadName(), r6);
        goto L18
    L38:
        this.c = r10;
        this.d = r11;
        this.e = r0;
        this.f = r1;
        this.g = Segment.SHARE_MINIMUM;
        this.h = new LinkedHashMap();
    }

    public static /* synthetic */ int a(Function1 r0, Pair r1, Pair r2) {
        return n(r0, r1, r2);
    }

    private final List<HeapObject.HeapClass> b(HeapObject.HeapClass r5, long r6) {
        ArrayList r0 = new ArrayList();
    L3:
        if (r5 == null) goto L7;
        if (r5.g() == r6) goto L7;
        r0.add(r5);
        r5 = r5.r();
    L7:
        return r0;
    }

    private final int c(HeapObject.HeapClass r3, kshark.i r4) {
        if (r3 == null) goto L8;
        int r5 = r3.t();
        int r6 = r4.e() + PrimitiveType.INT.getByteSize();
        if (r5 == r6) goto L7;
        return 0;
    L7:
        return r6;
    L8:
        return 0;
    }

    private final void d(c r12, l r13) {
        long r2 = 0;
        if (r13.b() != 0) goto L5;
        return;
    L5:
        boolean r1 = false;
        if (r12.k() == false) goto L8;
    L21:
        boolean r0 = true;
    L23:
        if ((r13 instanceof l.c) == true) goto L26;
        r2 = ((l.a) r13).d().b();
    L26:
        boolean r3 = r12.j().a(r13.b(), r2);
        if (r3 == false) goto L36;
        if (r0 == false) goto L31;
        return;
    L31:
        if (r12.i().d(r13.b()) == false) goto L34;
        return;
    L34:
        if (r12.g().d(r13.b()) == true) goto L36;
        return;
    L36:
        if (r3 == false) goto L50;
        r12.h().add(r13);
        r12.i().a(r13.b());
        Iterator<T> r4 = r12.f().iterator();
    L39:
        if (r4.hasNext() == false) goto L48;
        l r5 = (l) r4.next();
        if (r5.b() != r13.b()) goto L43;
        boolean r6 = true;
    L44:
        if (r6 == false) goto L39;
        r12.f().remove(r5);
        r12.g().h(r13.b());
        return;
    L43:
        r6 = false;
        goto L44
    L48:
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    L50:
        if (r12.c().d(r13.b()) == true) goto L95;
        HeapObject r7 = this.a.j(r13.b());
        if ((r7 instanceof HeapObject.HeapClass) == false) goto L55;
    L91:
        if (r1 == false) goto L95;
        return;
    L55:
        if ((r7 instanceof HeapObject.HeapInstance) == false) goto L84;
        HeapObject.HeapInstance r8 = (HeapObject.HeapInstance) r7;
        if (r8.v() == false) goto L60;
    L58:
        r1 = true;
        goto L91
    L60:
        if (Intrinsics.c(r8.r(), "java.lang.String") == true) goto L58;
        if (r8.p().o() <= r12.e()) goto L58;
        Iterator<HeapObject.HeapClass> r9 = r8.p().l().iterator();
    L67:
        if (r9.hasNext() == false) goto L77;
        HeapObject.HeapClass r10 = r9.next();
        if (r10.g() != r12.b()) goto L71;
    L74:
        boolean r11 = true;
    L75:
        if (r11 == true) goto L67;
        boolean r14 = false;
    L78:
        if (r14 == true) goto L58;
        if (j(r8) == false) goto L91;
    L71:
        if (r10.n() == false) goto L74;
        r11 = false;
        goto L75
    L77:
        r14 = true;
        goto L78
    L84:
        if ((r7 instanceof HeapObject.HeapObjectArray) == false) goto L89;
        if (k.a((HeapObject.HeapObjectArray) r7) == false) goto L91;
    L89:
        if ((r7 instanceof HeapObject.b) == true) goto L58;
        throw new NoWhenBranchMatchedException();
    L95:
        if (r0 == false) goto L97;
        r12.f().add(r13);
        kshark.internal.hppc.e r15 = r12.g();
    L98:
        r15.a(r13.b());
        return;
    L97:
        r12.h().add(r13);
        r15 = r12.i();
        goto L98
    L8:
        if ((r13 instanceof l.b) == true) goto L21;
        if ((r13 instanceof l.c) == false) goto L14;
        if ((((l.c) r13).c() instanceof kshark.e.m) == true) goto L21;
    L14:
        if ((r13 instanceof l.a.b) == false) goto L20;
        l.a.b r16 = (l.a.b) r13;
        if ((r16.d() instanceof l.c) == false) goto L20;
        if ((((l.c) r16.d()).c() instanceof kshark.e.d) == true) goto L21;
    L20:
        r0 = false;
        goto L23
    }

    private final void e(c r21) {
        List<Pair<HeapObject, kshark.e>> r2 = m();
        LinkedHashMap r3 = new LinkedHashMap();
        LinkedHashMap r4 = new LinkedHashMap();
        Iterator<T> r5 = r2.iterator();
    L4:
        if (r5.hasNext() == false) goto L47;
        Pair r6 = (Pair) r5.next();
        HeapObject r7 = (HeapObject) r6.component1();
        kshark.e r8 = (kshark.e) r6.component2();
        if ((r8 instanceof kshark.e.m) == true) goto L7;
        if ((r8 instanceof kshark.e.d) == true) goto L11;
        if ((r8 instanceof kshark.e.C2807e) == false) goto L46;
        if ((r7 instanceof HeapObject.HeapClass) == false) goto L30;
        Map<String, y> r9 = this.f;
        String r10 = ((HeapObject.HeapClass) r7).p();
    L28:
        y r11 = r9.get(r10);
        if ((r11 instanceof p) == true) goto L4;
        if ((r11 instanceof q) == false) goto L43;
        d(r21, new l.c.a(r8.a(), r8, (q) r11));
        goto L4
    L43:
        l r12 = new l.c.b(r8.a(), r8);
    L8:
        d(r21, r12);
        goto L4
    L30:
        if ((r7 instanceof HeapObject.HeapInstance) == false) goto L33;
        r9 = this.f;
        r10 = ((HeapObject.HeapInstance) r7).r();
        goto L28
    L33:
        if ((r7 instanceof HeapObject.HeapObjectArray) == false) goto L36;
        r9 = this.f;
        r10 = ((HeapObject.HeapObjectArray) r7).k();
        goto L28
    L36:
        if ((r7 instanceof HeapObject.b) == false) goto L45;
        r9 = this.f;
        r10 = ((HeapObject.b) r7).j();
        goto L28
    L45:
        throw new NoWhenBranchMatchedException();
    L46:
        r12 = new l.c.b(r8.a(), r8);
        goto L8
    L11:
        Pair r13 = (Pair) r4.get(Integer.valueOf(((kshark.e.d) r8).b()));
        if (r13 == null) goto L13;
        HeapObject.HeapInstance r14 = (HeapObject.HeapInstance) r13.component1();
        kshark.e.m r15 = (kshark.e.m) r13.component2();
        String r16 = (String) r3.get(r14);
        if (r16 != null) goto L17;
        r16 = f(r14, r3);
    L17:
        y r17 = this.e.get(r16);
        if ((r17 instanceof p) == true) goto L4;
        l.c.b r18 = new l.c.b(r15.a(), r8);
        LeakTraceReference.ReferenceType r19 = LeakTraceReference.ReferenceType.LOCAL;
        if ((r17 instanceof q) == false) goto L22;
        r12 = new l.a.C2810a(r8.a(), r18, r19, "", (q) r17, 0, 32, null);
        goto L8
    L22:
        r12 = new l.a.b(r8.a(), r18, r19, "", 0, 16, null);
        goto L8
    L13:
        r12 = new l.c.b(r8.a(), r8);
        goto L8
    L7:
        Integer r20 = Integer.valueOf(((kshark.e.m) r8).b());
        HeapObject.HeapInstance r22 = r7.c();
        Intrinsics.e(r22);
        r4.put(r20, kotlin.o.a(r22, r8));
        r12 = new l.c.b(r8.a(), r8);
        goto L8
    }

    private static final String f(HeapObject.HeapInstance r2, Map r3) {
        kshark.h r0 = r2.m(z.b(Thread.class), "name");
        if (r0 == null) goto L8;
        kshark.j r1 = r0.c();
        if (r1 == null) goto L8;
        String r4 = r1.i();
        if (r4 == null) goto L8;
    L9:
        r3.put(r2, r4);
        return r4;
    L8:
        r4 = "";
        goto L9
    }

    private final b h(c r6) {
        e(r6);
        ArrayList r0 = new ArrayList();
    L4:
        if (r6.d() == false) goto L22;
        l r1 = k(r6);
        if (r6.c().d(r1.b()) == false) goto L12;
        r0.add(r1);
        if (r0.size() != r6.c().j()) goto L12;
        if (r6.a() == false) goto L22;
        this.b.a(OnAnalysisProgressListener.Step.FINDING_DOMINATORS);
    L12:
        HeapObject r2 = this.a.j(r1.b());
        if ((r2 instanceof HeapObject.HeapClass) == true) goto L14;
        if ((r2 instanceof HeapObject.HeapInstance) == true) goto L17;
        if ((r2 instanceof HeapObject.HeapObjectArray) == false) goto L4;
        r(r6, (HeapObject.HeapObjectArray) r2, r1);
        goto L4
    L17:
        q(r6, (HeapObject.HeapInstance) r2, r1);
        goto L4
    L14:
        p(r6, (HeapObject.HeapClass) r2, r1);
    L22:
        if ((r6.j() instanceof d.a) == false) goto L24;
        kshark.internal.e r7 = ((d.a) r6.j()).b();
    L26:
        return new b(r0, r7);
    L24:
        r7 = null;
        goto L26
    }

    private final int i(kshark.i r6, kshark.m.a.AbstractC2811a.C2812a.C2813a r7) {
        int r0 = r7.b();
        if (r0 != 2) goto L6;
        return r6.e();
    L6:
        if (r0 != PrimitiveType.BOOLEAN.getHprofType()) goto L9;
    L7:
        return 1;
    L9:
        if (r0 != PrimitiveType.CHAR.getHprofType()) goto L12;
    L10:
        return 2;
    L12:
        if (r0 != PrimitiveType.FLOAT.getHprofType()) goto L15;
    L13:
        return 4;
    L15:
        if (r0 != PrimitiveType.DOUBLE.getHprofType()) goto L18;
        return 8;
    L18:
        if (r0 == PrimitiveType.BYTE.getHprofType()) goto L7;
        if (r0 == PrimitiveType.SHORT.getHprofType()) goto L10;
        if (r0 == PrimitiveType.INT.getHprofType()) goto L13;
        if (r0 != PrimitiveType.LONG.getHprofType()) goto L30;
        return 8;
    L30:
        throw new IllegalStateException("Unknown type " + r7.b());
    }

    private final boolean j(HeapObject.HeapInstance r8) {
        if (kotlin.text.h.P(r8.r(), "java.util", false, 2, null) == false) goto L5;
        return false;
    L5:
        if (kotlin.text.h.P(r8.r(), "android.util", false, 2, null) == false) goto L7;
        return false;
    L7:
        if (kotlin.text.h.P(r8.r(), "java.lang.String", false, 2, null) == true) goto L22;
        Short r0 = this.h.get(Long.valueOf(r8.q()));
        if (r0 != null) goto L13;
        r0 = (short) 0;
    L13:
        if (r0.shortValue() >= this.g) goto L16;
        this.h.put(Long.valueOf(r8.q()), Short.valueOf((short) (r0.shortValue() + 1)));
    L16:
        if (r0.shortValue() < this.g) goto L21;
        return true;
    L21:
        return false;
    L22:
        return false;
    }

    private final l k(c r4) {
        if (r4.k() == false) goto L5;
    L7:
        r4.l(true);
        l r0 = r4.f().poll();
        r4.g().h(r0.b());
        String r5 = "{\n      visitingLast = t…)\n      removedNode\n    }";
    L8:
        Intrinsics.checkNotNullExpressionValue(r0, r5);
        return r0;
    L5:
        if (r4.h().isEmpty() == true) goto L7;
        r0 = r4.h().poll();
        r4.i().h(r0.b());
        r5 = "{\n      val removedNode …)\n      removedNode\n    }";
        goto L8
    }

    private final List<a> l(HeapObject.HeapInstance r17, List<HeapObject.HeapClass> r18) {
        kshark.i r0 = r17.f();
        ArrayList r1 = new ArrayList();
        Iterator<HeapObject.HeapClass> r2 = r18.iterator();
        f r4 = null;
        int r5 = 0;
    L4:
        if (r2.hasNext() == false) goto L20;
        HeapObject.HeapClass r6 = r2.next();
        Iterator<kshark.m.a.AbstractC2811a.C2812a.C2813a> r7 = r6.v().iterator();
    L7:
        if (r7.hasNext() == false) goto L4;
        kshark.m.a.AbstractC2811a.C2812a.C2813a r8 = r7.next();
        if (r8.b() != 2) goto L10;
        if (r4 != null) goto L14;
        r4 = new f(r17.B(), r0.e());
    L14:
        r4.f(r5);
        long r13 = r4.b();
        if (r13 == 0) goto L17;
        r1.add(new a(r6.g(), r13, r6.s(r8)));
    L17:
        r5 = 0;
        goto L7
    L10:
        r5 = r5 + i(r0, r8);
        goto L7
    L20:
        return r1;
    }

    private final List<Pair<HeapObject, kshark.e>> m() {
        final PathFinder$sortedGcRoots$rootClassName$1 r0 = PathFinder$sortedGcRoots$rootClassName$1.INSTANCE;
        List<kshark.e> r1 = this.a.k();
        ArrayList r2 = new ArrayList();
        Iterator<T> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        Object r4 = r3.next();
        if (this.a.a(((kshark.e) r4).a()) == false) goto L4;
        r2.add(r4);
        goto L4
    L8:
        ArrayList r5 = new ArrayList(r.w(r2, 10));
        Iterator r6 = r2.iterator();
    L10:
        if (r6.hasNext() == false) goto L13;
        kshark.e r7 = (kshark.e) r6.next();
        r5.add(kotlin.o.a(this.a.j(r7.a()), r7));
        goto L10
    L13:
        return r.J0(r5, new j(r0));
    }

    private static final int n(Function1 r3, Pair r4, Pair r5) {
        Intrinsics.checkNotNullParameter(r3, "$rootClassName");
        HeapObject r0 = (HeapObject) r4.component1();
        kshark.e r6 = (kshark.e) r4.component2();
        HeapObject r1 = (HeapObject) r5.component1();
        String r7 = ((kshark.e) r5.component2()).getClass().getName();
        String r8 = r6.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(r8, "root1::class.java.name");
        int r9 = r7.compareTo(r8);
        if (r9 == 0) goto L6;
        return r9;
    L6:
        return ((String) r3.invoke(r0)).compareTo((String) r3.invoke(r1));
    }

    private final kshark.internal.hppc.e o(Set<Long> r5) {
        kshark.internal.hppc.e r0 = new kshark.internal.hppc.e(0, 1, null);
        r0.e(r5.size());
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r0.a(((Number) r6.next()).longValue());
        goto L4
    L6:
        return r0;
    }

    private final void p(c r17, HeapObject.HeapClass r18, l r19) {
        Map<String, y> r1 = this.d.get(r18.p());
        if (r1 != null) goto L5;
        r1 = j0.h();
    L5:
        Iterator<kshark.h> r2 = r18.y().iterator();
    L7:
        if (r2.hasNext() == false) goto L30;
        kshark.h r3 = r2.next();
        if (r3.c().g() == false) goto L7;
        String r10 = r3.b();
        if (Intrinsics.c(r10, "$staticOverhead") == true) goto L7;
        if (Intrinsics.c(r10, "$classOverhead") == true) goto L7;
        long r6 = ((c0.i) r3.c().f()).a();
        y r4 = r1.get(r10);
        if (r4 != null) goto L20;
        l r5 = new l.a.b(r6, r19, LeakTraceReference.ReferenceType.STATIC_FIELD, r10, 0, 16, null);
    L25:
        if (r5 == null) goto L7;
        d(r17, r5);
        goto L7
    L20:
        if ((r4 instanceof q) == false) goto L23;
        r5 = new l.a.C2810a(r6, r19, LeakTraceReference.ReferenceType.STATIC_FIELD, r10, (q) r4, 0, 32, null);
        goto L25
    L23:
        if ((r4 instanceof p) == false) goto L29;
        r5 = null;
        goto L25
    L29:
        throw new NoWhenBranchMatchedException();
    }

    private final void q(c r16, HeapObject.HeapInstance r17, l r18) {
        LinkedHashMap r1 = new LinkedHashMap();
        Iterator<HeapObject.HeapClass> r2 = r17.p().l().iterator();
    L4:
        if (r2.hasNext() == false) goto L13;
        HeapObject.HeapClass r3 = r2.next();
        Map<String, y> r4 = this.c.get(r3.p());
        if (r4 == null) goto L4;
        Iterator<Map.Entry<String, y>> r5 = r4.entrySet().iterator();
    L9:
        if (r5.hasNext() == false) goto L4;
        Map.Entry<String, y> r6 = r5.next();
        String r7 = r6.getKey();
        y r8 = r6.getValue();
        if (r1.containsKey(r7) == true) goto L9;
        r1.put(r7, r8);
        goto L9
    L13:
        List<a> r9 = l(r17, b(r17.p(), r16.b()));
        if (r9.size() <= 1) goto L16;
        r.z(r9, new e());
    L16:
        Iterator<T> r10 = r9.iterator();
    L18:
        if (r10.hasNext() == false) goto L33;
        a r11 = (a) r10.next();
        y r12 = (y) r1.get(r11.b());
        if (r12 != null) goto L23;
        l r13 = new l.a.b(r11.c(), r18, LeakTraceReference.ReferenceType.INSTANCE_FIELD, r11.b(), r11.a());
    L29:
        if (r13 == null) goto L18;
        d(r16, r13);
        goto L18
    L23:
        if ((r12 instanceof q) == false) goto L26;
        r13 = new l.a.C2810a(r11.c(), r18, LeakTraceReference.ReferenceType.INSTANCE_FIELD, r11.b(), (q) r12, r11.a());
        goto L29
    L26:
        if ((r12 instanceof p) == false) goto L32;
        r13 = null;
        goto L29
    L32:
        throw new NoWhenBranchMatchedException();
    }

    private final void r(c r16, HeapObject.HeapObjectArray r17, l r18) {
        long[] r1 = r17.o().a();
        ArrayList r2 = new ArrayList();
        int r3 = r1.length;
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L13;
        long r6 = r1[r5];
        if (r6 != 0) goto L7;
    L9:
        boolean r8 = false;
    L10:
        if (r8 == false) goto L12;
        r2.add(Long.valueOf(r6));
    L12:
        r5 = r5 + 1;
        goto L3
    L7:
        if (this.a.a(r6) == false) goto L9;
        r8 = true;
        goto L10
    L13:
        Iterator r7 = r2.iterator();
    L15:
        if (r7.hasNext() == false) goto L20;
        Object r9 = r7.next();
        int r10 = r4 + 1;
        if (r4 >= 0) goto L19;
        r.v();
    L19:
        long r11 = ((Number) r9).longValue();
        String r12 = String.valueOf(r4);
        d(r16, new l.a.b(r11, r18, LeakTraceReference.ReferenceType.ARRAY_ENTRY, r12, 0, 16, null));
        r4 = r10;
        goto L15
    }

    @NotNull
    public final b g(@NotNull Set<Long> r10, boolean r11) {
        Intrinsics.checkNotNullParameter(r10, "leakingObjectIds");
        this.b.a(OnAnalysisProgressListener.Step.FINDING_PATHS_TO_RETAINED_OBJECTS);
        HeapObject.HeapClass r0 = this.a.b("java.lang.Object");
        int r4 = c(r0, this.a);
        if (r0 == null) goto L5;
        long r1 = r0.g();
    L6:
        long r6 = r1;
        int r8 = kotlin.ranges.l.c(this.a.c() / 2, 4);
        return h(new c(o(r10), r4, r11, r6, r8));
    L5:
        r1 = -1;
        goto L6
    }
}
