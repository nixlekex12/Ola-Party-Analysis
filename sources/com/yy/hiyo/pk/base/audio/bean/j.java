package com.yy.hiyo.pk.base.audio.bean;

import biz.SeatUser;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.innerpk.Seat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    @NotNull
    public static final a g = null;

    @NotNull
    private SeatUser a;
    private long b;
    private long c;
    private boolean d;
    private boolean e;
    private int f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final j a(@NotNull Seat r13) {
            Intrinsics.checkNotNullParameter(r13, "seat");
            SeatUser r2 = r13.user;
            Intrinsics.checkNotNullExpressionValue(r2, "seat.user");
            Long r1 = r13.score;
            Intrinsics.checkNotNullExpressionValue(r1, "seat.score");
            long r3 = r1.longValue();
            Long r14 = r13.level;
            Intrinsics.checkNotNullExpressionValue(r14, "seat.level");
            return new j(r2, r3, r14.longValue(), false, false, 0, 16, null);
        }

        @NotNull
        public final j b(@NotNull net.ihago.channel.srv.roompk.Seat r13) {
            Intrinsics.checkNotNullParameter(r13, "seat");
            SeatUser r2 = r13.user;
            Intrinsics.checkNotNullExpressionValue(r2, "seat.user");
            Long r1 = r13.score;
            Intrinsics.checkNotNullExpressionValue(r1, "seat.score");
            long r3 = r1.longValue();
            Long r4 = r13.level;
            Intrinsics.checkNotNullExpressionValue(r4, "seat.level");
            long r5 = r4.longValue();
            Boolean r6 = r13.lose_seat;
            Intrinsics.checkNotNullExpressionValue(r6, "seat.lose_seat");
            boolean r7 = r6.booleanValue();
            Integer r14 = r13.surrender_status;
            Intrinsics.checkNotNullExpressionValue(r14, "seat.surrender_status");
            boolean r8 = false;
            return new j(r2, r3, r5, r7, r8, r14.intValue(), 16, null);
        }
    }

    static {
        g = new a(null);
    }

    public j(@NotNull SeatUser r2, long r3, long r5, boolean r7, boolean r8, int r9) {
        Intrinsics.checkNotNullParameter(r2, "user");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = r7;
        this.e = r8;
        this.f = r9;
    }

    public /* synthetic */ j(SeatUser r12, long r13, long r15, boolean r17, boolean r18, int r19, int r20, DefaultConstructorMarker r21) {
        if ((r20 & 16) == 0) goto L5;
        boolean r9 = false;
    L7:
        if ((r20 & 32) == 0) goto L9;
        int r10 = 0;
    L10:
        this(r12, r13, r15, r17, r9, r10);
        return;
    L9:
        r10 = r19;
        goto L10
    L5:
        r9 = r18;
        goto L7
    }

    public final long a() {
        return this.c;
    }

    public final long b() {
        return this.b;
    }

    public final int c() {
        return this.f;
    }

    @NotNull
    public final SeatUser d() {
        return this.a;
    }

    public final boolean e() {
        return this.d;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof j) == true) goto L8;
        return false;
    L8:
        j r9 = (j) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L26;
        return false;
    L26:
        return true;
    }

    public final boolean f() {
        return this.e;
    }

    public final void g(long r1) {
        this.c = r1;
    }

    public final void h(long r1) {
        this.b = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int r0 = ((((this.a.hashCode() * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31;
        boolean r1 = this.d;
        ?? r2 = 1;
        ?? r3 = r1;
        if (r1 == false) goto L5;
        r3 = 1;
    L5:
        int r4 = (r0 + r3) * 31;
        boolean r5 = this.e;
        if (r5 == true) goto L10;
        r2 = r5;
    L10:
        return ((r4 + r2) * 31) + this.f;
    }

    public final void i(int r1) {
        this.f = r1;
    }

    public final void j(@NotNull SeatUser r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void k(boolean r1) {
        this.e = r1;
    }

    @NotNull
    public String toString() {
        return "PkSeat(user=" + this.a + ", score=" + this.b + ", level=" + this.c + ", isLoseSeat=" + this.d + ", isWarning=" + this.e + ", surrenderState=" + this.f + ')';
    }
}
