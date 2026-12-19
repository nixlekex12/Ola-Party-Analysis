package com.yy.hiyo.pk.base.audio.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.innerpk.RankItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final C2210a f = null;
    private final long a;
    private final long b;

    @NotNull
    private final String c;
    private final int d;
    private final int e;

    /* JADX INFO: renamed from: com.yy.hiyo.pk.base.audio.bean.a$a, reason: collision with other inner class name */
    public static final class C2210a {
        private C2210a() {
        }

        public /* synthetic */ C2210a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final a a(@NotNull RankItem r10, int r11) {
            Intrinsics.checkNotNullParameter(r10, "info");
            Long r1 = r10.user.uid;
            Intrinsics.checkNotNullExpressionValue(r1, "info.user.uid");
            long r2 = r1.longValue();
            Long r3 = r10.score;
            Intrinsics.checkNotNullExpressionValue(r3, "info.score");
            long r4 = r3.longValue();
            String r6 = r10.user.avatar;
            Intrinsics.checkNotNullExpressionValue(r6, "info.user.avatar");
            return new a(r2, r4, r6, (int) r10.rank.longValue(), r11);
        }

        @NotNull
        public final a b(@NotNull net.ihago.channel.srv.roompk.RankItem r10, int r11) {
            Intrinsics.checkNotNullParameter(r10, "info");
            Long r1 = r10.user.uid;
            Intrinsics.checkNotNullExpressionValue(r1, "info.user.uid");
            long r2 = r1.longValue();
            Long r3 = r10.score;
            Intrinsics.checkNotNullExpressionValue(r3, "info.score");
            long r4 = r3.longValue();
            String r6 = r10.user.avatar;
            Intrinsics.checkNotNullExpressionValue(r6, "info.user.avatar");
            return new a(r2, r4, r6, (int) r10.rank.longValue(), r11);
        }
    }

    static {
        f = new C2210a(null);
    }

    public a(long r2, long r4, @NotNull String r6, int r7, int r8) {
        Intrinsics.checkNotNullParameter(r6, "avatar");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r7;
        this.e = r8;
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    public final int b() {
        return this.d;
    }

    public final long c() {
        return this.b;
    }

    public final int d() {
        return this.e;
    }

    public final long e() {
        return this.a;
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
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c.hashCode()) * 31) + this.d) * 31) + this.e;
    }

    @NotNull
    public String toString() {
        return "ContributionUser(uid=" + this.a + ", score=" + this.b + ", avatar=" + this.c + ", rank=" + this.d + ", theme=" + this.e + ')';
    }
}
