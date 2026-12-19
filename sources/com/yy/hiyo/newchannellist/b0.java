package com.yy.hiyo.newchannellist;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 {

    @NotNull
    public static final a j = null;

    @NotNull
    private static final b0 k = null;
    private final long a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;

    @NotNull
    private final String f;

    @NotNull
    private final String g;
    private boolean h;
    private long i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final b0 a() {
            return b0.a();
        }
    }

    static {
        j = new a(null);
        k = new b0(0, null, null, null, null, null, null, 127, null);
    }

    public b0() {
        this(0, null, null, null, null, null, null, 127, null);
    }

    public b0(long r2, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.ICON);
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullParameter(r6, "backColor");
        Intrinsics.checkNotNullParameter(r7, "textColor");
        Intrinsics.checkNotNullParameter(r8, "videoBackColor");
        Intrinsics.checkNotNullParameter(r9, "videoTextColor");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
    }

    public /* synthetic */ b0(long r10, String r12, String r13, String r14, String r15, String r16, String r17, int r18, DefaultConstructorMarker r19) {
        if ((r18 & 1) == 0) goto L5;
        long r0 = 0;
    L6:
        String r3 = "";
        if ((r18 & 2) == 0) goto L9;
        String r2 = "";
    L11:
        if ((r18 & 4) == 0) goto L13;
        String r4 = "";
    L15:
        if ((r18 & 8) == 0) goto L17;
        String r5 = "";
    L19:
        if ((r18 & 16) == 0) goto L21;
        String r6 = "";
    L23:
        if ((r18 & 32) == 0) goto L25;
        String r7 = "";
    L27:
        if ((r18 & 64) != 0) goto L30;
        r3 = r17;
    L30:
        this(r0, r2, r4, r5, r6, r7, r3);
        return;
    L25:
        r7 = r16;
        goto L27
    L21:
        r6 = r15;
        goto L23
    L17:
        r5 = r14;
        goto L19
    L13:
        r4 = r13;
        goto L15
    L9:
        r2 = r12;
        goto L11
    L5:
        r0 = r10;
        goto L6
    }

    public static final /* synthetic */ b0 a() {
        return k;
    }

    @NotNull
    public final String b() {
        return this.d;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    @NotNull
    public final String d() {
        return this.c;
    }

    @NotNull
    public final String e() {
        return this.e;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof b0) == true) goto L8;
        return false;
    L8:
        b0 r9 = (b0) r8;
        if (this.a == r9.a) goto L12;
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
        if (Intrinsics.c(this.g, r9.g) == true) goto L29;
        return false;
    L29:
        return true;
    }

    @NotNull
    public final String f() {
        return this.f;
    }

    @NotNull
    public final String g() {
        return this.g;
    }

    public final long h() {
        return this.i;
    }

    public int hashCode() {
        return (((((((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode();
    }

    public final boolean i() {
        return this.h;
    }

    public final void j(boolean r1) {
        this.h = r1;
    }

    public final void k(long r1) {
        this.i = r1;
    }

    @NotNull
    public String toString() {
        return "RecReason(id=" + this.a + ", icon=" + this.b + ", msg=" + this.c + ", backColor=" + this.d + ", textColor=" + this.e + ", videoBackColor=" + this.f + ", videoTextColor=" + this.g + ')';
    }
}
