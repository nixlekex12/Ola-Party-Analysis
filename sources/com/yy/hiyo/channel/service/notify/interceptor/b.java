package com.yy.hiyo.channel.service.notify.interceptor;

import android.os.SystemClock;
import com.joyy.hagorpc.a0;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.unifyconfig.config.ChannelDelayNotifyInterceptorConfig;
import com.yy.hiyo.proto.notify.INotifyInterceptor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class b {

    @NotNull
    private final ChannelDelayNotifyInterceptorConfig.DelayNotifyConfig a;

    @NotNull
    private final AndroidMessage<?, ?> b;

    @NotNull
    private final a0 c;

    @NotNull
    private final INotifyInterceptor.a d;
    private final long e;
    private long f;

    public b(@NotNull ChannelDelayNotifyInterceptorConfig.DelayNotifyConfig r2, @NotNull AndroidMessage<?, ?> r3, @NotNull a0 r4, @NotNull INotifyInterceptor.a r5) {
        Intrinsics.checkNotNullParameter(r2, "config");
        Intrinsics.checkNotNullParameter(r3, "notify");
        Intrinsics.checkNotNullParameter(r4, "extra");
        Intrinsics.checkNotNullParameter(r5, "notifyReplay");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = SystemClock.elapsedRealtime();
    }

    @NotNull
    public final ChannelDelayNotifyInterceptorConfig.DelayNotifyConfig a() {
        return this.a;
    }

    @NotNull
    public final a0 b() {
        return this.c;
    }

    public final long c() {
        return this.f;
    }

    @NotNull
    public final AndroidMessage<?, ?> d() {
        return this.b;
    }

    @NotNull
    public final INotifyInterceptor.a e() {
        return this.d;
    }

    public final long f() {
        return this.e;
    }

    public final void g(long r1) {
        this.f = r1;
    }
}
