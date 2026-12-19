package com.yy.hiyo.gamelist.base.service.gamegrowth;

import com.yy.appbase.kvo.UserInfoKS;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.game.api.growthtask.GetActBannerRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final C1873a h = null;
    private final boolean a;

    @NotNull
    private final String b;
    private final long c;
    private final long d;

    @NotNull
    private final String e;
    private final int f;

    @Nullable
    private UserInfoKS g;

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.base.service.gamegrowth.a$a, reason: collision with other inner class name */
    public static final class C1873a {
        private C1873a() {
        }

        public /* synthetic */ C1873a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final a a(@NotNull GetActBannerRes r14) {
            Intrinsics.checkNotNullParameter(r14, "resp");
            boolean r2 = !r14.no_permission.booleanValue();
            String r3 = r14.act_url;
            Intrinsics.checkNotNullExpressionValue(r3, "resp.act_url");
            Long r1 = r14.next_grade_experience;
            Intrinsics.checkNotNullExpressionValue(r1, "resp.next_grade_experience");
            long r4 = r1.longValue();
            Long r5 = r14.current_experience;
            Intrinsics.checkNotNullExpressionValue(r5, "resp.current_experience");
            long r6 = r5.longValue();
            String r8 = r14.medal_icon;
            Intrinsics.checkNotNullExpressionValue(r8, "resp.medal_icon");
            Integer r15 = r14.grade;
            Intrinsics.checkNotNullExpressionValue(r15, "resp.grade");
            return new a(r2, r3, r4, r6, r8, r15.intValue(), null, 64, null);
        }
    }

    static {
        h = new C1873a(null);
    }

    public a(boolean r2, @NotNull String r3, long r4, long r6, @NotNull String r8, int r9, @Nullable UserInfoKS r10) {
        Intrinsics.checkNotNullParameter(r3, "webUrl");
        Intrinsics.checkNotNullParameter(r8, "levelIcon");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
        this.e = r8;
        this.f = r9;
        this.g = r10;
    }

    public /* synthetic */ a(boolean r12, String r13, long r14, long r16, String r18, int r19, UserInfoKS r20, int r21, DefaultConstructorMarker r22) {
        if ((r21 & 64) == 0) goto L5;
        UserInfoKS r10 = null;
    L6:
        this(r12, r13, r14, r16, r18, r19, r10);
        return;
    L5:
        r10 = r20;
        goto L6
    }

    public final long a() {
        return this.d;
    }

    public final int b() {
        return this.f;
    }

    @NotNull
    public final String c() {
        return this.e;
    }

    public final long d() {
        return this.c;
    }

    @Nullable
    public final UserInfoKS e() {
        return this.g;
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
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r9.e) == true) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r9.g) == true) goto L29;
        return false;
    L29:
        return true;
    }

    @NotNull
    public final String f() {
        return this.b;
    }

    public final boolean g() {
        return this.a;
    }

    public final void h(@Nullable UserInfoKS r1) {
        this.g = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    public int hashCode() {
        boolean r0 = this.a;
        ?? r1 = r0;
        if (r0 == false) goto L5;
        r1 = 1;
    L5:
        int r2 = ((((((((((r1 * 31) + this.b.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + this.e.hashCode()) * 31) + this.f) * 31;
        UserInfoKS r3 = this.g;
        if (r3 != null) goto L8;
        int r4 = 0;
    L10:
        return r2 + r4;
    L8:
        r4 = r3.hashCode();
        goto L10
    }

    @NotNull
    public String toString() {
        return "GameGrowthInfo(isShowEntry=" + this.a + ", webUrl=" + this.b + ", nexExp=" + this.c + ", currentExp=" + this.d + ", levelIcon=" + this.e + ", grade=" + this.f + ", selfUInfo=" + this.g + ')';
    }
}
