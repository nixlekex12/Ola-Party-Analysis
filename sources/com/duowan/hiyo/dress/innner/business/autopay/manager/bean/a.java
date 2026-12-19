package com.duowan.hiyo.dress.innner.business.autopay.manager.bean;

import androidx.privacysandbox.ads.adservices.adselection.b;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.renew.MgrRenewInfo;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    @NotNull
    public static final C0269a h = null;

    @NotNull
    private final String a;

    @NotNull
    private final Reward b;
    private final long c;
    private boolean d;
    private final long e;
    private final long f;

    @NotNull
    private final CommodityItem g;

    /* JADX INFO: renamed from: com.duowan.hiyo.dress.innner.business.autopay.manager.bean.a$a, reason: collision with other inner class name */
    public static final class C0269a {
        private C0269a() {
        }

        public /* synthetic */ C0269a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final a a(@NotNull String r13, @NotNull MgrRenewInfo r14, @NotNull CommodityItem r15) {
            Intrinsics.checkNotNullParameter(r13, "groupName");
            Intrinsics.checkNotNullParameter(r14, "source");
            Intrinsics.checkNotNullParameter(r15, "commodity");
            Reward r3 = r14.reward;
            Intrinsics.checkNotNullExpressionValue(r3, "source.reward");
            Long r1 = r14.renew_id;
            Intrinsics.checkNotNullExpressionValue(r1, "source.renew_id");
            long r4 = r1.longValue();
            Boolean r2 = r14.open_renew;
            Intrinsics.checkNotNullExpressionValue(r2, "source.open_renew");
            boolean r6 = r2.booleanValue();
            Long r5 = r14.price;
            Intrinsics.checkNotNullExpressionValue(r5, "source.price");
            long r7 = r5.longValue();
            Long r16 = r14.expire_time;
            Intrinsics.checkNotNullExpressionValue(r16, "source.expire_time");
            return new a(r13, r3, r4, r6, r7, r16.longValue(), r15);
        }
    }

    static {
        h = new C0269a(null);
    }

    public a(@NotNull String r2, @NotNull Reward r3, long r4, boolean r6, long r7, long r9, @NotNull CommodityItem r11) {
        Intrinsics.checkNotNullParameter(r2, "groupName");
        Intrinsics.checkNotNullParameter(r3, "reward");
        Intrinsics.checkNotNullParameter(r11, "commodity");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
        this.e = r7;
        this.f = r9;
        this.g = r11;
    }

    @NotNull
    public final CommodityItem a() {
        return this.g;
    }

    public final long b() {
        return this.f;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    public final long d() {
        return this.e;
    }

    public final long e() {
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
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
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
        if (this.f == r9.f) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r9.g) == true) goto L29;
        return false;
    L29:
        return true;
    }

    @NotNull
    public final Reward f() {
        return this.b;
    }

    public final boolean g() {
        return this.d;
    }

    public final void h(boolean r1) {
        this.d = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    public int hashCode() {
        int r0 = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + b.a(this.c)) * 31;
        boolean r1 = this.d;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return ((((((r0 + r2) * 31) + b.a(this.e)) * 31) + b.a(this.f)) * 31) + this.g.hashCode();
    }

    @NotNull
    public String toString() {
        return "DressAutoPayMall(groupName=" + this.a + ", reward=" + this.b + ", renewId=" + this.c + ", isOpenAutoPay=" + this.d + ", price=" + this.e + ", expireTime=" + this.f + ", commodity=" + this.g + ')';
    }
}
