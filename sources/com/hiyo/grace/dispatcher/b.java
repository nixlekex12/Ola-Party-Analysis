package com.hiyo.grace.dispatcher;

import com.hago.kmmbase.g;
import com.hiyo.grace.a0;
import com.hiyo.grace.bridge.d;
import com.hiyo.grace.dispatcher.backup.HostBackupService;
import com.hiyo.grace.dispatcher.host.f;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class b implements f {

    @NotNull
    public static final a e = null;

    @NotNull
    private final Object a;

    @NotNull
    private final a0 b;

    @Nullable
    private final HostBackupService c;

    @NotNull
    private final ArrayList<C0491b> d;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.hiyo.grace.dispatcher.b$b, reason: collision with other inner class name */
    @Metadata
    private static final class C0491b {
        private boolean a;

        @Nullable
        private com.hiyo.grace.dispatcher.bean.a b;
        private boolean c;
        private int d;

        public C0491b(boolean r1, @Nullable com.hiyo.grace.dispatcher.bean.a r2, boolean r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public /* synthetic */ C0491b(boolean r1, com.hiyo.grace.dispatcher.bean.a r2, boolean r3, int r4, int r5, DefaultConstructorMarker r6) {
            if ((r5 & 4) == 0) goto L6;
            r3 = false;
        L6:
            if ((r5 & 8) == 0) goto L8;
            r4 = 100;
        L8:
            this(r1, r2, r3, r4);
        }

        public final int a() {
            if (this.c == false) goto L6;
            return 0;
        L6:
            if (d() == true) goto L9;
            return 0;
        L9:
            return this.d;
        }

        @Nullable
        public final String b() {
            com.hiyo.grace.dispatcher.bean.a r0 = this.b;
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.b();
        }

        public final boolean c() {
            return this.a;
        }

        public final boolean d() {
            com.hiyo.grace.dispatcher.bean.a r0 = this.b;
            if (r0 != null) goto L5;
        L7:
            return false;
        L5:
            if (r0.a() != true) goto L7;
            return true;
        }

        public final void e(boolean r1) {
            this.c = r1;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof C0491b) == true) goto L8;
            return false;
        L8:
            C0491b r6 = (C0491b) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L15;
            return false;
        L15:
            if (this.c == r6.c) goto L18;
            return false;
        L18:
            if (this.d == r6.d) goto L20;
            return false;
        L20:
            return true;
        }

        public final void f(int r1) {
            this.d = r1;
        }

        public final void g(boolean r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3 */
        public int hashCode() {
            boolean r0 = this.a;
            ?? r1 = 1;
            ?? r2 = r0;
            if (r0 == false) goto L5;
            r2 = 1;
        L5:
            int r3 = r2 * 31;
            com.hiyo.grace.dispatcher.bean.a r4 = this.b;
            if (r4 != null) goto L8;
            int r5 = 0;
        L9:
            int r6 = (r3 + r5) * 31;
            boolean r7 = this.c;
            if (r7 == true) goto L14;
            r1 = r7;
        L14:
            return ((r6 + r1) * 31) + this.d;
        L8:
            r5 = r4.hashCode();
            goto L9
        }

        @NotNull
        public String toString() {
            return "DispatchBundle(main=" + this.a + ", broken=" + this.c + ", flow=" + this.d + ", config=" + this.b + ')';
        }
    }

    @Metadata
    public static final class c<T> implements Comparator {
        public c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d(Integer.valueOf(((com.hiyo.grace.dispatcher.bean.a) r2).d()), Integer.valueOf(((com.hiyo.grace.dispatcher.bean.a) r1).d()));
        }
    }

    static {
        e = new a(null);
    }

    public b(@NotNull Object r8, @NotNull a0 r9, @Nullable HostBackupService r10, @NotNull List<com.hiyo.grace.dispatcher.bean.a> r11, int r12) {
        Intrinsics.checkNotNullParameter(r8, "dispatcherId");
        Intrinsics.checkNotNullParameter(r9, "graceContext");
        Intrinsics.checkNotNullParameter(r11, "hostItemList");
        this.a = r8;
        this.b = r9;
        this.c = r10;
        this.d = new ArrayList();
        Iterator r13 = r.J0(r11, new c()).iterator();
        boolean r14 = false;
    L4:
        if (r13.hasNext() == false) goto L11;
        com.hiyo.grace.dispatcher.bean.a r15 = (com.hiyo.grace.dispatcher.bean.a) r13.next();
        C0491b r16 = new C0491b(false, r15, false, 0, 12, null);
        if (r14 == true) goto L10;
        if (r15.d() <= r12) goto L10;
        r16.g(true);
        r14 = true;
    L10:
        this.d.add(r16);
        goto L4
    L11:
        HostBackupService r17 = this.c;
        if (r17 == null) goto L14;
        r17.O(this);
    L14:
        g r18 = this.b.logger();
        if (r18 == null) goto L22;
        r18.i("HostGroupDatasource", "init host dispatcher item random: " + r12 + " for " + this.a);
        return;
    }

    private final com.hiyo.grace.dispatcher.a c(String r8, boolean r9) {
        Iterator<C0491b> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        C0491b r1 = r0.next();
        if (r9 == true) goto L10;
        if (r1.c() == true) goto L4;
    L10:
        if (r1.a() <= l.l(new IntRange(0, 99), Random.Default)) goto L4;
    L13:
        if (r1 != null) goto L15;
        return null;
    L15:
        return new com.hiyo.grace.dispatcher.a(d.i(r8, r1.b()), r1.d());
    L12:
        r1 = null;
        goto L13
    }

    @Override // com.hiyo.grace.dispatcher.c
    public void a() {
    }

    @Override // com.hiyo.grace.dispatcher.backup.c
    public void b(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "host");
        if (this.b.isDebuggable() == false) goto L7;
        g r0 = this.b.logger();
        if (r0 == null) goto L7;
        r0.d("HostGroupDatasource", "on failure host: " + r5);
    L7:
        Iterator<C0491b> r1 = this.d.iterator();
    L9:
        if (r1.hasNext() == false) goto L20;
        C0491b r2 = r1.next();
        if (Intrinsics.c(r2.b(), r5) == false) goto L9;
        r2.e(true);
        g r6 = this.b.logger();
        if (r6 == null) goto L19;
        r6.i("HostGroupDatasource", "on failure bundle: " + r2);
        return;
    L19:
        return;
    }

    @Override // com.hiyo.grace.dispatcher.host.d
    public boolean d(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "host");
        Iterator<T> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (Intrinsics.c(((C0491b) r1).b(), r4) == false) goto L4;
    L9:
        if (r1 == null) goto L11;
        return true;
    L11:
        return false;
    L8:
        r1 = null;
        goto L9
    }

    @Override // com.hiyo.grace.dispatcher.host.d
    @NotNull
    public com.hiyo.grace.dispatcher.a e(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "originUrl");
        com.hiyo.grace.dispatcher.a r0 = c(r3, true);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new com.hiyo.grace.dispatcher.a(r3, false);
    }

    @Override // com.hiyo.grace.dispatcher.backup.c
    public void f(@NotNull String r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "host");
        if (this.b.isDebuggable() == false) goto L7;
        g r0 = this.b.logger();
        if (r0 == null) goto L7;
        r0.d("HostGroupDatasource", "on recovery host: " + r5 + ", flow: " + r6);
    L7:
        Iterator<C0491b> r1 = this.d.iterator();
    L9:
        if (r1.hasNext() == false) goto L23;
        C0491b r2 = r1.next();
        if (Intrinsics.c(r2.b(), r5) == false) goto L9;
        if (r6 > 0) goto L14;
        boolean r7 = true;
    L15:
        r2.e(r7);
        r2.f(r6);
        g r8 = this.b.logger();
        if (r8 == null) goto L22;
        r8.i("HostGroupDatasource", "on recovery bundle: " + r2);
        return;
    L22:
        return;
    L14:
        r7 = false;
        goto L15
    }

    @Override // com.hiyo.grace.dispatcher.host.d
    @NotNull
    public com.hiyo.grace.dispatcher.a g(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "originUrl");
        com.hiyo.grace.dispatcher.a r1 = c(r3, false);
        if (r1 == null) goto L5;
        return r1;
    L5:
        return new com.hiyo.grace.dispatcher.a(r3, false);
    }
}
