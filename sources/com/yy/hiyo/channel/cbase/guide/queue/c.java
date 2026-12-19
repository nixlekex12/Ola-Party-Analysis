package com.yy.hiyo.channel.cbase.guide.queue;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements a {

    @NotNull
    private final MutualTaskQueue a;

    @NotNull
    private final d b;

    @NotNull
    private final b c;
    private boolean d;

    public c(@NotNull MutualTaskQueue r2, @NotNull d r3, @NotNull b r4) {
        Intrinsics.checkNotNullParameter(r2, "queue");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r4, "listener");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final b a() {
        return this.c;
    }

    @NotNull
    public final d b() {
        return this.b;
    }

    public final boolean c() {
        return this.d;
    }

    @Override // com.yy.hiyo.channel.cbase.guide.queue.a
    public void cancel() {
        this.d = true;
        this.a.d(this.b.d());
    }

    @Override // com.yy.hiyo.channel.cbase.guide.queue.a
    public void t() {
        this.d = true;
        this.a.h(this.b.d());
    }

    @NotNull
    public String toString() {
        return "(isFinish=" + this.d + ", param=" + this.b + ", listener=" + this.c + ')';
    }
}
