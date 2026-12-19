package com.yy.hiyo.im.session.oas;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final C1962a g = null;

    @NotNull
    private final String a;
    private final int b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;
    private final int f;

    /* JADX INFO: renamed from: com.yy.hiyo.im.session.oas.a$a, reason: collision with other inner class name */
    public static final class C1962a {
        private C1962a() {
        }

        public /* synthetic */ C1962a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @Nullable
        public final a a(@NotNull ImMessageDBBean r9) {
            Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.MSG);
            String r2 = r9.getReserve1();
            Intrinsics.checkNotNullExpressionValue(r2, "msg.reserve1");
            int r3 = r9.getReserveInt1();
            String r4 = r9.getReserve5();
            Intrinsics.checkNotNullExpressionValue(r4, "msg.reserve5");
            String r5 = r9.getReserve3();
            Intrinsics.checkNotNullExpressionValue(r5, "msg.reserve3");
            String r6 = r9.getReserve2();
            Intrinsics.checkNotNullExpressionValue(r6, "msg.reserve2");
            return new a(r2, r3, r4, r5, r6, 1);
        }

        @JvmStatic
        @Nullable
        public final a b(@NotNull ImMessageDBBean r10) {
            Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.MessageBody.MSG);
            String r4 = r10.getReserve1();
            c0 r0 = ServiceManagerProxy.d();
            Intrinsics.e(r0);
            GameInfo r1 = ((com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r4);
            if (r1 != null) goto L6;
            com.yy.base.logger.m.d("OfficialAccountController", "game info is null with gid: %s", new Object[]{r4});
            return null;
        L6:
            String r2 = r10.getReserve2();
            Intrinsics.checkNotNullExpressionValue(r2, "msg.reserve2");
            Intrinsics.checkNotNullExpressionValue(r4, "gid");
            String r5 = r1.getIconUrl();
            Intrinsics.checkNotNullExpressionValue(r5, "gameInfo.iconUrl");
            String r6 = r1.getGname();
            Intrinsics.checkNotNullExpressionValue(r6, "gameInfo.gname");
            return new a(r2, 1, r4, r5, r6, 1);
        }
    }

    static {
        g = new C1962a(null);
    }

    public a(@NotNull String r2, int r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, int r7) {
        Intrinsics.checkNotNullParameter(r2, "said");
        Intrinsics.checkNotNullParameter(r4, "ownerId");
        Intrinsics.checkNotNullParameter(r5, "iconUrl");
        Intrinsics.checkNotNullParameter(r6, "name");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
    }

    @JvmStatic
    @Nullable
    public static final a a(@NotNull ImMessageDBBean r1) {
        return g.a(r1);
    }

    @JvmStatic
    @Nullable
    public static final a b(@NotNull ImMessageDBBean r1) {
        return g.b(r1);
    }

    public final int c() {
        return this.f;
    }

    @NotNull
    public final String d() {
        return this.d;
    }

    @NotNull
    public final String e() {
        return this.e;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L24;
        return false;
    L24:
        if (this.f == r6.f) goto L26;
        return false;
    L26:
        return true;
    }

    @NotNull
    public final String f() {
        return this.c;
    }

    public final int g() {
        return this.b;
    }

    @NotNull
    public final String h() {
        return this.a;
    }

    public int hashCode() {
        return (((((((((this.a.hashCode() * 31) + this.b) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f;
    }

    @NotNull
    public String toString() {
        return "AosConfig(said=" + this.a + ", saType=" + this.b + ", ownerId=" + this.c + ", iconUrl=" + this.d + ", name=" + this.e + ", entryFrom=" + this.f + ')';
    }
}
