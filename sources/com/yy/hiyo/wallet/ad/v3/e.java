package com.yy.hiyo.wallet.ad.v3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.matrix.advert.api.mgr.AdLimitation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class e {

    @NotNull
    public static final a c = null;
    private final long a;
    private final long b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final e a(@NotNull AdLimitation r8) {
            Intrinsics.checkNotNullParameter(r8, "<this>");
            Long r1 = r8.daily_limit;
            Intrinsics.checkNotNullExpressionValue(r1, "daily_limit");
            return new e(r1.longValue(), r8.interval.longValue() * ((long) 1000));
        }
    }

    static {
        c = new a(null);
    }

    public e(long r1, long r3) {
        this.a = r1;
        this.b = r3;
    }

    public final long a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof e) == true) goto L8;
        return false;
    L8:
        e r9 = (e) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b);
    }

    @NotNull
    public String toString() {
        return "AdLimitConfig(dayLimit=" + this.a + ", interval=" + this.b + ')';
    }
}
