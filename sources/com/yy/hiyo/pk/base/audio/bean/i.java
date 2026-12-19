package com.yy.hiyo.pk.base.audio.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.innerpk.ScoreNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    @NotNull
    public static final a c = null;
    private long a;
    private long b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final i a(@NotNull ScoreNotify r6) {
            Intrinsics.checkNotNullParameter(r6, "notify");
            Long r7 = r6.score;
            Intrinsics.checkNotNullExpressionValue(r7, "notify.score");
            return new i(r7.longValue(), 0);
        }

        @NotNull
        public final i b(@NotNull net.ihago.channel.srv.roompk.ScoreNotify r6) {
            Intrinsics.checkNotNullParameter(r6, "notify");
            Long r1 = r6.score;
            Intrinsics.checkNotNullExpressionValue(r1, "notify.score");
            long r2 = r1.longValue();
            Long r7 = r6.members;
            Intrinsics.checkNotNullExpressionValue(r7, "notify.members");
            return new i(r2, r7.longValue());
        }
    }

    static {
        c = new a(null);
    }

    public i() {
        this(0, 0, 3, null);
    }

    public i(long r1, long r3) {
        this.a = r1;
        this.b = r3;
    }

    public /* synthetic */ i(long r3, long r5, int r7, DefaultConstructorMarker r8) {
        if ((r7 & 1) == 0) goto L6;
        r3 = 0;
    L6:
        if ((r7 & 2) == 0) goto L8;
        r5 = 0;
    L8:
        this(r3, r5);
    }

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof i) == true) goto L8;
        return false;
    L8:
        i r9 = (i) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b);
    }

    @NotNull
    public String toString() {
        return "PkScore(score=" + this.a + ", members=" + this.b + ')';
    }
}
