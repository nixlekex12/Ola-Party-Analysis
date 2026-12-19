package com.hiyo.grace;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class m1 {

    @NotNull
    public static final a d = null;

    @NotNull
    private final u a;

    @NotNull
    private final List<s0.a> b;

    @Nullable
    private final t0 c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m1(@NotNull u r2, @NotNull List<? extends s0.a> r3, @Nullable t0 r4) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "mFactoryList");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public static /* synthetic */ void a(List r0, m1 r1, int r2) {
        q(r0, r1, r2);
    }

    public static /* synthetic */ void b(String r0, m1 r1, String[] r2) {
        k(r0, r1, r2);
    }

    public static /* synthetic */ void c(m1 r0, Object r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void d(String r0, m1 r1) {
        j(r0, r1);
    }

    private final void f(String r4, Object r5) {
        r0<?> r6 = this.a.b().o(r4);
        if (r6 == null) goto L14;
        Iterator<s0.a> r0 = this.b.iterator();
    L6:
        if (r0.hasNext() == false) goto L15;
        s0 r1 = r0.next().a(this.a, r6);
        if (r1 == null) goto L6;
        r1.d(this.a, r6, r5);
        return;
    L15:
        return;
    }

    private static final void g(m1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.f(null, r2);     // Catch: Exception -> L5
        return;
    }

    private static final void j(String r1, m1 r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1 != null) goto L17;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L14;
        Iterator<T> r3 = r2.a.b().p().iterator();     // Catch: Exception -> L16
    L12:
        if (r3.hasNext() == false) goto L20;
        r2.n((r0) r3.next());     // Catch: Exception -> L16
        goto L12
    L20:
        return;
    L14:
        r2.o(r1);     // Catch: Exception -> L16
        return;
    L17:
        if (r1.length() == 0) goto L8;
        r0 = false;
        goto L9
    }

    private static final void k(String r1, m1 r2, String[] r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$hosts");
        if (r1 != null) goto L17;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L14;
        Iterator<T> r4 = r2.a.b().p().iterator();     // Catch: Exception -> L16
    L12:
        if (r4.hasNext() == false) goto L20;
        r2.l((r0) r4.next(), r3);     // Catch: Exception -> L16
        goto L12
    L20:
        return;
    L14:
        r2.m(r1, r3);     // Catch: Exception -> L16
        return;
    L17:
        if (r1.length() == 0) goto L8;
        r0 = false;
        goto L9
    }

    private final void l(r0<?> r6, String[] r7) {
        int r1 = 0;
        if (r7.length != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return;
    L8:
        Iterator<s0.a> r2 = this.b.iterator();
    L10:
        if (r2.hasNext() == false) goto L16;
        s0 r3 = r2.next().a(this.a, r6);
        if (r3 == null) goto L10;
        int r4 = r7.length;
    L14:
        if (r1 >= r4) goto L21;
        String r5 = r7[r1];
        r3.e(this.a, r6, r5);
        r1 = r1 + 1;
        goto L14
    L21:
        return;
    L16:
        return;
    L5:
        r0 = false;
        goto L6
    }

    private final void m(String r6, String[] r7) {
        int r1 = 0;
        if (r7.length != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return;
    L8:
        r0<?> r8 = this.a.b().o(r6);
        if (r8 == null) goto L18;
        Iterator<s0.a> r2 = this.b.iterator();
    L12:
        if (r2.hasNext() == false) goto L23;
        s0 r3 = r2.next().a(this.a, r8);
        if (r3 == null) goto L12;
        int r4 = r7.length;
    L16:
        if (r1 >= r4) goto L24;
        String r5 = r7[r1];
        r3.e(this.a, r8, r5);
        r1 = r1 + 1;
        goto L16
    L24:
        return;
    L23:
        return;
    L18:
        return;
    L5:
        r0 = false;
        goto L6
    }

    private final void n(r0<?> r4) {
        Iterator<s0.a> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        s0 r1 = r0.next().a(this.a, r4);
        if (r1 == null) goto L4;
        r1.c(this.a, r4);
        return;
    }

    private final void o(String r4) {
        r0<?> r5 = this.a.b().o(r4);
        if (r5 == null) goto L14;
        Iterator<s0.a> r0 = this.b.iterator();
    L6:
        if (r0.hasNext() == false) goto L15;
        s0 r1 = r0.next().a(this.a, r5);
        if (r1 == null) goto L6;
        r1.c(this.a, r5);
        return;
    L15:
        return;
    }

    private static final void q(List r11, m1 r12, int r13) {
        Intrinsics.checkNotNullParameter(r11, "$hosts");
        Intrinsics.checkNotNullParameter(r12, "this$0");
        ArrayList r1 = new ArrayList();     // Catch: Exception -> L62
        Iterator r14 = r11.iterator();     // Catch: Exception -> L62
        LinkedHashMap r3 = null;
    L5:
        if (r14.hasNext() == false) goto L51;
        s0.a.C0498a r4 = (s0.a.C0498a) r14.next();     // Catch: Exception -> L62
        String r5 = r4.b();     // Catch: Exception -> L62
        boolean r6 = false;
        if (r5 != null) goto L9;
    L12:
        boolean r7 = true;
    L13:
        if (r7 == true) goto L5;
        r1.clear();     // Catch: Exception -> L62
        String r8 = r12.r(r4.b());     // Catch: Exception -> L62
        r12.a.d("RequestAssist", "preConnect url: " + r8 + ", group: " + r4.c() + ", network: " + r4.a());     // Catch: Exception -> L62
        if (r4.c() != null) goto L25;
        String r9 = r4.a();     // Catch: Exception -> L62
        if (r9 != null) goto L20;
    L23:
        boolean r10 = true;
    L24:
        if (r10 == false) goto L25;
    L27:
        r1.addAll(r12.a.b().p());     // Catch: Exception -> L62
    L39:
        if ((!r1.isEmpty()) == true) goto L40;
        r12.a.e("RequestAssist", "preConnect fail, find network null", null);     // Catch: Exception -> L62
        goto L5
    L40:
        Iterator r15 = r1.iterator();     // Catch: Exception -> L62
    L42:
        if (r15.hasNext() == false) goto L5;
        r0 r16 = (r0) r15.next();     // Catch: Exception -> L62
        if (r3 != null) goto L46;
        r3 = new LinkedHashMap();     // Catch: Exception -> L62
    L46:
        List r17 = (List) r3.get(r16);     // Catch: Exception -> L62
        if (r17 != null) goto L49;
        r17 = new ArrayList();     // Catch: Exception -> L62
        r3.put(r16, r17);     // Catch: Exception -> L62
    L49:
        r17.add(r8);     // Catch: Exception -> L62
        goto L42
    L20:
        if (r9.length() == 0) goto L23;
        r10 = false;
    L25:
        t0 r18 = r12.c;     // Catch: Exception -> L62
        if (r18 == null) goto L27;
        t0.b r19 = r18.e(r12.a, r4.c(), r8, r4.a());     // Catch: Exception -> L62
        r8 = r19.b();     // Catch: Exception -> L62
        String r20 = r19.a();     // Catch: Exception -> L62
        if (r20 != null) goto L31;
    L32:
        r6 = true;
    L33:
        if (r6 == false) goto L35;
        r0<?> r21 = r12.a.b().n();     // Catch: Exception -> L62
    L36:
        if (r21 == null) goto L39;
        r1.add(r21);     // Catch: Exception -> L62
        goto L39
    L35:
        r21 = r12.a.b().o(r19.a());     // Catch: Exception -> L62
        goto L36
    L31:
        if (r20.length() != 0) goto L33;
    L9:
        if (r5.length() == 0) goto L12;
        r7 = false;
        goto L13
    L51:
        if (r3 == null) goto L84;
        Iterator r110 = r3.entrySet().iterator();     // Catch: Exception -> L62
    L53:
        if (r110.hasNext() == false) goto L85;
        Map.Entry r2 = (Map.Entry) r110.next();     // Catch: Exception -> L62
        r0<?> r22 = (r0) r2.getKey();     // Catch: Exception -> L62
        List<String> r23 = (List) r2.getValue();     // Catch: Exception -> L62
        Iterator<s0.a> r24 = r12.b.iterator();     // Catch: Exception -> L62
    L57:
        if (r24.hasNext() == false) goto L53;
        s0 r25 = r24.next().a(r12.a, r22);     // Catch: Exception -> L62
        if (r25 == null) goto L57;
        r25.a(r12.a, r22, r13, r23);     // Catch: Exception -> L62
        goto L53
    L85:
        return;
    L84:
        return;
    L62:
        e = move-exception;
        r12.a.e("RequestAssist", "preConnect fail", e);
    }

    private final String r(String r6) {
        if (kotlin.text.h.P(r6, "https://", false, 2, null) == false) goto L5;
        return r6;
    L5:
        if (kotlin.text.h.P(r6, "http://", false, 2, null) == false) goto L7;
        return r6;
    L7:
        return "https://" + r6;
    }

    public final void e(@Nullable final Object r3) {
        c0 r0 = this.a.pool();
        if (r0 == null) goto L6;
        r0.execute(new k1(this, r3));
        return;
    }

    public final void h(@Nullable final String r3) {
        c0 r0 = this.a.pool();
        if (r0 == null) goto L6;
        r0.execute(new i1(r3, this));
        return;
    }

    public final void i(@Nullable final String r3, @NotNull final String[] r4) {
        Intrinsics.checkNotNullParameter(r4, "hosts");
        c0 r0 = this.a.pool();
        if (r0 == null) goto L6;
        r0.execute(new j1(r3, this, r4));
        return;
    }

    public final void p(final int r3, @NotNull final List<s0.a.C0498a> r4) {
        Intrinsics.checkNotNullParameter(r4, "hosts");
        c0 r0 = this.a.pool();
        if (r0 == null) goto L6;
        r0.execute(new l1(r4, this, r3));
        return;
    }
}
