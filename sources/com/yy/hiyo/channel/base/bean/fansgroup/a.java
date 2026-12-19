package com.yy.hiyo.channel.base.bean.fansgroup;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.fans_club.Anchor;
import net.ihago.money.api.fans_club.Club;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final b e = null;

    @NotNull
    private final C1208a a;

    @NotNull
    private final String b;
    private final long c;
    private final long d;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.base.bean.fansgroup.a$a, reason: collision with other inner class name */
    public static final class C1208a {

        @NotNull
        public static final C1209a d = null;
        private final long a;

        @NotNull
        private final String b;

        @NotNull
        private final String c;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.base.bean.fansgroup.a$a$a, reason: collision with other inner class name */
        public static final class C1209a {
            private C1209a() {
            }

            public /* synthetic */ C1209a(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final C1208a a(@NotNull Anchor r6) {
                Intrinsics.checkNotNullParameter(r6, "anchor");
                Long r1 = r6.uid;
                Intrinsics.checkNotNullExpressionValue(r1, "anchor.uid");
                long r2 = r1.longValue();
                String r3 = r6.avatar;
                Intrinsics.checkNotNullExpressionValue(r3, "anchor.avatar");
                String r7 = r6.name;
                Intrinsics.checkNotNullExpressionValue(r7, "anchor.name");
                return new C1208a(r2, r3, r7);
            }
        }

        static {
            d = new C1209a(null);
        }

        public C1208a(long r2, @NotNull String r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r4, "avatar");
            Intrinsics.checkNotNullParameter(r5, "anchorName");
            this.a = r2;
            this.b = r4;
            this.c = r5;
        }

        public final long a() {
            return this.a;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof C1208a) == true) goto L8;
            return false;
        L8:
            C1208a r9 = (C1208a) r8;
            if (this.a == r9.a) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r9.b) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r9.c) == true) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            return (((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnchorInfo(uid=" + this.a + ", avatar=" + this.b + ", anchorName=" + this.c + ')';
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final a a(@NotNull Club r9) {
            Intrinsics.checkNotNullParameter(r9, "club");
            C1208a.C1209a r1 = C1208a.d;
            Anchor r2 = r9.anchor;
            Intrinsics.checkNotNullExpressionValue(r2, "club.anchor");
            C1208a r3 = r1.a(r2);
            String r4 = r9.name;
            Intrinsics.checkNotNullExpressionValue(r4, "club.name");
            Long r5 = r9.fans_count;
            Intrinsics.checkNotNullExpressionValue(r5, "club.fans_count");
            long r6 = r5.longValue();
            Long r10 = r9.intimacy;
            Intrinsics.checkNotNullExpressionValue(r10, "club.intimacy");
            return new a(r3, r4, r6, r10.longValue());
        }
    }

    static {
        e = new b(null);
    }

    public a(@NotNull C1208a r2, @NotNull String r3, long r4, long r6) {
        Intrinsics.checkNotNullParameter(r2, "anchor");
        Intrinsics.checkNotNullParameter(r3, "clubName");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
    }

    @NotNull
    public final C1208a a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    public final long c() {
        return this.d;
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
        if (this.d == r9.d) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d);
    }

    @NotNull
    public String toString() {
        return "AnchorFansClubBean(anchor=" + this.a + ", clubName=" + this.b + ", fansCounts=" + this.c + ", intimacy=" + this.d + ')';
    }
}
