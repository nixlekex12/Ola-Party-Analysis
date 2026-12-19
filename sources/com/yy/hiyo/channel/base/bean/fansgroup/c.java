package com.yy.hiyo.channel.base.bean.fansgroup;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.fans_club.Badge;
import net.ihago.money.api.fans_club.Fans;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    @NotNull
    public static final a g = null;
    private final long a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final FansBadgeBean d;
    private final long e;
    private final long f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final c a(@NotNull Fans r12) {
            Intrinsics.checkNotNullParameter(r12, "fans");
            Long r1 = r12.uid;
            Intrinsics.checkNotNullExpressionValue(r1, "fans.uid");
            long r2 = r1.longValue();
            String r4 = r12.avatar;
            Intrinsics.checkNotNullExpressionValue(r4, "fans.avatar");
            String r5 = r12.name;
            Intrinsics.checkNotNullExpressionValue(r5, "fans.name");
            FansBadgeBean.a r3 = FansBadgeBean.f;
            Badge r6 = r12.badge;
            Intrinsics.checkNotNullExpressionValue(r6, "fans.badge");
            FansBadgeBean r7 = r3.a(r6, false);
            Long r8 = r12.intimacy;
            Intrinsics.checkNotNullExpressionValue(r8, "fans.intimacy");
            long r9 = r8.longValue();
            Long r13 = r12.ranking;
            Intrinsics.checkNotNullExpressionValue(r13, "fans.ranking");
            return new c(r2, r4, r5, r7, r9, r13.longValue());
        }
    }

    static {
        g = new a(null);
    }

    public c(long r2, @NotNull String r4, @NotNull String r5, @NotNull FansBadgeBean r6, long r7, long r9) {
        Intrinsics.checkNotNullParameter(r4, "avatar");
        Intrinsics.checkNotNullParameter(r5, "name");
        Intrinsics.checkNotNullParameter(r6, "badge");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r9;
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
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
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
        return (((((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.f);
    }

    @NotNull
    public String toString() {
        return "FansInfo(uid=" + this.a + ", avatar=" + this.b + ", name=" + this.c + ", badge=" + this.d + ", intimacy=" + this.e + ", ranking=" + this.f + ')';
    }
}
