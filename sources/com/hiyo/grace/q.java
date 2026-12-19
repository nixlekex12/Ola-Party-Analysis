package com.hiyo.grace;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class q implements r0.a {

    @NotNull
    private final p0 a;

    @Nullable
    private final v b;
    private final long c;

    public q(@NotNull p0 r2, @Nullable v r3, long r4) {
        Intrinsics.checkNotNullParameter(r2, "netLibContext");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public Object appContext() {
        return this.a.appContext();
    }

    @Override // com.hiyo.grace.u
    @NotNull
    public Grace b() {
        return this.a.b();
    }

    @Override // com.hago.kmmbase.g
    public void d(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        this.a.d(r2, r3);
    }

    @Override // com.hago.kmmbase.g
    public void e(@NotNull String r2, @NotNull String r3, @Nullable Throwable r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        this.a.e(r2, r3, r4);
    }

    @Override // com.hiyo.grace.p0
    @Nullable
    public String getConfig() {
        return this.a.getConfig();
    }

    @Override // com.hiyo.grace.r0.a
    @Nullable
    public v getDns() {
        return this.b;
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public w1 getStatListener() {
        return this.a.getStatListener();
    }

    @Override // com.hiyo.grace.p0
    @NotNull
    public String h() {
        return this.a.h();
    }

    @Override // com.hago.kmmbase.g
    public void i(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        this.a.i(r2, r3);
    }

    @Override // com.hiyo.grace.a0
    public boolean isDebuggable() {
        return this.a.isDebuggable();
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public com.hago.kmmbase.g logger() {
        return this.a.logger();
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public c0 pool() {
        return this.a.pool();
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public n0 q() {
        return this.a.q();
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public c0 queue() {
        return this.a.queue();
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public q0 s() {
        return this.a.s();
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public c0 v() {
        return this.a.v();
    }
}
