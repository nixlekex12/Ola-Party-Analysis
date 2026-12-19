package com.yy.hiyo.channel.plugins.pickme.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.bean.m1;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.srv.makefriend.CPData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final C1617a f = null;
    private final long a;
    private final long b;
    private final long c;
    private final int d;
    private final int e;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.pickme.bean.a$a, reason: collision with other inner class name */
    public static final class C1617a {
        private C1617a() {
        }

        public /* synthetic */ C1617a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final a a(@NotNull CPData r13, @NotNull List<? extends m1> r14) {
            Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r14, "seatList");
            Iterator<? extends m1> r15 = r14.iterator();
            int r0 = 0;
            int r1 = 0;
        L4:
            if (r15.hasNext() == false) goto L19;
            m1 r2 = r15.next();
            long r3 = r2.b;
            Long r5 = r13.uid;
            if (r5 != null) goto L9;
        L11:
            long r4 = r2.b;
            Long r6 = r13.cp_uid;
            if (r6 != null) goto L15;
        L17:
            if (r0 == 0) goto L4;
            if (r1 == 0) goto L4;
        L15:
            if (r4 != r6.longValue()) goto L17;
            r1 = r2.a;
            goto L17
        L9:
            if (r3 != r5.longValue()) goto L11;
            r0 = r2.a;
        L19:
            int r10 = r0;
            if (r10 <= r1) goto L22;
            Long r7 = r13.uid;
            Intrinsics.checkNotNullExpressionValue(r7, "data.uid");
            long r8 = r7.longValue();
            Long r9 = r13.cp_uid;
            Intrinsics.checkNotNullExpressionValue(r9, "data.cp_uid");
            long r11 = r9.longValue();
            Long r16 = r13.total_cp;
            Intrinsics.checkNotNullExpressionValue(r16, "data.total_cp");
            a r12 = new a(r8, r11, r16.longValue(), r10, r1);
        L23:
            return r12;
        L22:
            Long r17 = r13.cp_uid;
            Intrinsics.checkNotNullExpressionValue(r17, "data.cp_uid");
            long r18 = r17.longValue();
            Long r19 = r13.uid;
            Intrinsics.checkNotNullExpressionValue(r19, "data.uid");
            long r20 = r19.longValue();
            Long r110 = r13.total_cp;
            Intrinsics.checkNotNullExpressionValue(r110, "data.total_cp");
            r12 = new a(r18, r20, r110.longValue(), r1, r10);
            goto L23
        }
    }

    static {
        f = new C1617a(null);
    }

    public a(long r1, long r3, long r5, int r7, int r8) {
        this.a = r1;
        this.b = r3;
        this.c = r5;
        this.d = r7;
        this.e = r8;
    }

    public final long a() {
        return this.b;
    }

    public final int b() {
        return this.e;
    }

    public final long c() {
        return this.c;
    }

    public final long d() {
        return this.a;
    }

    public final int e() {
        return this.d;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
        if (this.a == r9.a) goto L12;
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
        if (this.e == r9.e) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + this.d) * 31) + this.e;
    }

    @NotNull
    public String toString() {
        return "CPUserData(uid=" + this.a + ", cpUid=" + this.b + ", cpValue=" + this.c + ", uidSeatIndex=" + this.d + ", cpUidSeatIndex=" + this.e + ')';
    }
}
