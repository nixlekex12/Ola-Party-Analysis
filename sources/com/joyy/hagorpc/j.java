package com.joyy.hagorpc;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface j {

    @Metadata
    public static final class a {

        @NotNull
        private final String a;
        private final int b;

        @Nullable
        private final String c;
        private final boolean d;
        private final boolean e;
        private final int f;
        private final long g;
        private final long h;
        private final long i;

        @Nullable
        private final Throwable j;

        public a(@NotNull String r2, int r3, @Nullable String r4, boolean r5, boolean r6, int r7, long r8, long r10, long r12, @Nullable Throwable r14) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r8;
            this.h = r10;
            this.i = r12;
            this.j = r14;
        }

        public final int a() {
            return this.b;
        }

        public final int b() {
            return this.f;
        }

        public final long c() {
            return this.g;
        }

        public final boolean d() {
            return this.d;
        }

        @Nullable
        public final String e() {
            return this.c;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof a) == true) goto L8;
            return false;
        L8:
            a r9 = (a) r8;
            if (Intrinsics.c(this.a, r9.a) == true) goto L12;
            return false;
        L12:
            if (this.b == r9.b) goto L15;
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
            if (this.f == r9.f) goto L27;
            return false;
        L27:
            if (this.g == r9.g) goto L30;
            return false;
        L30:
            if (this.h == r9.h) goto L33;
            return false;
        L33:
            if (this.i == r9.i) goto L36;
            return false;
        L36:
            if (Intrinsics.c(this.j, r9.j) == true) goto L38;
            return false;
        L38:
            return true;
        }

        public final long f() {
            return this.i;
        }

        public final long g() {
            return this.h;
        }

        @NotNull
        public final String h() {
            return this.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v5, types: [int] */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v1, types: [int] */
        /* JADX WARN: Type inference failed for: r3v5 */
        public int hashCode() {
            int r0 = ((this.a.hashCode() * 31) + this.b) * 31;
            String r1 = this.c;
            int r2 = 0;
            if (r1 != null) goto L5;
            int r3 = 0;
        L6:
            int r4 = (r0 + r3) * 31;
            boolean r5 = this.d;
            ?? r6 = 1;
            ?? r7 = r5;
            if (r5 == false) goto L9;
            r7 = 1;
        L9:
            int r8 = (r4 + r7) * 31;
            boolean r9 = this.e;
            if (r9 == true) goto L13;
            r6 = r9;
        L13:
            int r10 = (((((((((r8 + r6) * 31) + this.f) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.g)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.h)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.i)) * 31;
            Throwable r11 = this.j;
            if (r11 == null) goto L18;
            r2 = r11.hashCode();
        L18:
            return r10 + r2;
        L5:
            r3 = r1.hashCode();
            goto L6
        }

        public final boolean i() {
            return this.e;
        }

        @NotNull
        public String toString() {
            return "ConnectEvent(url='" + this.a + "', code=" + this.b + ", reason=" + this.c + ", previousConnected=" + this.d + ", isFirst=" + this.e + ", connectTimes=" + this.f + ", consumeDuration=" + this.g + ", sessionId=" + this.h + ", sessionDuration=" + this.i + ", detailThrowable=" + this.j + ')';
        }
    }

    @Metadata
    public static final class b {
        private final long a;
        private final long b;
        private final long c;
        private final long d;
        private final long e;
        private final boolean f;

        public b(long r1, long r3, long r5, long r7, long r9, boolean r11) {
            this.a = r1;
            this.b = r3;
            this.c = r5;
            this.d = r7;
            this.e = r9;
            this.f = r11;
        }

        public final long a() {
            return this.c;
        }

        public final boolean b() {
            return this.f;
        }

        public final long c() {
            return this.a;
        }

        public final long d() {
            return this.b;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof b) == true) goto L8;
            return false;
        L8:
            b r9 = (b) r8;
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
            if (this.e == r9.e) goto L24;
            return false;
        L24:
            if (this.f == r9.f) goto L26;
            return false;
        L26:
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v11, types: [int] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v9, types: [int] */
        public int hashCode() {
            int r0 = ((((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e)) * 31;
            boolean r1 = this.f;
            ?? r2 = r1;
            if (r1 == false) goto L6;
            r2 = 1;
        L6:
            return r0 + r2;
        }

        @NotNull
        public String toString() {
            return "HeartBeatData(heartInterval=" + this.a + ", serverRealTime=" + this.b + ", clientRealTime=" + this.c + ", dispatchDuration=" + this.d + ", responseDuration=" + this.e + ", fromRetry=" + this.f + ')';
        }
    }

    void a(@NotNull r r1);

    void b(long r1, long r3);

    void c(@NotNull a r1);

    void d(@NotNull r r1);

    boolean e(@NotNull RPCCallException r1, boolean r2, @Nullable Integer r3);

    void f(@NotNull s r1, @NotNull b r2, @Nullable Integer r3);

    void g(@NotNull r r1, long r2, @NotNull Object r4, @Nullable Integer r5);

    void h(@NotNull a r1);
}
