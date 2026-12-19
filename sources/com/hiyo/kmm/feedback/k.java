package com.hiyo.kmm.feedback;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class k {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;

    @NotNull
    private final List<String> f;

    @Nullable
    private final Long g;
    private final long h;
    private final long i;

    @NotNull
    private final String j;

    @Nullable
    private final f k;
    private final boolean l;
    private final boolean m;

    @NotNull
    private final String n;

    @NotNull
    private final String o;

    @NotNull
    private final String p;

    @Metadata
    public static final class a {

        @NotNull
        private String a;

        @NotNull
        private String b;

        @NotNull
        private String c;

        @NotNull
        private String d;

        @NotNull
        private String e;

        @NotNull
        private List<String> f;

        @Nullable
        private Long g;
        private long h;
        private long i;

        @NotNull
        private String j;

        @Nullable
        private f k;
        private boolean l;
        private boolean m;

        @NotNull
        private String n;

        @NotNull
        private String o;

        public a() {
            this.a = "";
            this.b = "";
            this.c = "";
            this.d = "";
            this.e = "";
            this.f = r.m();
            this.j = "";
            this.n = "";
            this.o = "";
        }

        @NotNull
        public final a a(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.f = r2;
            return this;
        }

        @NotNull
        public final a b(boolean r1) {
            this.m = r1;
            return this;
        }

        @NotNull
        public final a c(boolean r1) {
            this.l = r1;
            return this;
        }

        @NotNull
        public final k d() {
            return new k(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o);
        }

        @NotNull
        public final a e(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.b = r2;
            return this;
        }

        @NotNull
        public final a f(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.a = r2;
            return this;
        }

        @NotNull
        public final a g(@NotNull f r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.k = r2;
            return this;
        }

        @NotNull
        public final a h(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.d = r2;
            return this;
        }

        @NotNull
        public final a i(long r1) {
            this.i = r1;
            return this;
        }

        @NotNull
        public final a j(long r1) {
            this.h = r1;
            return this;
        }

        @NotNull
        public final a k(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.j = r2;
            return this;
        }

        @NotNull
        public final a l(long r1) {
            this.g = Long.valueOf(r1);
            return this;
        }

        @NotNull
        public final a m(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.c = r2;
            return this;
        }

        @NotNull
        public final a n(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.e = r2;
            return this;
        }
    }

    public k(@NotNull String r12, @NotNull String r13, @NotNull String r14, @NotNull String r15, @NotNull String r16, @NotNull List<String> r17, @Nullable Long r18, long r19, long r21, @NotNull String r23, @Nullable f r24, boolean r25, boolean r26, @NotNull String r27, @NotNull String r28) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r13, "contactInfo");
        Intrinsics.checkNotNullParameter(r14, "uid");
        Intrinsics.checkNotNullParameter(r15, "imagePath");
        Intrinsics.checkNotNullParameter(r16, "videoPath");
        Intrinsics.checkNotNullParameter(r17, "additionalFileList");
        Intrinsics.checkNotNullParameter(r23, "marketChannel");
        Intrinsics.checkNotNullParameter(r27, "hdid");
        Intrinsics.checkNotNullParameter(r28, "networkType");
        this.a = r12;
        this.b = r13;
        this.c = r14;
        this.d = r15;
        this.e = r16;
        this.f = r17;
        this.g = r18;
        this.h = r19;
        this.i = r21;
        this.j = r23;
        this.k = r24;
        this.l = r25;
        this.m = r26;
        this.n = r27;
        this.o = r28;
        this.p = com.hiyo.kmm.feedback.internal.bridge.h.a.a();
    }

    @NotNull
    public final List<String> a() {
        return this.f;
    }

    public final boolean b() {
        return this.m;
    }

    public final boolean c() {
        return this.l;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    @NotNull
    public final String e() {
        return this.a;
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
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r9.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r9.f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r9.g) == true) goto L30;
        return false;
    L30:
        if (this.h == r9.h) goto L33;
        return false;
    L33:
        if (this.i == r9.i) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.j, r9.j) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.k, r9.k) == true) goto L42;
        return false;
    L42:
        if (this.l == r9.l) goto L45;
        return false;
    L45:
        if (this.m == r9.m) goto L48;
        return false;
    L48:
        if (Intrinsics.c(this.n, r9.n) == true) goto L51;
        return false;
    L51:
        if (Intrinsics.c(this.o, r9.o) == true) goto L53;
        return false;
    L53:
        return true;
    }

    @Nullable
    public final f f() {
        return this.k;
    }

    @NotNull
    public final String g() {
        return this.n;
    }

    @NotNull
    public final String h() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [int] */
    /* JADX WARN: Type inference failed for: r0v25, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19, types: [int] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        int r0 = ((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31;
        Long r1 = this.g;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (((((((r0 + r3) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.h)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.i)) * 31) + this.j.hashCode()) * 31;
        f r5 = this.k;
        if (r5 == null) goto L10;
        r2 = r5.hashCode();
    L10:
        int r6 = (r4 + r2) * 31;
        boolean r7 = this.l;
        ?? r8 = 1;
        ?? r9 = r7;
        if (r7 == false) goto L13;
        r9 = 1;
    L13:
        int r10 = (r6 + r9) * 31;
        boolean r11 = this.m;
        if (r11 == true) goto L18;
        r8 = r11;
    L18:
        return ((((r10 + r8) * 31) + this.n.hashCode()) * 31) + this.o.hashCode();
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    public final long i() {
        return this.i;
    }

    public final long j() {
        return this.h;
    }

    @NotNull
    public final String k() {
        return this.j;
    }

    @Nullable
    public final Long l() {
        return this.g;
    }

    @NotNull
    public final String m() {
        return this.o;
    }

    @NotNull
    public final String n() {
        return this.c;
    }

    @NotNull
    public final String o() {
        return this.p;
    }

    @NotNull
    public final String p() {
        return this.e;
    }

    @NotNull
    public String toString() {
        return "FeedbackParams(content=" + this.a + ", contactInfo=" + this.b + ", uid=" + this.c + ", imagePath=" + this.d + ", videoPath=" + this.e + ", additionalFileList=" + this.f + ", maxZipBytes=" + this.g + ", logStartTime=" + this.h + ", logEndTime=" + this.i + ", marketChannel=" + this.j + ", eventListener=" + this.k + ", asyncUploadZip=" + this.l + ", allowReduceZip=" + this.m + ", hdid=" + this.n + ", networkType=" + this.o + ')';
    }
}
