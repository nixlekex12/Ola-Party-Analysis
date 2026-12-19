package com.yy.hiyo.im.session.friend.bean;

import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.recommend.bean.d;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    private final long a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;
    private final int d;

    @NotNull
    private final String e;

    @NotNull
    private final String f;
    private final long g;
    private final boolean h;
    private final int i;
    private final int j;

    @Nullable
    private UserOnlineDBBean k;
    private final boolean l;
    private final boolean m;

    @Nullable
    private d n;

    public a(long r8, @NotNull String r10, @NotNull String r11, int r12, @NotNull String r13, @NotNull String r14, long r15, boolean r17, int r18, int r19, @Nullable UserOnlineDBBean r20, boolean r21, boolean r22) {
        Intrinsics.checkNotNullParameter(r10, "nick");
        Intrinsics.checkNotNullParameter(r11, "avatar");
        Intrinsics.checkNotNullParameter(r13, "birthday");
        Intrinsics.checkNotNullParameter(r14, "city");
        this.a = r8;
        this.b = r10;
        this.c = r11;
        this.d = r12;
        this.e = r13;
        this.f = r14;
        this.g = r15;
        this.h = r17;
        this.i = r18;
        this.j = r19;
        this.k = r20;
        this.l = r21;
        this.m = r22;
    }

    public final int a() {
        return this.i;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    @Nullable
    public final d c() {
        return this.n;
    }

    @NotNull
    public final String d() {
        return this.f;
    }

    public final boolean e() {
        return this.m;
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
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r9.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r9.f) == true) goto L27;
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
        if (Intrinsics.c(this.k, r9.k) == true) goto L42;
        return false;
    L42:
        if (this.l == r9.l) goto L45;
        return false;
    L45:
        if (this.m == r9.m) goto L47;
        return false;
    L47:
        return true;
    }

    public final boolean f() {
        return this.l;
    }

    @NotNull
    public final String g() {
        return this.b;
    }

    public final int h() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r0v23, types: [int] */
    /* JADX WARN: Type inference failed for: r0v25, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19, types: [int] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int r0 = ((((((((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.g)) * 31;
        boolean r1 = this.h;
        ?? r2 = 1;
        ?? r3 = r1;
        if (r1 == false) goto L5;
        r3 = 1;
    L5:
        int r4 = (((((r0 + r3) * 31) + this.i) * 31) + this.j) * 31;
        UserOnlineDBBean r5 = this.k;
        if (r5 != null) goto L8;
        int r6 = 0;
    L9:
        int r7 = (r4 + r6) * 31;
        boolean r8 = this.l;
        ?? r9 = r8;
        if (r8 == false) goto L12;
        r9 = 1;
    L12:
        int r10 = (r7 + r9) * 31;
        boolean r11 = this.m;
        if (r11 == true) goto L17;
        r2 = r11;
    L17:
        return r10 + r2;
    L8:
        r6 = r5.hashCode();
        goto L9
    }

    public final long i() {
        return this.a;
    }

    @Nullable
    public final UserOnlineDBBean j() {
        return this.k;
    }

    public final boolean k() {
        return this.h;
    }

    public final void l(@Nullable d r1) {
        this.n = r1;
    }

    public final void m(@Nullable UserOnlineDBBean r1) {
        this.k = r1;
    }

    @NotNull
    public String toString() {
        return "MemberRelationItem(uid=" + this.a + ", nick=" + this.b + ", avatar=" + this.c + ", sex=" + this.d + ", birthday=" + this.e + ", city=" + this.f + ", ts=" + this.g + ", isNew=" + this.h + ", age=" + this.i + ", userFrom=" + this.j + ", userOnlineStatus=" + this.k + ", hideSex=" + this.l + ", hideBirthday=" + this.m + ')';
    }
}
