package com.yy.hiyo.cp.base.bean;

import biz.UserInfo;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.couples.ECpType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @Nullable
    private UserInfo a;

    @Nullable
    private UserInfo b;

    @NotNull
    private ECpType c;

    @NotNull
    private String d;

    @NotNull
    private String e;

    public b() {
        this.c = ECpType.CP_TYPE_NONE;
        this.d = "";
        this.e = "¬";
    }

    @NotNull
    public final ECpType a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.e;
    }

    @NotNull
    public final String c() {
        return this.d;
    }

    @Nullable
    public final UserInfo d() {
        return this.b;
    }

    @Nullable
    public final UserInfo e() {
        return this.a;
    }

    public final void f(@NotNull ECpType r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void i(@Nullable UserInfo r1) {
        this.b = r1;
    }

    public final void j(@Nullable UserInfo r1) {
        this.a = r1;
    }
}
