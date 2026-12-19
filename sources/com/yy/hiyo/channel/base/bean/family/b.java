package com.yy.hiyo.channel.base.bean.family;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.family.CoffersLuckyBagCreate;
import net.ihago.money.api.family.CoffersLuckyBagPrepare;
import net.ihago.money.api.family.CoffersLuckyBagReduce;
import net.ihago.money.api.family.IsDividingRsp;
import net.ihago.money.api.family.IsPreparingRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    public static final a j = null;

    @NotNull
    private final String a;

    @NotNull
    private final String b;
    private long c;
    private long d;
    private long e;
    private boolean f;
    private long g;
    private long h;
    private long i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final b a(@Nullable CoffersLuckyBagCreate r6) {
            if (r6 == null) goto L4;
            String r1 = r6.fid;
            Intrinsics.checkNotNullExpressionValue(r1, "it.fid");
            String r2 = r6.bagId;
            Intrinsics.checkNotNullExpressionValue(r2, "it.bagId");
            b r0 = new b(r1, r2);
            Long r3 = r6.amount;
            Intrinsics.checkNotNullExpressionValue(r3, "it.amount");
            r0.h(r3.longValue());
            Long r4 = r6.amount;
            Intrinsics.checkNotNullExpressionValue(r4, "it.amount");
            r0.m(r4.longValue());
            Long r7 = r6.creator;
            Intrinsics.checkNotNullExpressionValue(r7, "it.creator");
            r0.i(r7.longValue());
            return r0;
        L4:
            return null;
        }

        @Nullable
        public final b b(@Nullable CoffersLuckyBagPrepare r6) {
            if (r6 == null) goto L4;
            String r1 = r6.fid;
            Intrinsics.checkNotNullExpressionValue(r1, "it.fid");
            String r2 = r6.bagId;
            Intrinsics.checkNotNullExpressionValue(r2, "it.bagId");
            b r0 = new b(r1, r2);
            Long r3 = r6.amount;
            Intrinsics.checkNotNullExpressionValue(r3, "it.amount");
            r0.h(r3.longValue());
            Long r4 = r6.amount;
            Intrinsics.checkNotNullExpressionValue(r4, "it.amount");
            r0.m(r4.longValue());
            Long r5 = r6.creator;
            Intrinsics.checkNotNullExpressionValue(r5, "it.creator");
            r0.i(r5.longValue());
            Long r7 = r6.effective_ts;
            Intrinsics.checkNotNullExpressionValue(r7, "it.effective_ts");
            long r8 = r7.longValue();
            Long r9 = r6.ts;
            Intrinsics.checkNotNullExpressionValue(r9, "it.ts");
            r0.g(r8, r9.longValue());
            return r0;
        L4:
            return null;
        }

        @Nullable
        public final b c(@Nullable CoffersLuckyBagReduce r5) {
            if (r5 == null) goto L4;
            String r1 = r5.fid;
            Intrinsics.checkNotNullExpressionValue(r1, "it.fid");
            String r2 = r5.bagId;
            Intrinsics.checkNotNullExpressionValue(r2, "it.bagId");
            b r0 = new b(r1, r2);
            Long r3 = r5.num;
            Intrinsics.checkNotNullExpressionValue(r3, "it.num");
            r0.h(r3.longValue());
            Long r4 = r5.remain;
            Intrinsics.checkNotNullExpressionValue(r4, "it.remain");
            r0.m(r4.longValue());
            Long r6 = r5.uid;
            Intrinsics.checkNotNullExpressionValue(r6, "it.uid");
            r0.i(r6.longValue());
            return r0;
        L4:
            return null;
        }

        @Nullable
        public final b d(@Nullable IsDividingRsp r5) {
            if (r5 == null) goto L4;
            String r1 = r5.fid;
            Intrinsics.checkNotNullExpressionValue(r1, "it.fid");
            String r2 = r5.bagId;
            Intrinsics.checkNotNullExpressionValue(r2, "it.bagId");
            b r0 = new b(r1, r2);
            Long r3 = r5.num;
            Intrinsics.checkNotNullExpressionValue(r3, "it.num");
            r0.h(r3.longValue());
            Long r4 = r5.remain;
            Intrinsics.checkNotNullExpressionValue(r4, "it.remain");
            r0.m(r4.longValue());
            Long r6 = r5.uid;
            Intrinsics.checkNotNullExpressionValue(r6, "it.uid");
            r0.i(r6.longValue());
            Boolean r7 = r5.isGain;
            Intrinsics.checkNotNullExpressionValue(r7, "it.isGain");
            r0.k(r7.booleanValue());
            return r0;
        L4:
            return null;
        }

        @Nullable
        public final b e(@Nullable IsPreparingRsp r6) {
            if (r6 == null) goto L4;
            String r1 = r6.fid;
            Intrinsics.checkNotNullExpressionValue(r1, "it.fid");
            String r2 = r6.bagId;
            Intrinsics.checkNotNullExpressionValue(r2, "it.bagId");
            b r0 = new b(r1, r2);
            Long r3 = r6.num;
            Intrinsics.checkNotNullExpressionValue(r3, "it.num");
            r0.h(r3.longValue());
            Long r4 = r6.num;
            Intrinsics.checkNotNullExpressionValue(r4, "it.num");
            r0.m(r4.longValue());
            Long r5 = r6.uid;
            Intrinsics.checkNotNullExpressionValue(r5, "it.uid");
            r0.i(r5.longValue());
            Long r7 = r6.effective_ts;
            Intrinsics.checkNotNullExpressionValue(r7, "it.effective_ts");
            long r8 = r7.longValue();
            Long r9 = r6.ts;
            Intrinsics.checkNotNullExpressionValue(r9, "it.ts");
            r0.g(r8, r9.longValue());
            return r0;
        L4:
            return null;
        }
    }

    static {
        j = new a(null);
    }

    public b(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "familyId");
        Intrinsics.checkNotNullParameter(r3, "bagId");
        this.a = r2;
        this.b = r3;
    }

    public final long a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    public final int c() {
        long r4 = 1000;
        if (this.i >= (System.currentTimeMillis() / r4)) goto L6;
        return 0;
    L6:
        return (int) (this.i - (System.currentTimeMillis() / r4));
    }

    @NotNull
    public final String d() {
        return this.a;
    }

    public final boolean e() {
        return this.f;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof b) == true) goto L8;
        return false;
    L8:
        b r6 = (b) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final long f() {
        return this.d;
    }

    public final void g(long r5, long r7) {
        this.g = r5;
        this.h = r7;
        this.i = (System.currentTimeMillis() / ((long) 1000)) + (r5 - r7);
    }

    public final void h(long r1) {
        this.c = r1;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final void i(long r1) {
        this.e = r1;
    }

    public final void j(long r1) {
        this.g = r1;
    }

    public final void k(boolean r1) {
        this.f = r1;
    }

    public final void l(long r1) {
        this.i = r1;
    }

    public final void m(long r1) {
        this.d = r1;
    }

    public final void n(long r1) {
        this.h = r1;
    }

    @NotNull
    public String toString() {
        return "FamilyLuckyBagActivity(familyId=" + this.a + ", bagId=" + this.b + ')';
    }
}
