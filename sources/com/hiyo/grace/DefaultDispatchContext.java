package com.hiyo.grace;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class DefaultDispatchContext implements u {

    @NotNull
    private final Grace a;

    @NotNull
    private final a0 b;

    @NotNull
    private final kotlin.j c;

    public DefaultDispatchContext(@NotNull Grace r2, @NotNull a0 r3) {
        Intrinsics.checkNotNullParameter(r2, "grace");
        Intrinsics.checkNotNullParameter(r3, "context");
        this.a = r2;
        this.b = r3;
        this.c = kotlin.k.b(new DefaultDispatchContext$mLogger$2(this));
    }

    public static final /* synthetic */ a0 C(DefaultDispatchContext r0) {
        return r0.b;
    }

    private final com.hago.kmmbase.g D() {
        return (com.hago.kmmbase.g) this.c.getValue();
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public Object appContext() {
        return this.b.appContext();
    }

    @Override // com.hiyo.grace.u
    @NotNull
    public Grace b() {
        return this.a;
    }

    @Override // com.hago.kmmbase.g
    public void d(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        com.hago.kmmbase.g r0 = D();
        if (r0 == null) goto L6;
        r0.d(r2, r3);
        return;
    }

    @Override // com.hago.kmmbase.g
    public void e(@NotNull String r2, @NotNull String r3, @Nullable Throwable r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        com.hago.kmmbase.g r0 = D();
        if (r0 == null) goto L6;
        r0.e(r2, r3, r4);
        return;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof DefaultDispatchContext) == true) goto L8;
        return false;
    L8:
        DefaultDispatchContext r6 = (DefaultDispatchContext) r5;
        if (Intrinsics.c(this.b, r6.b) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(D(), r6.D()) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public w1 getStatListener() {
        return this.b.getStatListener();
    }

    public int hashCode() {
        int r0 = this.b.hashCode() * 31;
        com.hago.kmmbase.g r1 = D();
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L7:
        return r0 + r2;
    L5:
        r2 = 0;
        goto L7
    }

    @Override // com.hago.kmmbase.g
    public void i(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        com.hago.kmmbase.g r0 = D();
        if (r0 == null) goto L6;
        r0.i(r2, r3);
        return;
    }

    @Override // com.hiyo.grace.a0
    public boolean isDebuggable() {
        return this.b.isDebuggable();
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public com.hago.kmmbase.g logger() {
        return D();
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public c0 pool() {
        c0 r0 = this.b.pool();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return this.a.F();
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public n0 q() {
        return this.b.q();
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public c0 queue() {
        c0 r0 = this.b.queue();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return this.a.G();
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public q0 s() {
        return this.b.s();
    }

    @Override // com.hiyo.grace.a0
    @Nullable
    public c0 v() {
        c0 r0 = this.b.v();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return this.a.M();
    }
}
