package com.yy.hiyo.pk.base.audio.bean;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.roompk.CatchUpFailNotify;
import net.ihago.channel.srv.roompk.CatchUpNotify;
import net.ihago.channel.srv.roompk.CatchUpSuccessNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    @NotNull
    public static final a h = null;

    @NotNull
    private final String a;

    @NotNull
    private final String b;
    private long c;
    private long d;
    private long e;

    @Nullable
    private Map<String, String> f;
    private final int g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final k a(@NotNull CatchUpFailNotify r13) {
            Intrinsics.checkNotNullParameter(r13, "notify");
            String r2 = r13.cid;
            Intrinsics.checkNotNullExpressionValue(r2, "notify.cid");
            return new k(r2, "", 0, 0, -1, null, 3);
        }

        @NotNull
        public final k b(@NotNull CatchUpNotify r13) {
            Intrinsics.checkNotNullParameter(r13, "notify");
            String r2 = r13.cid;
            Intrinsics.checkNotNullExpressionValue(r2, "notify.cid");
            String r3 = r13.catch_up_id;
            Intrinsics.checkNotNullExpressionValue(r3, "notify.catch_up_id");
            Long r1 = r13.percent;
            Intrinsics.checkNotNullExpressionValue(r1, "notify.percent");
            long r4 = r1.longValue();
            Long r5 = r13.seconds;
            Intrinsics.checkNotNullExpressionValue(r5, "notify.seconds");
            long r6 = r5.longValue();
            Long r7 = r13.danger_seat;
            Intrinsics.checkNotNullExpressionValue(r7, "notify.danger_seat");
            return new k(r2, r3, r4, r6, r7.longValue(), r13.tips, 1);
        }

        @NotNull
        public final k c(@NotNull CatchUpSuccessNotify r13) {
            Intrinsics.checkNotNullParameter(r13, "notify");
            String r2 = r13.cid;
            Intrinsics.checkNotNullExpressionValue(r2, "notify.cid");
            return new k(r2, "", 0, 0, -1, null, 2);
        }
    }

    static {
        h = new a(null);
    }

    public k(@NotNull String r2, @NotNull String r3, long r4, long r6, long r8, @Nullable Map<String, String> r10, int r11) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "id");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
        this.e = r8;
        this.f = r10;
        this.g = r11;
    }

    public /* synthetic */ k(String r13, String r14, long r15, long r17, long r19, Map r21, int r22, int r23, DefaultConstructorMarker r24) {
        if ((r23 & 32) == 0) goto L5;
        Map r10 = null;
    L7:
        if ((r23 & 64) == 0) goto L9;
        int r11 = 1;
    L10:
        this(r13, r14, r15, r17, r19, r10, r11);
        return;
    L9:
        r11 = r22;
        goto L10
    L5:
        r10 = r21;
        goto L7
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final long b() {
        return this.e;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public final long d() {
        return this.c;
    }

    public final long e() {
        return this.d;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof k) == true) goto L8;
        return false;
    L8:
        k r9 = (k) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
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
        if (Intrinsics.c(this.f, r9.f) == true) goto L27;
        return false;
    L27:
        if (this.g == r9.g) goto L29;
        return false;
    L29:
        return true;
    }

    @Nullable
    public final Map<String, String> f() {
        return this.f;
    }

    public final int g() {
        return this.g;
    }

    public final void h(long r1) {
        this.e = r1;
    }

    public int hashCode() {
        int r0 = ((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e)) * 31;
        Map<String, String> r1 = this.f;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return ((r0 + r2) * 31) + this.g;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "PkSeatAlert(cid=" + this.a + ", id=" + this.b + ", percent=" + this.c + ", seconds=" + this.d + ", dangerSeat=" + this.e + ", tips=" + this.f + ", type=" + this.g + ')';
    }
}
