package com.joyy.hagorpc;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class r {

    @NotNull
    private final String a;
    private final long b;
    private final long c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;
    private final int f;
    private final long g;
    private final long h;
    private final int i;
    private final long j;
    private final boolean k;

    @NotNull
    private final String l;

    public r(@Nullable r r22, @NotNull String r23) {
        Intrinsics.checkNotNullParameter(r23, "lifeCycleTrace");
        String r1 = "";
        if (r22 == null) goto L8;
        String r2 = r22.a;
        if (r2 == null) goto L8;
        String r3 = r2;
    L9:
        long r4 = 0;
        if (r22 == null) goto L12;
        long r6 = r22.b;
    L13:
        if (r22 == null) goto L15;
        long r8 = r22.c;
    L16:
        if (r22 == null) goto L21;
        String r5 = r22.d;
        if (r5 == null) goto L21;
        String r10 = r5;
    L22:
        if (r22 == null) goto L28;
        String r7 = r22.e;
        if (r7 == null) goto L28;
        r1 = r7;
    L28:
        if (r22 == null) goto L30;
        int r11 = r22.f;
    L31:
        if (r22 == null) goto L33;
        long r12 = r22.g;
    L34:
        if (r22 == null) goto L36;
        r4 = r22.h;
    L36:
        long r16 = r4;
        if (r22 == null) goto L39;
        int r18 = r22.i;
    L40:
        if (r22 == null) goto L42;
        long r9 = r22.j;
    L43:
        long r19 = r9;
        if (r22 == null) goto L46;
        boolean r0 = r22.k;
    L47:
        this(r3, r6, r8, r10, r1, r11, r12, r16, r18, r19, r0, r23);
        return;
    L46:
        r0 = false;
        goto L47
    L42:
        r9 = -1;
        goto L43
    L39:
        r18 = 0;
        goto L40
    L33:
        r12 = 0;
        goto L34
    L30:
        r11 = 0;
    L21:
        r10 = "";
        goto L22
    L15:
        r8 = 0;
        goto L16
    L12:
        r6 = 0;
    L8:
        r3 = "";
        goto L9
    }

    public r(@NotNull String r8, long r9, long r11, @NotNull String r13, @NotNull String r14, int r15, long r16, long r18, int r20, long r21, boolean r23, @NotNull String r24) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r13, "sname");
        Intrinsics.checkNotNullParameter(r14, "method");
        Intrinsics.checkNotNullParameter(r24, "lifeCycleTrace");
        this.a = r8;
        this.b = r9;
        this.c = r11;
        this.d = r13;
        this.e = r14;
        this.f = r15;
        this.g = r16;
        this.h = r18;
        this.i = r20;
        this.j = r21;
        this.k = r23;
        this.l = r24;
    }

    @NotNull
    public final String a() {
        return this.l;
    }

    @NotNull
    public final String b() {
        return this.e;
    }

    public final long c() {
        return this.g;
    }

    public final int d() {
        return this.i;
    }

    public final long e() {
        return this.h;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof r) == true) goto L8;
        return false;
    L8:
        r r9 = (r) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r9.e) == true) goto L24;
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
        if (this.j == r9.j) goto L39;
        return false;
    L39:
        if (this.k == r9.k) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.l, r9.l) == true) goto L44;
        return false;
    L44:
        return true;
    }

    public final long f() {
        return this.c;
    }

    @NotNull
    public final String g() {
        return this.d;
    }

    public final int h() {
        return this.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [int] */
    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    public int hashCode() {
        int r0 = ((((((((((((((((((this.a.hashCode() * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.g)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.h)) * 31) + this.i) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.j)) * 31;
        boolean r1 = this.k;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return ((r0 + r2) * 31) + this.l.hashCode();
    }

    @NotNull
    public final String i() {
        return this.a;
    }

    public final boolean j() {
        return this.k;
    }

    public final long k() {
        return this.j;
    }

    @NotNull
    public String toString() {
        return "RPCCallRequest(url='" + this.a + "', oldSeqId=" + this.b + ", seqId=" + this.c + ", sname='" + this.d + "', method='" + this.e + "', uri=" + this.f + ", requestLength=" + this.g + ", sendTimestamp=" + this.h + ", retryTimes=" + this.i + ", wsQueueSize=" + this.j + ", useHttp=" + this.k + ", lifeCycleTrace='" + this.l + "')";
    }
}
