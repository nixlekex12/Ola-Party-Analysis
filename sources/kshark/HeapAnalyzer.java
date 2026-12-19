package kshark;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.s0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kshark.internal.PathFinder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class HeapAnalyzer {

    @NotNull
    private final OnAnalysisProgressListener a;

    @Metadata
    public static final class a {

        @NotNull
        private final i a;

        @NotNull
        private final List<y> b;
        private final boolean c;

        @NotNull
        private final List<r> d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull i r2, @NotNull List<? extends y> r3, boolean r4, @NotNull List<? extends r> r5) {
            Intrinsics.checkNotNullParameter(r2, "graph");
            Intrinsics.checkNotNullParameter(r3, "referenceMatchers");
            Intrinsics.checkNotNullParameter(r5, "objectInspectors");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        public final boolean a() {
            return this.c;
        }

        @NotNull
        public final i b() {
            return this.a;
        }

        @NotNull
        public final List<r> c() {
            return this.d;
        }

        @NotNull
        public final List<y> d() {
            return this.b;
        }
    }

    @Metadata
    public static final class b {

        @NotNull
        private final HeapObject a;

        @NotNull
        private final LeakTraceObject.LeakingStatus b;

        @NotNull
        private final String c;

        @NotNull
        private final Set<String> d;

        public b(@NotNull HeapObject r2, @NotNull LeakTraceObject.LeakingStatus r3, @NotNull String r4, @NotNull Set<String> r5) {
            Intrinsics.checkNotNullParameter(r2, "heapObject");
            Intrinsics.checkNotNullParameter(r3, "leakingStatus");
            Intrinsics.checkNotNullParameter(r4, "leakingStatusReason");
            Intrinsics.checkNotNullParameter(r5, "labels");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @NotNull
        public final HeapObject a() {
            return this.a;
        }

        @NotNull
        public final Set<String> b() {
            return this.d;
        }

        @NotNull
        public final LeakTraceObject.LeakingStatus c() {
            return this.b;
        }

        @NotNull
        public final String d() {
            return this.c;
        }
    }

    @Metadata
    public static final class c {

        @NotNull
        private final List<ApplicationLeak> a;

        @NotNull
        private final List<LibraryLeak> b;

        @NotNull
        private final List<LeakTraceObject> c;

        public c(@NotNull List<ApplicationLeak> r2, @NotNull List<LibraryLeak> r3, @NotNull List<LeakTraceObject> r4) {
            Intrinsics.checkNotNullParameter(r2, "applicationLeaks");
            Intrinsics.checkNotNullParameter(r3, "libraryLeaks");
            Intrinsics.checkNotNullParameter(r4, "unreachableObjects");
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @NotNull
        public final List<ApplicationLeak> a() {
            return this.a;
        }

        @NotNull
        public final List<LibraryLeak> b() {
            return this.b;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof c) == true) goto L8;
            return false;
        L8:
            c r6 = (c) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r6.c) == true) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
        }

        @NotNull
        public String toString() {
            return "LeaksAndUnreachableObjects(applicationLeaks=" + this.a + ", libraryLeaks=" + this.b + ", unreachableObjects=" + this.c + ')';
        }
    }

    @Metadata
    public static final class d {

        @NotNull
        private final kshark.internal.l.c a;

        @NotNull
        private final List<kshark.internal.l.a> b;

        /* JADX WARN: Multi-variable type inference failed */
        public d(@NotNull kshark.internal.l.c r2, @NotNull List<? extends kshark.internal.l.a> r3) {
            Intrinsics.checkNotNullParameter(r2, "root");
            Intrinsics.checkNotNullParameter(r3, "childPath");
            this.a = r2;
            this.b = r3;
        }

        @NotNull
        public final List<kshark.internal.l> a() {
            return kotlin.collections.r.A0(kotlin.collections.r.e(this.a), this.b);
        }

        @NotNull
        public final List<kshark.internal.l.a> b() {
            return this.b;
        }

        @NotNull
        public final kshark.internal.l.c c() {
            return this.a;
        }
    }

    @Metadata
    public static abstract class e {

        @Metadata
        public static final class a extends e {
            private final long a;

            @NotNull
            private final kshark.internal.l b;

            public a(long r2, @NotNull kshark.internal.l r4) {
                Intrinsics.checkNotNullParameter(r4, "pathNode");
                super(null);
                this.a = r2;
                this.b = r4;
            }

            @NotNull
            public final kshark.internal.l a() {
                return this.b;
            }
        }

        @Metadata
        public static final class b extends e {
            private final long a;

            @NotNull
            private final Map<Long, e> b;

            public b(long r2) {
                super(null);
                this.a = r2;
                this.b = new LinkedHashMap();
            }

            @NotNull
            public final Map<Long, e> a() {
                return this.b;
            }

            public long b() {
                return this.a;
            }

            @NotNull
            public String toString() {
                return "ParentNode(objectId=" + b() + ", children=" + this.b + ')';
            }
        }

        private e() {
        }

        public /* synthetic */ e(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public /* synthetic */ class f {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[LeakTraceObject.LeakingStatus.values().length];
            r0[LeakTraceObject.LeakingStatus.LEAKING.ordinal()] = 1;
            r0[LeakTraceObject.LeakingStatus.UNKNOWN.ordinal()] = 2;
            r0[LeakTraceObject.LeakingStatus.NOT_LEAKING.ordinal()] = 3;
            a = r0;
        }
    }

    public HeapAnalyzer(@NotNull OnAnalysisProgressListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a = r2;
    }

    private final List<LeakTraceObject> a(List<b> r18, Map<Long, Pair<Integer, Integer>> r19) {
        ArrayList r1 = new ArrayList(kotlin.collections.r.w(r18, 10));
        Iterator<T> r2 = r18.iterator();
    L4:
        if (r2.hasNext() == false) goto L28;
        b r3 = (b) r2.next();
        HeapObject r4 = r3.a();
        String r10 = k(r4);
        if ((r4 instanceof HeapObject.HeapClass) == false) goto L10;
        LeakTraceObject.ObjectType r6 = LeakTraceObject.ObjectType.CLASS;
    L8:
        LeakTraceObject.ObjectType r9 = r6;
        Integer r7 = null;
        if (r19 == null) goto L19;
        Pair<Integer, Integer> r8 = r19.get(Long.valueOf(r3.a().g()));
    L20:
        long r11 = r4.g();
        Set<String> r5 = r3.b();
        LeakTraceObject.LeakingStatus r13 = r3.c();
        String r12 = r3.d();
        if (r8 == null) goto L23;
        Integer r14 = r8.getFirst();
    L24:
        if (r8 == null) goto L26;
        r7 = r8.getSecond();
    L26:
        r1.add(new LeakTraceObject(r11, r9, r10, r5, r13, r12, r14, r7));
        goto L4
    L23:
        r14 = null;
        goto L24
    L19:
        r8 = null;
        goto L20
    L10:
        if ((r4 instanceof HeapObject.HeapObjectArray) == false) goto L12;
    L15:
        r6 = LeakTraceObject.ObjectType.ARRAY;
        goto L8
    L12:
        if ((r4 instanceof HeapObject.b) == true) goto L15;
        r6 = LeakTraceObject.ObjectType.INSTANCE;
        goto L8
    L28:
        return r1;
    }

    private final Pair<List<ApplicationLeak>, List<LibraryLeak>> b(a r10, List<d> r11, List<? extends List<b>> r12, Map<Long, Pair<Integer, Integer>> r13) {
        this.a.a(OnAnalysisProgressListener.Step.BUILDING_LEAK_TRACES);
        LinkedHashMap r0 = new LinkedHashMap();
        LinkedHashMap r1 = new LinkedHashMap();
        Iterator<T> r14 = r11.iterator();
        int r2 = 0;
    L4:
        if (r14.hasNext() == false) goto L29;
        Object r3 = r14.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        d r5 = (d) r3;
        List<LeakTraceObject> r6 = a(r12.get(r2), r13);
        List<LeakTraceReference> r7 = c(r10, r5.b(), r6);
        LeakTrace r8 = new LeakTrace(LeakTrace.GcRootType.Companion.a(r5.c().c()), r7, (LeakTraceObject) kotlin.collections.r.t0(r6));
        if ((r5.c() instanceof kshark.internal.l.b) == false) goto L11;
        kshark.internal.l.b r9 = (kshark.internal.l.b) r5.c();
    L19:
        if (r9 == null) goto L24;
        q r15 = r9.a();
        String r16 = kshark.internal.n.b(r15.a().toString());
        Object r17 = r1.get(r16);
        if (r17 != null) goto L23;
        r17 = kotlin.o.a(r15, new ArrayList());
        r1.put(r16, r17);
    L23:
        ((Collection) ((Pair) r17).getSecond()).add(r8);
    L28:
        r2 = r4;
        goto L4
    L24:
        String r18 = r8.getSignature();
        Object r19 = r0.get(r18);
        if (r19 != null) goto L27;
        r19 = new ArrayList();
        r0.put(r18, r19);
    L27:
        ((Collection) r19).add(r8);
        goto L28
    L11:
        Iterator<T> r20 = r5.b().iterator();
    L13:
        if (r20.hasNext() == false) goto L17;
        Object r21 = r20.next();
        if ((((kshark.internal.l.a) r21) instanceof kshark.internal.l.b) == false) goto L13;
    L18:
        r9 = (kshark.internal.l.b) r21;
        goto L19
    L17:
        r21 = null;
        goto L18
    L29:
        ArrayList r110 = new ArrayList(r0.size());
        Iterator r111 = r0.entrySet().iterator();
    L31:
        if (r111.hasNext() == false) goto L33;
        r110.add(new ApplicationLeak((List) ((Map.Entry) r111.next()).getValue()));
        goto L31
    L33:
        ArrayList r112 = new ArrayList(r1.size());
        Iterator r113 = r1.entrySet().iterator();
    L35:
        if (r113.hasNext() == false) goto L38;
        Pair r114 = (Pair) ((Map.Entry) r113.next()).getValue();
        q r22 = (q) r114.component1();
        r112.add(new LibraryLeak((List) r114.component2(), r22.a(), r22.b()));
        goto L35
    L38:
        return kotlin.o.a(r110, r112);
    }

    private final List<LeakTraceReference> c(a r13, List<? extends kshark.internal.l.a> r14, List<LeakTraceObject> r15) {
        ArrayList r0 = new ArrayList(kotlin.collections.r.w(r14, 10));
        Iterator<T> r16 = r14.iterator();
        int r1 = 0;
    L4:
        if (r16.hasNext() == false) goto L13;
        Object r2 = r16.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        kshark.internal.l.a r4 = (kshark.internal.l.a) r2;
        LeakTraceObject r5 = r15.get(r1);
        LeakTraceReference.ReferenceType r6 = r4.f();
        if (r4.c() == 0) goto L11;
        HeapObject.HeapClass r7 = r13.b().j(r4.c()).b();
        Intrinsics.e(r7);
        String r8 = r7.p();
    L12:
        r0.add(new LeakTraceReference(r5, r6, r8, r4.e()));
        r1 = r3;
        goto L4
    L11:
        r8 = r15.get(r1).getClassName();
        goto L12
    L13:
        return r0;
    }

    private final List<b> d(List<s> r19) {
        int r2 = r19.size() - 1;
        final Ref$IntRef r4 = new Ref$IntRef();
        r4.element = -1;
        final Ref$IntRef r5 = new Ref$IntRef();
        r5.element = r2;
        ArrayList r6 = new ArrayList();
        Iterator<s> r7 = r19.iterator();
        int r9 = 0;
    L4:
        if (r7.hasNext() == false) goto L29;
        int r10 = r9 + 1;
        s r13 = r7.next();
        if (r9 != r2) goto L8;
        boolean r14 = true;
    L9:
        Pair<LeakTraceObject.LeakingStatus, String> r15 = l(r13, r14);
        if (r9 != r2) goto L20;
        int r16 = f.a[r15.getFirst().ordinal()];
        if (r16 == 1) goto L20;
        if (r16 == 2) goto L18;
        if (r16 != 3) goto L17;
        LeakTraceObject.LeakingStatus r11 = LeakTraceObject.LeakingStatus.LEAKING;
        String r12 = "This is the leaking object. Conflicts with " + r15.getSecond();
    L19:
        r15 = kotlin.o.a(r11, r12);
        goto L20
    L17:
        throw new NoWhenBranchMatchedException();
    L18:
        r11 = LeakTraceObject.LeakingStatus.LEAKING;
        r12 = "This is the leaking object";
    L20:
        r6.add(r15);
        LeakTraceObject.LeakingStatus r17 = r15.component1();
        if (r17 != LeakTraceObject.LeakingStatus.NOT_LEAKING) goto L24;
        r4.element = r9;
        r5.element = r2;
    L28:
        r9 = r10;
        goto L4
    L24:
        if (r17 != LeakTraceObject.LeakingStatus.LEAKING) goto L28;
        if (r5.element != r2) goto L28;
        r5.element = r9;
        goto L28
    L8:
        r14 = false;
        goto L9
    L29:
        ArrayList r8 = new ArrayList(kotlin.collections.r.w(r19, 10));
        Iterator<T> r18 = r19.iterator();
    L31:
        if (r18.hasNext() == false) goto L33;
        r8.add(kshark.internal.n.d(k(((s) r18.next()).a()), '.'));
        goto L31
    L33:
        int r110 = r4.element;
        int r111 = 0;
    L35:
        if (r111 >= r110) goto L60;
        Pair r112 = (Pair) r6.get(r111);
        LeakTraceObject.LeakingStatus r113 = (LeakTraceObject.LeakingStatus) r112.component1();
        String r114 = (String) r112.component2();
        int r115 = r111 + 1;
        Iterator r20 = kotlin.sequences.k.h(Integer.valueOf(r115), new HeapAnalyzer$computeLeakStatuses$nextNotLeakingIndex$1(r4)).iterator();
    L38:
        if (r20.hasNext() == false) goto L59;
        Number r21 = (Number) r20.next();
        Object r116 = ((Pair) r6.get(r21.intValue())).getFirst();
        LeakTraceObject.LeakingStatus r117 = LeakTraceObject.LeakingStatus.NOT_LEAKING;
        if (r116 != r117) goto L42;
        boolean r118 = true;
    L43:
        if (r118 == false) goto L38;
        String r22 = (String) r8.get(r21.intValue());
        int r23 = f.a[r113.ordinal()];
        if (r23 != 1) goto L47;
        StringBuilder r24 = new StringBuilder();
        r24.append(r22);
        String r25 = "↓ is not leaking. Conflicts with ";
    L55:
        r24.append(r25);
        r24.append(r114);
    L56:
        r6.set(r111, kotlin.o.a(r117, r24.toString()));
        r111 = r115;
        goto L35
    L47:
        if (r23 != 2) goto L49;
        r24 = new StringBuilder();
        r24.append(r22);
        r24.append("↓ is not leaking");
        goto L56
    L49:
        if (r23 != 3) goto L52;
        r24 = new StringBuilder();
        r24.append(r22);
        r25 = "↓ is not leaking and ";
        goto L55
    L52:
        throw new NoWhenBranchMatchedException();
    L42:
        r118 = false;
        goto L43
    L59:
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    L60:
        int r26 = r5.element;
        int r3 = r2 - 1;
        if (r26 >= r3) goto L87;
        int r27 = r26 + 1;
        if (r27 > r3) goto L87;
    L64:
        Pair r28 = (Pair) r6.get(r3);
        LeakTraceObject.LeakingStatus r29 = (LeakTraceObject.LeakingStatus) r28.component1();
        String r30 = (String) r28.component2();
        Iterator r119 = kotlin.sequences.k.h(Integer.valueOf(r3 - 1), new HeapAnalyzer$computeLeakStatuses$previousLeakingIndex$1(r5)).iterator();
    L66:
        if (r119.hasNext() == false) goto L86;
        Number r120 = (Number) r119.next();
        Object r121 = ((Pair) r6.get(r120.intValue())).getFirst();
        LeakTraceObject.LeakingStatus r122 = LeakTraceObject.LeakingStatus.LEAKING;
        if (r121 != r122) goto L70;
        boolean r123 = true;
    L71:
        if (r123 == false) goto L66;
        String r124 = (String) r8.get(r120.intValue());
        int r31 = f.a[r29.ordinal()];
        if (r31 == 1) goto L81;
        if (r31 != 2) goto L75;
        String r32 = r124 + "↑ is leaking";
    L82:
        r6.set(r3, kotlin.o.a(r122, r32));
        if (r3 == r27) goto L87;
        r3 = r3 - 1;
        goto L64
    L75:
        if (r31 == 3) goto L79;
        throw new NoWhenBranchMatchedException();
    L79:
        throw new IllegalStateException("Should never happen");
    L81:
        r32 = r124 + "↑ is leaking and " + r30;
        goto L82
    L70:
        r123 = false;
        goto L71
    L86:
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    L87:
        ArrayList r33 = new ArrayList(kotlin.collections.r.w(r19, 10));
        Iterator<T> r1 = r19.iterator();
        int r34 = 0;
    L89:
        if (r1.hasNext() == false) goto L94;
        Object r35 = r1.next();
        int r36 = r34 + 1;
        if (r34 >= 0) goto L93;
        kotlin.collections.r.v();
    L93:
        s r37 = (s) r35;
        Pair r38 = (Pair) r6.get(r34);
        r33.add(new b(r37.a(), (LeakTraceObject.LeakingStatus) r38.component1(), (String) r38.component2(), r37.b()));
        r34 = r36;
        goto L89
    L94:
        return r33;
    }

    private final Map<Long, Pair<Integer, Integer>> e(a r8, List<? extends List<b>> r9, kshark.internal.e r10) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r11 = r9.iterator();
    L4:
        if (r11.hasNext() == false) goto L22;
        List r1 = (List) r11.next();
        ArrayList r2 = new ArrayList();
        Iterator r3 = r1.iterator();
    L7:
        if (r3.hasNext() == false) goto L17;
        Object r4 = r3.next();
        b r5 = (b) r4;
        if (r5.c() != LeakTraceObject.LeakingStatus.UNKNOWN) goto L11;
    L14:
        boolean r6 = true;
    L15:
        if (r6 == false) goto L7;
        r2.add(r4);
        goto L7
    L11:
        if (r5.c() == LeakTraceObject.LeakingStatus.LEAKING) goto L14;
        r6 = false;
        goto L15
    L17:
        ArrayList r7 = new ArrayList(kotlin.collections.r.w(r2, 10));
        Iterator r12 = r2.iterator();
    L19:
        if (r12.hasNext() == false) goto L21;
        r7.add(Long.valueOf(((b) r12.next()).a().g()));
        goto L19
    L21:
        kotlin.collections.r.A(r0, r7);
        goto L4
    L22:
        Set<Long> r13 = kotlin.collections.r.Z0(r0);
        this.a.a(OnAnalysisProgressListener.Step.COMPUTING_NATIVE_RETAINED_SIZE);
        final Map<Long, Integer> r14 = new kshark.internal.a(r8.b()).a();
        this.a.a(OnAnalysisProgressListener.Step.COMPUTING_RETAINED_SIZE);
        final kshark.internal.m r15 = new kshark.internal.m(r8.b());
        return r10.b(r13, new HeapAnalyzer$computeRetainedSizes$1(r14, r15));
    }

    private final List<d> f(List<? extends kshark.internal.l> r9) {
        e.b r0 = new e.b(0);
        Iterator<T> r1 = r9.iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        kshark.internal.l r2 = (kshark.internal.l) r1.next();
        ArrayList r4 = new ArrayList();
        kshark.internal.l r5 = r2;
    L7:
        if ((r5 instanceof kshark.internal.l.a) == false) goto L9;
        r4.add(0, Long.valueOf(r5.b()));
        r5 = ((kshark.internal.l.a) r5).d();
        goto L7
    L9:
        r4.add(0, Long.valueOf(r5.b()));
        m(r2, r4, 0, r0);
        goto L4
    L10:
        ArrayList r3 = new ArrayList();
        h(r0, r3);
        if (r3.size() == r9.size()) goto L16;
        z.a r6 = z.a.a();
        if (r6 == null) goto L20;
        r6.a("Found " + r9.size() + " paths to retained objects, down to " + r3.size() + " after removing duplicated paths");
    L20:
        ArrayList r10 = new ArrayList(kotlin.collections.r.w(r3, 10));
        Iterator r7 = r3.iterator();
    L22:
        if (r7.hasNext() == false) goto L28;
        kshark.internal.l r8 = (kshark.internal.l) r7.next();
        ArrayList r11 = new ArrayList();
    L25:
        if ((r8 instanceof kshark.internal.l.a) == false) goto L27;
        r11.add(0, r8);
        r8 = ((kshark.internal.l.a) r8).d();
        goto L25
    L27:
        r10.add(new d((kshark.internal.l.c) r8, r11));
        goto L22
    L28:
        return r10;
    L16:
        z.a r12 = z.a.a();
        if (r12 == null) goto L20;
        r12.a("Found " + r3.size() + " paths to retained objects");
        goto L20
    }

    private final void h(e.b r3, List<kshark.internal.l> r4) {
        Iterator<T> r5 = r3.a().values().iterator();
    L4:
        if (r5.hasNext() == false) goto L11;
        e r0 = (e) r5.next();
        if ((r0 instanceof e.b) == true) goto L7;
        if ((r0 instanceof e.a) == false) goto L4;
        r4.add(((e.a) r0).a());
        goto L4
    L7:
        h((e.b) r0, r4);
        goto L4
    }

    private final List<LeakTraceObject> i(a r6, PathFinder.b r7, Set<Long> r8) {
        List<kshark.internal.l> r9 = r7.b();
        ArrayList r0 = new ArrayList(kotlin.collections.r.w(r9, 10));
        Iterator<T> r10 = r9.iterator();
    L4:
        if (r10.hasNext() == false) goto L6;
        r0.add(Long.valueOf(((kshark.internal.l) r10.next()).b()));
        goto L4
    L6:
        Set r11 = s0.i(r8, kotlin.collections.r.Z0(r0));
        ArrayList r12 = new ArrayList(kotlin.collections.r.w(r11, 10));
        Iterator r13 = r11.iterator();
    L8:
        if (r13.hasNext() == false) goto L10;
        r12.add(new s(r6.b().j(((Number) r13.next()).longValue())));
        goto L8
    L10:
        Iterator<T> r14 = r6.c().iterator();
    L12:
        if (r14.hasNext() == false) goto L17;
        r r15 = (r) r14.next();
        Iterator r1 = r12.iterator();
    L15:
        if (r1.hasNext() == false) goto L12;
        r15.inspect((s) r1.next());
        goto L15
    L17:
        ArrayList r16 = new ArrayList(kotlin.collections.r.w(r12, 10));
        Iterator r17 = r12.iterator();
    L19:
        if (r17.hasNext() == false) goto L32;
        s r18 = (s) r17.next();
        Pair<LeakTraceObject.LeakingStatus, String> r2 = l(r18, true);
        LeakTraceObject.LeakingStatus r3 = r2.component1();
        String r4 = r2.component2();
        int r5 = f.a[r3.ordinal()];
        if (r5 == 1) goto L30;
        if (r5 != 2) goto L25;
        r4 = "This is a leaking object";
        goto L30
    L25:
        if (r5 != 3) goto L28;
        r4 = "This is a leaking object. Conflicts with " + r4;
        goto L30
    L28:
        throw new NoWhenBranchMatchedException();
    L30:
        r16.add(new b(r18.a(), LeakTraceObject.LeakingStatus.LEAKING, r4, r18.b()));
        goto L19
    L32:
        return a(r16, null);
    }

    private final List<List<b>> j(a r12, List<d> r13) {
        this.a.a(OnAnalysisProgressListener.Step.INSPECTING_OBJECTS);
        ArrayList r0 = new ArrayList(kotlin.collections.r.w(r13, 10));
        Iterator<T> r14 = r13.iterator();
    L4:
        if (r14.hasNext() == false) goto L20;
        List<kshark.internal.l> r2 = ((d) r14.next()).a();
        ArrayList r3 = new ArrayList(kotlin.collections.r.w(r2, 10));
        int r4 = 0;
        Iterator<T> r5 = r2.iterator();
    L7:
        if (r5.hasNext() == false) goto L19;
        Object r6 = r5.next();
        int r7 = r4 + 1;
        if (r4 >= 0) goto L11;
        kotlin.collections.r.v();
    L11:
        s r8 = new s(r12.b().j(((kshark.internal.l) r6).b()));
        if (r7 >= r2.size()) goto L14;
        Object r9 = (kshark.internal.l) r2.get(r7);
    L16:
        if ((r9 instanceof kshark.internal.l.b) == false) goto L18;
        r8.b().add("Library leak match: " + ((kshark.internal.l.b) r9).a().a());
    L18:
        r3.add(r8);
        r4 = r7;
        goto L7
    L14:
        r9 = null;
        goto L16
    L19:
        r0.add(r3);
        goto L4
    L20:
        Iterator<T> r15 = r12.c().iterator();
    L22:
        if (r15.hasNext() == false) goto L30;
        r r16 = (r) r15.next();
        Iterator r10 = r0.iterator();
    L25:
        if (r10.hasNext() == false) goto L22;
        Iterator r11 = ((List) r10.next()).iterator();
    L28:
        if (r11.hasNext() == false) goto L25;
        r16.inspect((s) r11.next());
        goto L28
    L30:
        ArrayList r17 = new ArrayList(kotlin.collections.r.w(r0, 10));
        Iterator r18 = r0.iterator();
    L32:
        if (r18.hasNext() == false) goto L34;
        r17.add(d((List) r18.next()));
        goto L32
    L34:
        return r17;
    }

    private final String k(HeapObject r2) {
        if ((r2 instanceof HeapObject.HeapClass) == false) goto L6;
        return ((HeapObject.HeapClass) r2).p();
    L6:
        if ((r2 instanceof HeapObject.HeapInstance) == false) goto L9;
        return ((HeapObject.HeapInstance) r2).r();
    L9:
        if ((r2 instanceof HeapObject.HeapObjectArray) == false) goto L12;
        return ((HeapObject.HeapObjectArray) r2).k();
    L12:
        if ((r2 instanceof HeapObject.b) == false) goto L16;
        return ((HeapObject.b) r2).j();
    L16:
        throw new NoWhenBranchMatchedException();
    }

    private final Pair<LeakTraceObject.LeakingStatus, String> l(s r12, boolean r13) {
        LeakTraceObject.LeakingStatus r0 = LeakTraceObject.LeakingStatus.UNKNOWN;
        if ((!r12.d().isEmpty()) == false) goto L5;
        r0 = LeakTraceObject.LeakingStatus.NOT_LEAKING;
        String r1 = kotlin.collections.r.r0(r12.d(), " and ", null, null, 0, null, null, 62, null);
    L6:
        Set<String> r2 = r12.c();
        if ((!r2.isEmpty()) == false) goto L17;
        String r14 = kotlin.collections.r.r0(r2, " and ", null, null, 0, null, null, 62, null);
        if (r0 == LeakTraceObject.LeakingStatus.NOT_LEAKING) goto L11;
        r0 = LeakTraceObject.LeakingStatus.LEAKING;
        r1 = r14;
        goto L17
    L11:
        if (r13 == false) goto L13;
        r0 = LeakTraceObject.LeakingStatus.LEAKING;
        StringBuilder r15 = new StringBuilder();
        r15.append(r14);
        r15.append(". Conflicts with ");
        r15.append(r1);
    L14:
        r1 = r15.toString();
        goto L17
    L13:
        r15 = new StringBuilder();
        r15.append(r1);
        r15.append(". Conflicts with ");
        r15.append(r14);
    L17:
        return kotlin.o.a(r0, r1);
    L5:
        r1 = "";
        goto L6
    }

    private final void m(kshark.internal.l r5, List<Long> r6, int r7, e.b r8) {
        long r0 = r6.get(r7).longValue();
        if (r7 != kotlin.collections.r.o(r6)) goto L5;
        Long r9 = Long.valueOf(r0);
        r8.a().put(r9, new e.a(r0, r5));
        return;
    L5:
        Object r2 = (e) r8.a().get(Long.valueOf(r0));
        if (r2 != null) goto L9;
        r2 = n(r0, r8);
    L9:
        if ((r2 instanceof e.b) == false) goto L13;
        m(r5, r6, r7 + 1, (e.b) r2);
        return;
    }

    private static final e.b n(long r1, e.b r3) {
        e.b r0 = new e.b(r1);
        Long r2 = Long.valueOf(r1);
        r3.a().put(r2, r0);
        return r0;
    }

    @NotNull
    public final c g(@NotNull a r5, @NotNull Set<Long> r6) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Intrinsics.checkNotNullParameter(r6, "leakingObjectIds");
        PathFinder.b r0 = new PathFinder(r5.b(), this.a, r5.d()).g(r6, r5.a());
        List<LeakTraceObject> r7 = i(r5, r0, r6);
        List<d> r1 = f(r0.b());
        List<List<b>> r2 = j(r5, r1);
        if (r0.a() == null) goto L5;
        Map<Long, Pair<Integer, Integer>> r3 = e(r5, r2, r0.a());
    L6:
        Pair<List<ApplicationLeak>, List<LibraryLeak>> r8 = b(r5, r1, r2, r3);
        return new c(r8.component1(), r8.component2(), r7);
    L5:
        r3 = null;
        goto L6
    }
}
