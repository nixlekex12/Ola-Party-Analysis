package com.yy.hiyo.relation.addfriend.detail.bean;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.srv.addrlist.ReccUsers;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    public static final C2276a f = null;
    private long a;

    @NotNull
    private String b;

    @NotNull
    private String c;

    @NotNull
    private String d;
    private boolean e;

    /* JADX INFO: renamed from: com.yy.hiyo.relation.addfriend.detail.bean.a$a, reason: collision with other inner class name */
    public static final class C2276a {
        private C2276a() {
        }

        public /* synthetic */ C2276a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final a a(@NotNull ReccUsers r4) {
            Intrinsics.checkNotNullParameter(r4, "reccUsers");
            a r0 = new a();
            Long r1 = r4.uid;
            Intrinsics.checkNotNullExpressionValue(r1, "reccUsers.uid");
            r0.j(r1.longValue());
            String r2 = r4.nick;
            Intrinsics.checkNotNullExpressionValue(r2, "reccUsers.nick");
            r0.g(r2);
            String r3 = r4.avatar;
            Intrinsics.checkNotNullExpressionValue(r3, "reccUsers.avatar");
            r0.f(r3);
            String r5 = r4.concat_nick;
            Intrinsics.checkNotNullExpressionValue(r5, "reccUsers.concat_nick");
            r0.i(r5);
            Boolean r6 = r4.is_read;
            Intrinsics.checkNotNullExpressionValue(r6, "reccUsers.is_read");
            r0.h(r6.booleanValue());
            return r0;
        }
    }

    static {
        f = new C2276a(null);
    }

    public a() {
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = true;
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    @NotNull
    public final String c() {
        return this.d;
    }

    public final long d() {
        return this.a;
    }

    public final boolean e() {
        return this.e;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void h(boolean r1) {
        this.e = r1;
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void j(long r1) {
        this.a = r1;
    }
}
