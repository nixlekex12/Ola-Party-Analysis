package com.hiyo.netlibbase;

import com.hiyo.grace.Grace;
import com.hiyo.grace.c0;
import com.hiyo.grace.n0;
import com.hiyo.grace.p0;
import com.hiyo.grace.q0;
import com.hiyo.grace.w1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class b implements p0 {

    @NotNull
    private final String a;

    @NotNull
    private final Grace b;

    @Nullable
    private volatile String c;

    public b(@NotNull String r2, @NotNull Grace r3) {
        Intrinsics.checkNotNullParameter(r2, "mName");
        Intrinsics.checkNotNullParameter(r3, "mGrace");
        this.a = r2;
        this.b = r3;
    }

    public final void C(@Nullable String r1) {
        this.c = r1;
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public Object appContext() {
        return this.b.k().appContext();
    }

    @Override // com.hiyo.grace.u
    @NotNull
    public Grace b() {
        return this.b;
    }

    @Override // com.hago.kmmbase.g
    public void d(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        this.b.k().d(r2, r3);
    }

    @Override // com.hago.kmmbase.g
    public void e(@NotNull String r2, @NotNull String r3, @Nullable Throwable r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        this.b.k().e(r2, r3, r4);
    }

    @Override // com.hiyo.grace.p0
    @Nullable
    public String getConfig() {
        return this.c;
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public w1 getStatListener() {
        return this.b.k().getStatListener();
    }

    @Override // com.hiyo.grace.p0
    @NotNull
    public String h() {
        return this.a;
    }

    @Override // com.hago.kmmbase.g
    public void i(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        this.b.k().i(r2, r3);
    }

    @Override // com.hiyo.grace.a0
    public boolean isDebuggable() {
        return this.b.k().isDebuggable();
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public com.hago.kmmbase.g logger() {
        return this.b.k().logger();
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public c0 pool() {
        return this.b.k().pool();
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public n0 q() {
        return this.b.k().q();
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public c0 queue() {
        return this.b.k().queue();
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public q0 s() {
        return this.b.k().s();
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public c0 v() {
        return this.b.k().v();
    }
}
