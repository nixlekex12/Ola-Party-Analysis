package com.joyy.hagorpc;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface i {

    @Metadata
    public static final class a {

        @NotNull
        private final String a;

        @NotNull
        private final String b;
        private final boolean c;
        private final boolean d;
        private final int e;

        public a(@NotNull String r2, @NotNull String r3, boolean r4, boolean r5, int r6) {
            Intrinsics.checkNotNullParameter(r2, "sName");
            Intrinsics.checkNotNullParameter(r3, "method");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        public final int a() {
            return this.e;
        }

        public final boolean b() {
            return this.c;
        }

        @NotNull
        public final String c() {
            return this.b;
        }

        @NotNull
        public final String d() {
            return this.a;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L15;
            return false;
        L15:
            if (this.c == r6.c) goto L18;
            return false;
        L18:
            if (this.d == r6.d) goto L21;
            return false;
        L21:
            if (this.e == r6.e) goto L23;
            return false;
        L23:
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2 */
        public int hashCode() {
            int r0 = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
            boolean r1 = this.c;
            ?? r2 = 1;
            ?? r3 = r1;
            if (r1 == false) goto L5;
            r3 = 1;
        L5:
            int r4 = (r0 + r3) * 31;
            boolean r5 = this.d;
            if (r5 == true) goto L10;
            r2 = r5;
        L10:
            return ((r4 + r2) * 31) + this.e;
        }

        @NotNull
        public String toString() {
            return "DispatchCondition(sName='" + this.a + "', method='" + this.b + "', expectUseHttp=" + this.c + ", needToken=" + this.d + ", currentWsCount=" + this.e + ')';
        }
    }

    @Metadata
    public static final class b {
        private final boolean a;
        private final boolean b;

        public b(boolean r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        public final boolean a() {
            return this.a;
        }

        public final boolean b() {
            return this.b;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L14;
            return false;
        L14:
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        public int hashCode() {
            boolean r0 = this.a;
            ?? r1 = 1;
            ?? r2 = r0;
            if (r0 == false) goto L5;
            r2 = 1;
        L5:
            int r3 = r2 * 31;
            boolean r4 = this.b;
            if (r4 == true) goto L10;
            r1 = r4;
        L10:
            return r3 + r1;
        }

        @NotNull
        public String toString() {
            return "DispatchResult(useHttp=" + this.a + ", useWaitTimeout=" + this.b + ')';
        }
    }

    @Metadata
    public static final class c {
        private final boolean a;

        @Nullable
        private final Map<String, String> b;
        private final long c;
        private final long d;

        @Nullable
        private final String e;

        public c(boolean r1, @Nullable Map<String, String> r2, long r3, long r5, @Nullable String r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r5;
            this.e = r7;
        }

        @Nullable
        public final Map<String, String> a() {
            return this.b;
        }

        @Nullable
        public final String b() {
            return this.e;
        }

        public final long c() {
            return this.d;
        }

        public final long d() {
            return this.c;
        }

        public final boolean e() {
            return this.a;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof c) == true) goto L8;
            return false;
        L8:
            c r9 = (c) r8;
            if (this.a == r9.a) goto L12;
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
            if (Intrinsics.c(this.e, r9.e) == true) goto L23;
            return false;
        L23:
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v11 */
        public int hashCode() {
            boolean r0 = this.a;
            ?? r1 = r0;
            if (r0 == false) goto L5;
            r1 = 1;
        L5:
            int r2 = r1 * 31;
            Map<String, String> r3 = this.b;
            int r4 = 0;
            if (r3 != null) goto L8;
            int r5 = 0;
        L9:
            int r6 = (((((r2 + r5) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31;
            String r7 = this.e;
            if (r7 == null) goto L14;
            r4 = r7.hashCode();
        L14:
            return r6 + r4;
        L8:
            r5 = r3.hashCode();
            goto L9
        }

        @NotNull
        public String toString() {
            return "HeartbeatInfo(useOldOnline=" + this.a + ", onlineBizMap=" + this.b + ", requestTimeout=" + this.c + ", pongTimeout=" + this.d + ", playingGame=" + this.e + ')';
        }
    }

    @Nullable
    String a();

    @Nullable
    String b();

    @Nullable
    b c(@NotNull a r1);

    @Nullable
    Map<String, String> d(@NotNull String r1, boolean r2);

    @Nullable
    String e();

    @NotNull
    c f(@Nullable Integer r1);

    @Nullable
    String g();

    boolean h(@NotNull String r1);

    @Nullable
    String token();

    @Nullable
    String uid();
}
