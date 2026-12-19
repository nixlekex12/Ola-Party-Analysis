package com.yy.hiyo.channel.guide.bean;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.cbase.guide.queue.d;
import com.yy.hiyo.channel.guide.callback.c;
import com.yy.hiyo.channel.guide.composequeue.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a implements c {

    @NotNull
    private final b a;

    @NotNull
    private final com.yy.hiyo.channel.guide.callback.b b;

    @Nullable
    private com.yy.hiyo.channel.cbase.guide.queue.a c;

    @Nullable
    private d d;
    private boolean e;

    public a(@NotNull b r2, @NotNull com.yy.hiyo.channel.guide.callback.b r3) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.a = r2;
        this.b = r3;
    }

    @Override // com.yy.hiyo.channel.guide.callback.c
    public boolean a() {
        if (((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).fu() == true) goto L6;
    L4:
        return false;
    L6:
        if (this.e == false) goto L8;
        return false;
    L8:
        com.yy.hiyo.channel.cbase.guide.queue.a r0 = this.c;
        if (r0 == null) goto L15;
        com.yy.hiyo.channel.guide.callback.b r3 = this.b;
        Intrinsics.e(r0);
        if (r3.b(r0) == true) goto L4;
        return true;
    L15:
        return true;
    }

    @Override // com.yy.hiyo.channel.guide.callback.c
    public void b() {
        this.e = true;
        com.yy.hiyo.channel.cbase.guide.queue.a r0 = this.c;
        if (r0 == null) goto L5;
        r0.t();
    L5:
        this.b.a(this);
        this.c = null;
        this.d = null;
    }

    @NotNull
    public final b c() {
        return this.a;
    }

    @Nullable
    public final d d() {
        return this.d;
    }

    public final void e(@Nullable d r1) {
        this.d = r1;
    }

    public final void f(@Nullable com.yy.hiyo.channel.cbase.guide.queue.a r1) {
        this.c = r1;
    }
}
