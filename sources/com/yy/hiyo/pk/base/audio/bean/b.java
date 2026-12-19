package com.yy.hiyo.pk.base.audio.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.roompk.PlayAgainStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @NotNull
    public static final a f = null;

    @NotNull
    private final String a;
    private final long b;

    @NotNull
    private final String c;
    private final int d;

    @NotNull
    private final String e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final b a(@NotNull PlayAgainStatus r9) {
            Intrinsics.checkNotNullParameter(r9, "state");
            String r2 = r9.invite_id;
            Intrinsics.checkNotNullExpressionValue(r2, "state.invite_id");
            Long r1 = r9.inviter;
            Intrinsics.checkNotNullExpressionValue(r1, "state.inviter");
            long r3 = r1.longValue();
            String r5 = r9.inviter_cid;
            Intrinsics.checkNotNullExpressionValue(r5, "state.inviter_cid");
            int r6 = (int) r9.invite_left_seconds.longValue();
            String r7 = r9.invitee_cid;
            Intrinsics.checkNotNullExpressionValue(r7, "state.invitee_cid");
            return new b(r2, r3, r5, r6, r7);
        }
    }

    static {
        f = new a(null);
    }

    public b(@NotNull String r2, long r3, @NotNull String r5, int r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r2, "inviteId");
        Intrinsics.checkNotNullParameter(r5, "inviterCid");
        Intrinsics.checkNotNullParameter(r7, "inviteeCid");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = r6;
        this.e = r7;
    }

    public final int a() {
        return this.d;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.e;
    }

    public final long d() {
        return this.b;
    }

    @NotNull
    public final String e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof b) == true) goto L8;
        return false;
    L8:
        b r9 = (b) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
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
        if (Intrinsics.c(this.e, r9.e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((this.a.hashCode() * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c.hashCode()) * 31) + this.d) * 31) + this.e.hashCode();
    }

    @NotNull
    public String toString() {
        return "PkAgainState(inviteId=" + this.a + ", inviter=" + this.b + ", inviterCid=" + this.c + ", duration=" + this.d + ", inviteeCid=" + this.e + ')';
    }
}
