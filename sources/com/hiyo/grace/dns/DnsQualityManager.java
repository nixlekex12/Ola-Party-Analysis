package com.hiyo.grace.dns;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class DnsQualityManager {

    @NotNull
    public static final a d = null;

    @NotNull
    private final f a;

    @NotNull
    private final HashMap<String, b> b;

    @NotNull
    private final com.hago.kmmbase.k c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    private static final class b {

        @NotNull
        private final String a;

        @NotNull
        private final ArrayList<a> b;

        @NotNull
        private final ArrayList<String> c;
        private boolean d;

        @Metadata
        private static final class a {

            @NotNull
            private final String a;
            private int b;
            private int c;

            public a(@NotNull String r2, int r3, int r4) {
                Intrinsics.checkNotNullParameter(r2, "address");
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            public /* synthetic */ a(String r2, int r3, int r4, int r5, DefaultConstructorMarker r6) {
                if ((r5 & 2) == 0) goto L6;
                r3 = 0;
            L6:
                if ((r5 & 4) == 0) goto L8;
                r4 = 0;
            L8:
                this(r2, r3, r4);
            }

            @NotNull
            public final String a() {
                return this.a;
            }

            public final int b() {
                return this.c;
            }

            public final int c() {
                return this.b;
            }

            public final void d(int r1) {
                this.c = r1;
            }

            public final void e(int r1) {
                this.b = r1;
            }

            public boolean equals(@Nullable Object r3) {
                if (this != r3) goto L5;
                return true;
            L5:
                Intrinsics.f(r3, "null cannot be cast to non-null type com.hiyo.grace.dns.DnsQualityManager.QualityBundle.IPData");
                if (Intrinsics.c(this.a, ((a) r3).a) == true) goto L9;
                return false;
            L9:
                return true;
            }

            public int hashCode() {
                return this.a.hashCode();
            }

            @NotNull
            public String toString() {
                return "IPData(address=" + this.a + ", success=" + this.b + ", failure=" + this.c + ')';
            }
        }

        public b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "mHost");
            this.a = r2;
            this.b = new ArrayList();
            this.c = new ArrayList();
        }

        public final void a(@NotNull f r8, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r8, "context");
            int r0 = r8.config().e().b();
            if (r9 != null) goto L5;
        L8:
            boolean r3 = true;
        L10:
            if (r3 == true) goto L12;
        L16:
            if (r9 != null) goto L18;
        L21:
            boolean r4 = true;
        L22:
            if (r4 == true) goto L31;
            Iterator<T> r5 = this.b.iterator();
        L25:
            if (r5.hasNext() == false) goto L29;
            Object r6 = r5.next();
            if (Intrinsics.c(((a) r6).a(), r9) == false) goto L25;
        L30:
            a r10 = (a) r6;
        L32:
            if (r10 == null) goto L42;
            r10.d(r10.b() + 1);
            if (r10.b() < r0) goto L43;
            r10.d(0);
            r10.e(0);
            if (this.c.size() <= 1) goto L44;
            this.b.remove(r10);
            this.b.add(r10);
            this.c.remove(r10.a());
            this.c.add(r10.a());
            this.d = false;
            r8.e("DnsQualityManager", "failure hit threshold: " + r0 + ' ' + r10.a() + ", new address list: " + this.c, null);
            return;
        L44:
            return;
        L43:
            return;
        L42:
            return;
        L29:
            r6 = null;
            goto L30
        L31:
            r10 = null;
            goto L32
        L18:
            if (r9.length() == 0) goto L21;
            r4 = false;
            goto L22
        L12:
            if (this.d == false) goto L16;
            if ((!this.b.isEmpty()) == false) goto L16;
            r10 = (a) r.h0(this.b);
            goto L32
        L5:
            if (r9.length() == 0) goto L8;
            r3 = false;
            goto L10
        }

        @NotNull
        public final List<String> b(@NotNull f r11, @NotNull List<String> r12) {
            Intrinsics.checkNotNullParameter(r11, "context");
            Intrinsics.checkNotNullParameter(r12, "ips");
            if (this.b.size() != r12.size()) goto L11;
            Iterator<a> r13 = this.b.iterator();
        L6:
            if (r13.hasNext() == false) goto L10;
            if (r12.contains(r13.next().a()) == true) goto L6;
        L10:
            boolean r14 = false;
        L12:
            if (r14 == false) goto L18;
            this.b.clear();
            ArrayList<a> r15 = this.b;
            ArrayList r0 = new ArrayList(r.w(r12, 10));
            Iterator<T> r2 = r12.iterator();
        L15:
            if (r2.hasNext() == false) goto L17;
            r0.add(new a((String) r2.next(), 0, 0, 6, null));
            goto L15
        L17:
            r15.addAll(r0);
            this.c.clear();
            this.c.addAll(r12);
        L18:
            this.d = true;
            return r.U0(this.c);
        L11:
            r14 = true;
            goto L12
        }

        public final void c(@NotNull f r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r5, "context");
            Intrinsics.checkNotNullParameter(r6, "ip");
            int r0 = r5.config().e().c();
            Iterator<T> r1 = this.b.iterator();
        L4:
            if (r1.hasNext() == false) goto L8;
            Object r2 = r1.next();
            if (Intrinsics.c(((a) r2).a(), r6) == false) goto L4;
        L9:
            a r3 = (a) r2;
            if (r3 == null) goto L20;
            r3.e(r3.c() + 1);
            if (r3.c() < r0) goto L21;
            r3.e(0);
            r3.d(0);
            if (r5.a() == false) goto L22;
            r5.d("DnsQualityManager", "success hit threshold: " + r0 + ' ' + r3.a());
            return;
        L22:
            return;
        L21:
            return;
        L20:
            return;
        L8:
            r2 = null;
            goto L9
        }
    }

    static {
        d = new a(null);
    }

    public DnsQualityManager(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.b = new HashMap();
        this.c = new com.hago.kmmbase.k();
    }

    public static final /* synthetic */ f a(DnsQualityManager r0) {
        return r0.a;
    }

    public static final /* synthetic */ HashMap b(DnsQualityManager r0) {
        return r0.b;
    }

    public final void c(@NotNull final String r3, @Nullable final String r4) {
        Intrinsics.checkNotNullParameter(r3, "host");
        com.hago.kmmbase.l.b(this.c, null, new DnsQualityManager$failure$1(this, r3, r4), 1, null);
    }

    @Nullable
    public final List<String> d(@NotNull final String r3, @Nullable final List<String> r4) {
        Intrinsics.checkNotNullParameter(r3, "host");
        return (List) com.hago.kmmbase.l.d(this.c, null, new DnsQualityManager$lookup$1(r4, this, r3), 1, null);
    }

    public final void e(@NotNull final String r3, @Nullable final String r4) {
        Intrinsics.checkNotNullParameter(r3, "host");
        com.hago.kmmbase.l.b(this.c, null, new DnsQualityManager$success$1(this, r3, r4), 1, null);
    }
}
