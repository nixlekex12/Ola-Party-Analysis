package com.yy.hiyo.wallet.ad.v3;

import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.matrix.advert.api.admin.AdSceneType;
import net.matrix.advert.api.admin.CacheTimingType;
import net.matrix.advert.api.mgr.AdLocationStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    public static final C2450a n = null;
    private final int a;

    @NotNull
    private final e b;
    private final int c;

    @NotNull
    private final String d;
    private int e;

    @NotNull
    private List<d> f;

    @NotNull
    private final String g;
    private final long h;
    private final long i;
    private final int j;
    private final int k;
    private final boolean l;
    private final int m;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.ad.v3.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C2450a {
        private C2450a() {
        }

        public /* synthetic */ C2450a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final a a(int r18) {
            return new a(r18, new e(0, 0), 0, "", AdLocationStatus.AdLocationStatusNoShow.getValue(), r.m(), "", 0, 0, 0, CacheTimingType.CacheTimingTypeNone.getValue(), true, AdSceneType.AdSceneTypeAll.getValue());
        }
    }

    static {
        n = new C2450a(null);
    }

    public a(int r7, @NotNull e r8, int r9, @NotNull String r10, int r11, @NotNull List<d> r12, @NotNull String r13, long r14, long r16, int r18, int r19, boolean r20, int r21) {
        Intrinsics.checkNotNullParameter(r8, "limitConfig");
        Intrinsics.checkNotNullParameter(r10, "configVersion");
        Intrinsics.checkNotNullParameter(r12, "adList");
        Intrinsics.checkNotNullParameter(r13, "contentUrl");
        this.a = r7;
        this.b = r8;
        this.c = r9;
        this.d = r10;
        this.e = r11;
        this.f = r12;
        this.g = r13;
        this.h = r14;
        this.i = r16;
        this.j = r18;
        this.k = r19;
        this.l = r20;
        this.m = r21;
    }

    public final int a() {
        return this.j;
    }

    public final long b() {
        return this.h;
    }

    @NotNull
    public final List<d> c() {
        return this.f;
    }

    public final int d() {
        return this.c;
    }

    public final int e() {
        return this.k;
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
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L24;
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
        if (this.j == r9.j) goto L39;
        return false;
    L39:
        if (this.k == r9.k) goto L42;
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

    @NotNull
    public final String f() {
        return this.d;
    }

    @NotNull
    public final String g() {
        return this.g;
    }

    @NotNull
    public final e h() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [int] */
    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    public int hashCode() {
        int r0 = ((((((((((((((((((((this.a * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d.hashCode()) * 31) + this.e) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.h)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.i)) * 31) + this.j) * 31) + this.k) * 31;
        boolean r1 = this.l;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return ((r0 + r2) * 31) + this.m;
    }

    public final int i() {
        return this.a;
    }

    public final int j() {
        return this.m;
    }

    public final int k() {
        return this.e;
    }

    public final long l() {
        return this.i;
    }

    public final boolean m() {
        return this.l;
    }

    public final boolean n() {
        if (this.e != AdLocationStatus.AdLocationStatusNoShow.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean o() {
        if (this.e != AdLocationStatus.AdLocationStatusOK.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    public final void p(@NotNull List<d> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void q(int r1) {
        this.e = r1;
    }

    @NotNull
    public String toString() {
        return "AdConfigBeanV3(localAdId=" + this.a + ", limitConfig=" + this.b + ", cacheNum=" + this.c + ", configVersion=" + this.d + ", status=" + this.e + ", adList=" + this.f + ", contentUrl=" + this.g + ", adGroupId=" + this.h + ", strategyId=" + this.i + ", adContentType=" + this.j + ", cacheTimingType=" + this.k + ", isAdFree=" + this.l + ", sceneType=" + this.m + ')';
    }
}
