package com.yy.hiyo.channel.module.recommend.base.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.CarouselCoverStyle;
import net.ihago.room.api.rrec.UserInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class y0 extends com.yy.appbase.recommend.bean.g {

    @NotNull
    private String a;

    @NotNull
    private String b;
    private boolean c;

    @NotNull
    private String d;
    private int e;
    private boolean f;

    @Nullable
    private List<UserInfo> g;

    public y0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "id");
        super(r2);
        this.a = "";
        this.b = "";
        this.d = "";
        this.e = CarouselCoverStyle.COVER_STYLE_NONE.getValue();
    }

    public final int a() {
        return this.e;
    }

    @NotNull
    public final String b() {
        return this.d;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public final boolean d() {
        return this.c;
    }

    @Nullable
    public final List<UserInfo> e() {
        return this.g;
    }

    @NotNull
    public final String f() {
        return this.a;
    }

    public final boolean g() {
        return this.f;
    }

    public final void h(int r1) {
        this.e = r1;
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void k(boolean r1) {
        this.c = r1;
    }

    public final void l(boolean r1) {
        this.f = r1;
    }

    public final void m(@Nullable List<UserInfo> r1) {
        this.g = r1;
    }

    public final void n(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
