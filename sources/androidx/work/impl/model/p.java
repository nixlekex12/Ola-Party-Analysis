package androidx.work.impl.model;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import androidx.room.Embedded;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.Relation;
import androidx.work.BackoffPolicy;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
@Entity
@RestrictTo
public final class p {
    private static final String s = null;
    public static final androidx.arch.core.util.a<List<c>, List<WorkInfo>> t = null;

    @NonNull
    @PrimaryKey
    @ColumnInfo
    public String a;

    @NonNull
    @ColumnInfo
    public WorkInfo.State b;

    @NonNull
    @ColumnInfo
    public String c;

    @ColumnInfo
    public String d;

    @NonNull
    @ColumnInfo
    public androidx.work.d e;

    @NonNull
    @ColumnInfo
    public androidx.work.d f;

    @ColumnInfo
    public long g;

    @ColumnInfo
    public long h;

    @ColumnInfo
    public long i;

    @NonNull
    @Embedded
    public androidx.work.b j;

    @IntRange
    @ColumnInfo
    public int k;

    @NonNull
    @ColumnInfo
    public BackoffPolicy l;

    @ColumnInfo
    public long m;

    @ColumnInfo
    public long n;

    @ColumnInfo
    public long o;

    @ColumnInfo
    public long p;

    @ColumnInfo
    public boolean q;

    @NonNull
    @ColumnInfo
    public OutOfQuotaPolicy r;

    class a implements androidx.arch.core.util.a<List<c>, List<WorkInfo>> {
        a() {
        }

        @Override // androidx.arch.core.util.a
        public /* bridge */ /* synthetic */ List<WorkInfo> apply(List<c> r1) {
            return b(r1);
        }

        public List<WorkInfo> b(List<c> r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            ArrayList r0 = new ArrayList(r3.size());
            Iterator<c> r4 = r3.iterator();
        L7:
            if (r4.hasNext() == false) goto L9;
            r0.add(r4.next().a());
            goto L7
        L9:
            return r0;
        }
    }

    public static class b {

        @ColumnInfo
        public String a;

        @ColumnInfo
        public WorkInfo.State b;

        public b() {
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof b) == true) goto L8;
            return false;
        L8:
            b r5 = (b) r4;
            if (this.b == r5.b) goto L12;
            return false;
        L12:
            return this.a.equals(r5.a);
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }
    }

    public static class c {

        @ColumnInfo
        public String a;

        @ColumnInfo
        public WorkInfo.State b;

        @ColumnInfo
        public androidx.work.d c;

        @ColumnInfo
        public int d;

        @Relation
        public List<String> e;

        @Relation
        public List<androidx.work.d> f;

        public c() {
        }

        @NonNull
        public WorkInfo a() {
            List<androidx.work.d> r0 = this.f;
            if (r0 != null) goto L5;
        L7:
            androidx.work.d r1 = androidx.work.d.c;
        L8:
            UUID r2 = UUID.fromString(this.a);
            WorkInfo.State r3 = this.b;
            androidx.work.d r4 = this.c;
            List<String> r5 = this.e;
            return new WorkInfo(r2, r3, r4, r5, r1, this.d);
        L5:
            if (r0.isEmpty() == true) goto L7;
            r1 = this.f.get(0);
            goto L8
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof c) == true) goto L8;
            return false;
        L8:
            c r6 = (c) r5;
            if (this.d == r6.d) goto L11;
            return false;
        L11:
            String r1 = this.a;
            if (r1 == null) goto L17;
            if (r1.equals(r6.a) == true) goto L20;
        L18:
            return false;
        L20:
            if (this.b == r6.b) goto L22;
            return false;
        L22:
            androidx.work.d r2 = this.c;
            if (r2 == null) goto L28;
            if (r2.equals(r6.c) == false) goto L29;
        L30:
            List<String> r3 = this.e;
            if (r3 == null) goto L36;
            if (r3.equals(r6.e) == false) goto L37;
        L38:
            List<androidx.work.d> r4 = this.f;
            List<androidx.work.d> r7 = r6.f;
            if (r4 != null) goto L45;
            if (r7 == null) goto L46;
            return false;
        L46:
            return true;
        L45:
            return r4.equals(r7);
        L37:
            return false;
        L36:
            if (r6.e == null) goto L38;
        L29:
            return false;
        L28:
            if (r6.c == null) goto L30;
        L17:
            if (r6.a == null) goto L20;
            goto L18
        }

        public int hashCode() {
            String r0 = this.a;
            int r1 = 0;
            if (r0 == null) goto L5;
            int r2 = r0.hashCode();
        L6:
            int r3 = r2 * 31;
            WorkInfo.State r4 = this.b;
            if (r4 == null) goto L9;
            int r5 = r4.hashCode();
        L10:
            int r6 = (r3 + r5) * 31;
            androidx.work.d r7 = this.c;
            if (r7 == null) goto L13;
            int r8 = r7.hashCode();
        L14:
            int r9 = (((r6 + r8) * 31) + this.d) * 31;
            List<String> r10 = this.e;
            if (r10 == null) goto L17;
            int r11 = r10.hashCode();
        L18:
            int r12 = (r9 + r11) * 31;
            List<androidx.work.d> r13 = this.f;
            if (r13 == null) goto L22;
            r1 = r13.hashCode();
        L22:
            return r12 + r1;
        L17:
            r11 = 0;
            goto L18
        L13:
            r8 = 0;
            goto L14
        L9:
            r5 = 0;
            goto L10
        L5:
            r2 = 0;
            goto L6
        }
    }

    static {
        s = androidx.work.j.f("WorkSpec");
        t = new a();
    }

    public p(@NonNull p r3) {
        this.b = WorkInfo.State.ENQUEUED;
        androidx.work.d r0 = androidx.work.d.c;
        this.e = r0;
        this.f = r0;
        this.j = androidx.work.b.i;
        this.l = BackoffPolicy.EXPONENTIAL;
        this.m = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
        this.p = -1;
        this.r = OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.a = r3.a;
        this.c = r3.c;
        this.b = r3.b;
        this.d = r3.d;
        this.e = new androidx.work.d(r3.e);
        this.f = new androidx.work.d(r3.f);
        this.g = r3.g;
        this.h = r3.h;
        this.i = r3.i;
        this.j = new androidx.work.b(r3.j);
        this.k = r3.k;
        this.l = r3.l;
        this.m = r3.m;
        this.n = r3.n;
        this.o = r3.o;
        this.p = r3.p;
        this.q = r3.q;
        this.r = r3.r;
    }

    public p(@NonNull String r3, @NonNull String r4) {
        this.b = WorkInfo.State.ENQUEUED;
        androidx.work.d r0 = androidx.work.d.c;
        this.e = r0;
        this.f = r0;
        this.j = androidx.work.b.i;
        this.l = BackoffPolicy.EXPONENTIAL;
        this.m = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
        this.p = -1;
        this.r = OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.a = r3;
        this.c = r4;
    }

    public long a() {
        boolean r1 = false;
        if (c() == true) goto L5;
        long r3 = 0;
        if (d() == false) goto L32;
        long r5 = System.currentTimeMillis();
        long r7 = this.n;
        if (r7 != 0) goto L17;
        long r6 = r5 + this.g;
    L18:
        long r9 = this.i;
        long r11 = this.h;
        if (r9 == r11) goto L22;
        r1 = true;
    L22:
        if (r1 == false) goto L27;
        if (r7 != 0) goto L26;
        r3 = r9 * (-1);
    L26:
        return (r6 + r11) + r3;
    L27:
        if (r7 == 0) goto L31;
        r3 = r11;
    L31:
        return r6 + r3;
    L17:
        r6 = r7;
        goto L18
    L32:
        long r0 = this.n;
        if (r0 != 0) goto L36;
        r0 = System.currentTimeMillis();
    L36:
        return r0 + this.g;
    L5:
        if (this.l != BackoffPolicy.LINEAR) goto L7;
        r1 = true;
    L7:
        if (r1 == false) goto L9;
        long r2 = this.m * ((long) this.k);
    L11:
        return this.n + Math.min(18000000, r2);
    L9:
        r2 = (long) Math.scalb(this.m, this.k - 1);
        goto L11
    }

    public boolean b() {
        return !androidx.work.b.i.equals(this.j);
    }

    public boolean c() {
        if (this.b == WorkInfo.State.ENQUEUED) goto L5;
    L7:
        return false;
    L5:
        if (this.k <= 0) goto L7;
        return true;
    }

    public boolean d() {
        if (this.h == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L71:
        return false;
    L8:
        if (p.class != r8.getClass()) goto L71;
        p r9 = (p) r8;
        if (this.g == r9.g) goto L14;
        return false;
    L14:
        if (this.h == r9.h) goto L17;
        return false;
    L17:
        if (this.i == r9.i) goto L20;
        return false;
    L20:
        if (this.k == r9.k) goto L23;
        return false;
    L23:
        if (this.m == r9.m) goto L26;
        return false;
    L26:
        if (this.n == r9.n) goto L29;
        return false;
    L29:
        if (this.o == r9.o) goto L32;
        return false;
    L32:
        if (this.p == r9.p) goto L35;
        return false;
    L35:
        if (this.q == r9.q) goto L38;
        return false;
    L38:
        if (this.a.equals(r9.a) == true) goto L41;
        return false;
    L41:
        if (this.b == r9.b) goto L44;
        return false;
    L44:
        if (this.c.equals(r9.c) == true) goto L46;
        return false;
    L46:
        String r2 = this.d;
        if (r2 == null) goto L52;
        if (r2.equals(r9.d) == true) goto L55;
    L53:
        return false;
    L55:
        if (this.e.equals(r9.e) == true) goto L58;
        return false;
    L58:
        if (this.f.equals(r9.f) == true) goto L61;
        return false;
    L61:
        if (this.j.equals(r9.j) == true) goto L64;
        return false;
    L64:
        if (this.l == r9.l) goto L67;
        return false;
    L67:
        if (this.r == r9.r) goto L72;
        return false;
    L72:
        return true;
    L52:
        if (r9.d == null) goto L55;
        goto L53
    }

    public int hashCode() {
        int r0 = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        String r1 = this.d;
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L6:
        int r3 = (((((r0 + r2) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31;
        long r4 = this.g;
        int r5 = (r3 + ((int) (r4 ^ (r4 >>> 32)))) * 31;
        long r6 = this.h;
        int r7 = (r5 + ((int) (r6 ^ (r6 >>> 32)))) * 31;
        long r8 = this.i;
        int r9 = (((((((r7 + ((int) (r8 ^ (r8 >>> 32)))) * 31) + this.j.hashCode()) * 31) + this.k) * 31) + this.l.hashCode()) * 31;
        long r10 = this.m;
        int r11 = (r9 + ((int) (r10 ^ (r10 >>> 32)))) * 31;
        long r12 = this.n;
        int r13 = (r11 + ((int) (r12 ^ (r12 >>> 32)))) * 31;
        long r14 = this.o;
        int r15 = (r13 + ((int) (r14 ^ (r14 >>> 32)))) * 31;
        long r16 = this.p;
        return ((((r15 + ((int) (r16 ^ (r16 >>> 32)))) * 31) + (this.q ? 1 : 0)) * 31) + this.r.hashCode();
    L5:
        r2 = 0;
        goto L6
    }

    @NonNull
    public String toString() {
        return "{WorkSpec: " + this.a + "}";
    }
}
