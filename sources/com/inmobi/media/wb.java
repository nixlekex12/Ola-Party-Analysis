package com.inmobi.media;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class wb implements ke {
    public wb() {
    }

    @Override // com.inmobi.media.ke
    public void a() {
        Intrinsics.checkNotNullParameter(this, "this");
    }

    public void a(@NotNull com.inmobi.ads.banner.a r2) {
        Intrinsics.checkNotNullParameter(r2, "audioStatusInternal");
    }

    public abstract void a(@NotNull od r1);

    public void a(@NotNull ub r1, short r2) {
        Intrinsics.checkNotNullParameter(r1, "renderView");
    }

    public void a(@NotNull HashMap<Object, Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "params");
    }

    public void a(boolean r1) {
    }

    public void b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
    }

    public void b(@NotNull String r2, @NotNull Map<String, Object> r3) {
        Intrinsics.checkNotNullParameter(r2, "eventType");
        Intrinsics.checkNotNullParameter(r3, "kv");
    }

    public void b(@NotNull HashMap<Object, Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "rewards");
    }

    public void c(@NotNull ub r2) {
        Intrinsics.checkNotNullParameter(r2, "renderView");
    }

    public void d(@NotNull ub r2) {
        Intrinsics.checkNotNullParameter(r2, "renderView");
    }

    public void e(@NotNull ub r2) {
        Intrinsics.checkNotNullParameter(r2, "renderView");
        Intrinsics.checkNotNullExpressionValue("wb", "TAG");
    }

    public void f(@NotNull ub r2) {
        Intrinsics.checkNotNullParameter(r2, "renderView");
        Intrinsics.checkNotNullExpressionValue("wb", "TAG");
    }

    public void g(@NotNull ub r2) {
        Intrinsics.checkNotNullParameter(r2, "renderView");
    }

    public void h() {
        Intrinsics.checkNotNullExpressionValue("wb", "TAG");
    }

    public void h(@NotNull ub r2) {
        Intrinsics.checkNotNullParameter(r2, "renderView");
    }

    public void i() {
    }

    public void i(@NotNull ub r2) {
        Intrinsics.checkNotNullParameter(r2, "renderView");
    }

    @NotNull
    public abstract TimeoutConfigurations j();

    public void j(@NotNull ub r2) {
        Intrinsics.checkNotNullParameter(r2, "renderView");
    }
}
