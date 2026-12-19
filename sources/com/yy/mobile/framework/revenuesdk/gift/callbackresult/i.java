package com.yy.mobile.framework.revenuesdk.gift.callbackresult;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class i {
    private final int a;

    @NotNull
    private final String b;

    @NotNull
    private final List<a> c;

    @Metadata
    public static final class a {
        private final int a;

        @NotNull
        private final b b;

        public a(int r2, @NotNull b r3) {
            Intrinsics.checkNotNullParameter(r3, "resource");
            this.a = r2;
            this.b = r3;
        }

        public final int a() {
            return this.a;
        }

        @NotNull
        public final b b() {
            return this.b;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            return (this.a * 31) + this.b.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropsResource(propsId=" + this.a + ", resource=" + this.b + ')';
        }
    }

    @Metadata
    public static final class b {
        private final long a;

        public b(long r1) {
            this.a = r1;
        }

        public final long a() {
            return this.a;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof b) == true) goto L9;
            return false;
        L9:
            if (this.a == ((b) r8).a) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return androidx.privacysandbox.ads.adservices.adselection.b.a(this.a);
        }

        @NotNull
        public String toString() {
            return "Resource(cornerExpiryTime=" + this.a + ')';
        }
    }

    public i(int r2, @NotNull String r3, @NotNull List<a> r4) {
        Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r4, "propsResourceList");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final List<a> a() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof i) == true) goto L8;
        return false;
    L8:
        i r6 = (i) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "PropsDynamicResourceResult(result=" + this.a + ", message=" + this.b + ", propsResourceList=" + this.c + ')';
    }
}
