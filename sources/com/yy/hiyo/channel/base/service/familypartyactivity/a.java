package com.yy.hiyo.channel.base.service.familypartyactivity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @SerializedName("act_id")
    @NotNull
    private String a;

    @SerializedName("type")
    private int b;

    @SerializedName("uid")
    private long c;

    @SerializedName("name")
    @NotNull
    private String d;

    @SerializedName("desc")
    @NotNull
    private String e;

    @SerializedName("cid")
    @NotNull
    private String f;

    @SerializedName("jump_url")
    @NotNull
    private String g;

    @SerializedName("start_at")
    private long h;

    @SerializedName("end_at")
    private long i;

    @SerializedName("status")
    private int j;

    @SerializedName("family")
    @NotNull
    private C1214a k;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.base.service.familypartyactivity.a$a, reason: collision with other inner class name */
    public final class C1214a {

        @SerializedName("fid")
        @NotNull
        private String a;

        @SerializedName("avatar")
        @NotNull
        private String b;

        @SerializedName("name")
        @NotNull
        private String c;
        final /* synthetic */ a d;

        public C1214a(a r1) {
            this.d = r1;
            this.a = "";
            this.b = "";
            this.c = "";
        }

        @NotNull
        public final String a() {
            return this.b;
        }

        @NotNull
        public final String b() {
            return this.a;
        }

        public final void c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.b = r2;
        }

        public final void d(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.a = r2;
        }

        public final void e(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.c = r2;
        }
    }

    public a() {
        this.a = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.k = new C1214a(this);
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.f;
    }

    @NotNull
    public final String c() {
        return this.e;
    }

    public final long d() {
        return this.i;
    }

    @NotNull
    public final C1214a e() {
        return this.k;
    }

    @NotNull
    public final String f() {
        return this.d;
    }

    public final long g() {
        return this.h;
    }

    public final int h() {
        return this.j;
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void k(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    public final void l(long r1) {
        this.i = r1;
    }

    public final void m(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void n(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void o(long r1) {
        this.h = r1;
    }

    public final void p(int r1) {
        this.j = r1;
    }

    public final void q(long r1) {
        this.c = r1;
    }
}
