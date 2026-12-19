package kshark.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kshark.internal.hppc.LongLongScatterMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class e {

    @NotNull
    private final LongLongScatterMap a;

    @Metadata
    private static final class a {
        private int a;

        @NotNull
        private final List<Long> b;

        public a() {
            this.b = new ArrayList();
        }

        public final void a(int r1) {
            this.a = r1;
        }
    }

    @Metadata
    public static final class b implements LongLongScatterMap.a {
        final /* synthetic */ Map<Long, Pair<Integer, Integer>> a;
        final /* synthetic */ Function1<Long, Integer> b;
        final /* synthetic */ e c;

        /* JADX WARN: Multi-variable type inference failed */
        b(Map<Long, Pair<Integer, Integer>> r1, Function1<? super Long, Integer> r2, e r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // kshark.internal.hppc.LongLongScatterMap.a
        public void a(long r12, long r14) {
            Pair<Integer, Integer> r0 = this.a.get(Long.valueOf(r12));
            if (r0 == null) goto L5;
            Function1<Long, Integer> r3 = this.b;
            Map<Long, Pair<Integer, Integer>> r4 = this.a;
            int r5 = r0.component1().intValue();
            int r1 = r0.component2().intValue();
            int r6 = r3.invoke(Long.valueOf(r12)).intValue();
            r4.put(Long.valueOf(r12), kotlin.o.a(Integer.valueOf(r5 + r6), Integer.valueOf(r1 + 1)));
        L7:
            if (r14 == 0) goto L26;
            List r2 = r.r(new Long[]{Long.valueOf(r12)});
        L10:
            if (r14 == 0) goto L22;
            if (this.a.containsKey(Long.valueOf(r14)) == false) goto L20;
            e r7 = this.c;
            Iterator r8 = r2.iterator();
        L15:
            if (r8.hasNext() == false) goto L17;
            e.a(r7).q(((Number) r8.next()).longValue(), r14);
            goto L15
        L17:
            if (r6 != (-1)) goto L19;
            r6 = this.b.invoke(Long.valueOf(r12)).intValue();
        L19:
            Pair r9 = (Pair) j0.i(this.a, Long.valueOf(r14));
            this.a.put(Long.valueOf(r14), kotlin.o.a(Integer.valueOf(((Number) r9.component1()).intValue() + r6), Integer.valueOf(((Number) r9.component2()).intValue() + 1)));
            r2.clear();
        L21:
            r14 = e.a(this.c).i(r14);
            goto L10
        L20:
            r2.add(Long.valueOf(r14));
            goto L21
        L22:
            e r13 = this.c;
            Iterator r15 = r2.iterator();
        L24:
            if (r15.hasNext() == false) goto L32;
            e.a(r13).q(((Number) r15.next()).longValue(), 0);
            goto L24
        L32:
            return;
        L26:
            return;
        L5:
            r6 = -1;
            goto L7
        }
    }

    public e(int r2) {
        this.a = new LongLongScatterMap(r2);
    }

    public static final /* synthetic */ LongLongScatterMap a(e r0) {
        return r0.a;
    }

    @NotNull
    public final Map<Long, Pair<Integer, Integer>> b(@NotNull Set<Long> r5, @NotNull Function1<? super Long, Integer> r6) {
        Intrinsics.checkNotNullParameter(r5, "retainedObjectIds");
        Intrinsics.checkNotNullParameter(r6, "computeSize");
        LinkedHashMap r0 = new LinkedHashMap();
        Iterator<T> r7 = r5.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        r0.put(Long.valueOf(((Number) r7.next()).longValue()), kotlin.o.a(0, 0));
        goto L4
    L6:
        this.a.h(new b(r0, r6, this));
        this.a.p();
        return r0;
    }

    public final boolean c(long r18, long r20) {
        int r5 = this.a.k(r18);
        if (r5 == (-1)) goto L5;
        boolean r9 = true;
    L6:
        if (r9 == false) goto L32;
        long r10 = 0;
        if (r20 == 0) goto L32;
        long r12 = this.a.l(r5);
        if (r12 == 0) goto L33;
        kshark.internal.hppc.e r6 = new kshark.internal.hppc.e(0, 1, null);
        long r7 = r12;
    L14:
        if (r7 == r10) goto L20;
        r6.a(r7);
        int r11 = this.a.k(r7);
        if (r11 == (-1)) goto L19;
        r7 = this.a.l(r11);
        r10 = 0;
        goto L14
    L19:
        throw new IllegalStateException("Did not find dominator for " + r7 + " when going through the dominator chain for " + r12 + ": " + r6);
    L20:
        long r8 = r20;
    L22:
        if (r8 == r10) goto L31;
        if (r6.d(r8) == true) goto L31;
        int r13 = this.a.k(r8);
        if (r13 == (-1)) goto L30;
        r8 = this.a.l(r13);
        goto L22
    L30:
        throw new IllegalStateException("Did not find dominator for " + r8 + " when going through the dominator chain for " + r20);
    L31:
        this.a.q(r18, r8);
    L33:
        return r9;
    L32:
        this.a.q(r18, r20);
        goto L33
    L5:
        r9 = false;
        goto L6
    }
}
