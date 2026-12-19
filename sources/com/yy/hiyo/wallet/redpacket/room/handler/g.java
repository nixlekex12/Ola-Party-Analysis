package com.yy.hiyo.wallet.redpacket.room.handler;

import com.yy.base.taskexecutor.u;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.redpacket.RainNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class g {

    @NotNull
    private final b a;

    @Nullable
    private RainNotify b;

    @NotNull
    private final Runnable c;

    @NotNull
    private final long[] d;

    public g(@NotNull b r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        this.a = r4;
        this.c = new f(this);
        this.d = new long[]{com.yy.appbase.account.b.n(), 101276652, 101379065, 101293217, 101293222};
    }

    public static /* synthetic */ void a(g r0) {
        e(r0);
    }

    private final void d() {
        RainNotify r0 = this.b;
        if (r0 == null) goto L6;
        this.a.b(r0);
        return;
    }

    private static final void e(g r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d();
    }

    public final void b() {
        u.Z(this.c);
        this.b = null;
    }

    public final void c(@NotNull Object r6) {
        Intrinsics.checkNotNullParameter(r6, "notify");
        if ((r6 instanceof RainNotify) == false) goto L6;
        RainNotify r7 = (RainNotify) r6;
        this.b = r7;
        long r1 = this.d[(int) (Math.random() * ((double) this.d.length))];
        this.b = r7.newBuilder().packet_info(r7.packet_info.newBuilder().sender(Long.valueOf(r1)).sender_nick("红包压测").build()).build();
        int r8 = r7.rain_second.intValue() + 10;
        u.Z(this.c);
        u.X(this.c, ((long) r8) * 1000);
        return;
    }
}
