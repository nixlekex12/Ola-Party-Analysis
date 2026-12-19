package com.platform.riskcontrol.sdk.core.net;

import com.google.protobuf.m0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface a {

    /* JADX INFO: renamed from: com.platform.riskcontrol.sdk.core.net.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0603a {

        @NotNull
        private final String a;

        @Nullable
        private final m0 b;

        @Nullable
        private final Map<String, String> c;
        private final long d;
        private final long e;
        private final long f;

        /* JADX INFO: renamed from: com.platform.riskcontrol.sdk.core.net.a$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C0604a {

            @NotNull
            private final String a;

            @Nullable
            private m0 b;

            @Nullable
            private Map<String, String> c;
            private long d;
            private long e;
            private long f;

            public C0604a(@NotNull String r2) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
                this.a = r2;
            }

            @NotNull
            public final C0603a a() {
                return new C0603a(this.a, this.b, this.c, this.d, this.e, this.f);
            }

            @NotNull
            public final C0604a b(long r1) {
                this.d = r1;
                return this;
            }

            @NotNull
            public final C0604a c(@Nullable Map<String, String> r1) {
                this.c = r1;
                return this;
            }

            @NotNull
            public final C0604a d(@Nullable m0 r1) {
                this.b = r1;
                return this;
            }

            @NotNull
            public final C0604a e(long r1) {
                this.e = r1;
                return this;
            }

            @NotNull
            public final C0604a f(long r1) {
                this.f = r1;
                return this;
            }
        }

        public C0603a(@NotNull String r2, @Nullable m0 r3, @Nullable Map<String, String> r4, long r5, long r7, long r9) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r7;
            this.f = r9;
        }

        public final long a() {
            return this.d;
        }

        @Nullable
        public final Map<String, String> b() {
            return this.c;
        }

        @Nullable
        public final m0 c() {
            return this.b;
        }

        public final long d() {
            return this.e;
        }

        @NotNull
        public final String e() {
            return this.a;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof C0603a) == true) goto L8;
            return false;
        L8:
            C0603a r9 = (C0603a) r8;
            if (Intrinsics.c(this.a, r9.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r9.b) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r9.c) == true) goto L18;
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

        public int hashCode() {
            int r0 = this.a.hashCode() * 31;
            m0 r1 = this.b;
            int r2 = 0;
            if (r1 != null) goto L5;
            int r3 = 0;
        L6:
            int r4 = (r0 + r3) * 31;
            Map<String, String> r5 = this.c;
            if (r5 == null) goto L11;
            r2 = r5.hashCode();
        L11:
            return ((((((r4 + r2) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.f);
        L5:
            r3 = r1.hashCode();
            goto L6
        }

        @NotNull
        public String toString() {
            return "Request(url=" + this.a + ", message=" + this.b + ", header=" + this.c + ", connectTimeout=" + this.d + ", readTimeout=" + this.e + ", writeTimeout=" + this.f + ')';
        }
    }

    @Metadata
    public static final class b {
        private final int a;

        @NotNull
        private final byte[] b;

        public b(int r2, @NotNull byte[] r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            this.a = r2;
            this.b = r3;
        }

        @NotNull
        public final byte[] a() {
            return this.b;
        }

        public final int b() {
            return this.a;
        }
    }

    @NotNull
    b a(@NotNull C0603a r1) throws Exception;
}
