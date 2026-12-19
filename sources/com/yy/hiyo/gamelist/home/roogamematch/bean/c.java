package com.yy.hiyo.gamelist.home.roogamematch.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.srv.discover_players.PlayerItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    @NotNull
    public static final a l = null;
    private long a;

    @NotNull
    private String b;

    @NotNull
    private String c;
    private int d;
    private int e;
    private float f;

    @NotNull
    private String g;
    private int h;

    @NotNull
    private String i;

    @NotNull
    private String j;

    @NotNull
    private String k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final c a(@NotNull PlayerItem r15) {
            Intrinsics.checkNotNullParameter(r15, "playerItem");
            Long r1 = r15.uid;
            Intrinsics.checkNotNullExpressionValue(r1, "playerItem.uid");
            long r2 = r1.longValue();
            String r4 = r15.nick;
            Intrinsics.checkNotNullExpressionValue(r4, "playerItem.nick");
            String r5 = r15.avatar;
            Intrinsics.checkNotNullExpressionValue(r5, "playerItem.avatar");
            Integer r3 = r15.age;
            Intrinsics.checkNotNullExpressionValue(r3, "playerItem.age");
            int r6 = r3.intValue();
            int r7 = (int) r15.sex.longValue();
            Float r8 = r15.distance;
            Intrinsics.checkNotNullExpressionValue(r8, "playerItem.distance");
            float r9 = r8.floatValue();
            String r10 = r15.cid;
            Intrinsics.checkNotNullExpressionValue(r10, "playerItem.cid");
            Integer r11 = r15.free_seats;
            Intrinsics.checkNotNullExpressionValue(r11, "playerItem.free_seats");
            int r12 = r11.intValue();
            String r13 = r15.game_id;
            Intrinsics.checkNotNullExpressionValue(r13, "playerItem.game_id");
            return new c(r2, r4, r5, r6, r7, r9, r10, r12, r13, "", "");
        }
    }

    static {
        l = new a(null);
    }

    public c(long r2, @NotNull String r4, @NotNull String r5, int r6, int r7, float r8, @NotNull String r9, int r10, @NotNull String r11, @NotNull String r12, @NotNull String r13) {
        Intrinsics.checkNotNullParameter(r4, "userName");
        Intrinsics.checkNotNullParameter(r5, "userAvatar");
        Intrinsics.checkNotNullParameter(r9, "cid");
        Intrinsics.checkNotNullParameter(r11, "gid");
        Intrinsics.checkNotNullParameter(r12, "gameName");
        Intrinsics.checkNotNullParameter(r13, "gameCover");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r10;
        this.i = r11;
        this.j = r12;
        this.k = r13;
    }

    public final int a() {
        return this.d;
    }

    @NotNull
    public final String b() {
        return this.g;
    }

    public final float c() {
        return this.f;
    }

    @NotNull
    public final String d() {
        return this.k;
    }

    @NotNull
    public final String e() {
        return this.j;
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
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (Float.compare(this.f, r9.f) == 0) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r9.g) == true) goto L30;
        return false;
    L30:
        if (this.h == r9.h) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.i, r9.i) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.j, r9.j) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.k, r9.k) == true) goto L41;
        return false;
    L41:
        return true;
    }

    public final int f() {
        return this.e;
    }

    @NotNull
    public final String g() {
        return this.i;
    }

    public final int h() {
        return this.h;
    }

    public int hashCode() {
        return (((((((((((((((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d) * 31) + this.e) * 31) + Float.floatToIntBits(this.f)) * 31) + this.g.hashCode()) * 31) + this.h) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31) + this.k.hashCode();
    }

    public final long i() {
        return this.a;
    }

    @NotNull
    public final String j() {
        return this.c;
    }

    @NotNull
    public final String k() {
        return this.b;
    }

    public final void l(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.k = r2;
    }

    public final void m(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    @NotNull
    public String toString() {
        return "RoomGamePlayerItem(uid=" + this.a + ", userName=" + this.b + ", userAvatar=" + this.c + ", age=" + this.d + ", gender=" + this.e + ", distance=" + this.f + ", cid=" + this.g + ", seat=" + this.h + ", gid=" + this.i + ", gameName=" + this.j + ", gameCover=" + this.k + ')';
    }
}
