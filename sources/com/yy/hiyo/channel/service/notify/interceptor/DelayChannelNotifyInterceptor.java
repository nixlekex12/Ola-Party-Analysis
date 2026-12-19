package com.yy.hiyo.channel.service.notify.interceptor;

import android.os.SystemClock;
import com.joyy.hagorpc.a0;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.ChannelDelayNotifyInterceptorConfig;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.g;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.proto.notify.INotifyInterceptor;
import com.yy.hiyo.proto.t;
import comextend.DelayChannelNotify;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class DelayChannelNotifyInterceptor {

    @NotNull
    private final j a;
    private final long b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j e;
    private long f;

    public DelayChannelNotifyInterceptor(@NotNull j r3) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        this.a = r3;
        this.b = 50;
        this.c = k.b(new DelayChannelNotifyInterceptor$kvoBinder$2(this));
        this.d = k.b(DelayChannelNotifyInterceptor$notifyCacheList$2.INSTANCE);
        this.e = k.b(new DelayChannelNotifyInterceptor$pollTask$2(this));
    }

    public static final /* synthetic */ void a(DelayChannelNotifyInterceptor r0) {
        r0.b();
    }

    private final void b() {
        long r0 = SystemClock.elapsedRealtime();
        CopyOnWriteArrayList<b> r2 = m();
        ArrayList r3 = new ArrayList();
        Iterator<T> r4 = r2.iterator();
    L4:
        if (r4.hasNext() == false) goto L11;
        Object r5 = r4.next();
        b r6 = (b) r5;
        Intrinsics.checkNotNullExpressionValue(r6, "it");
        if (h(r6, r0) > this.b) goto L8;
        boolean r7 = true;
    L9:
        if (r7 == false) goto L4;
        r3.add(r5);
        goto L4
    L8:
        r7 = false;
        goto L9
    L11:
        Iterator r8 = r3.iterator();
    L13:
        if (r8.hasNext() == false) goto L15;
        b r9 = (b) r8.next();
        Intrinsics.checkNotNullExpressionValue(r9, "it");
        v(r9);
        goto L13
    L15:
        m().removeAll(r3);
        c(l(r0), r0);
    }

    private final void c(long r7, long r9) {
        if (r7 != Long.MAX_VALUE) goto L5;
        return;
    L5:
        long r0 = r9 - this.f;
        boolean r4 = false;
        if (1 <= r7) goto L8;
    L10:
        if (r4 == false) goto L13;
        this.f = r9;
        u.Z(n());
        u.r(n(), r7);
        return;
    L13:
        return;
    L8:
        if (r7 >= r0) goto L10;
        r4 = true;
        goto L10
    }

    static /* synthetic */ void d(DelayChannelNotifyInterceptor r0, long r1, long r3, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L5;
        r3 = SystemClock.elapsedRealtime();
    L5:
        r0.c(r1, r3);
    }

    private final INotifyInterceptor.Opt e(AndroidMessage<?, ?> r18, int r19, a0 r20, INotifyInterceptor.a r21) {
        INotifyInterceptor.Opt r1 = INotifyInterceptor.Opt.NONE;
        ChannelDelayNotifyInterceptorConfig r2 = j();
        if (r2 == null) goto L5;
        ChannelDelayNotifyInterceptorConfig.DelayNotifyConfig r3 = r2.a(r20.c(), r20.d());
    L6:
        if (r3 == null) goto L11;
        b r9 = new b(r3, r18, r20, r21);
        if (r(this, r9, 0, 2, null) == true) goto L12;
        INotifyInterceptor.Opt r4 = INotifyInterceptor.Opt.INTERCEPT;
        m().add(r9);
        m.l("ChannelNotifyInterceptor", "delayConfigNotifyInterceptor, header: " + r20 + ", config: " + r9.a(), new Object[0]);
        d(this, i(this, r9, 0, 2, null), 0, 2, null);
        return r4;
    L12:
        return r1;
    L11:
        return r1;
    L5:
        r3 = null;
        goto L6
    }

    private final INotifyInterceptor.Opt g(AndroidMessage<?, ?> r14, int r15, a0 r16, INotifyInterceptor.a r17) {
        INotifyInterceptor.Opt r1 = INotifyInterceptor.Opt.NONE;
        byte[] r2 = r16.a().l.get("DelayChannelNotify");
        if (g.e() == false) goto L5;
        m.l("ChannelNotifyInterceptor", "delayPbNotifyInterceptor extend bytes: %s, header: %s", new Object[]{r2, t.g(r16.a())});
    L5:
        if (r2 == null) goto L12;
        DelayChannelNotify r3 = (DelayChannelNotify) t.k(DelayChannelNotify.ADAPTER, r2);
        if (r3 == null) goto L12;
        b r12 = new b(t(r3, r16), r14, r16, r17);
        if (r(this, r12, 0, 2, null) == true) goto L13;
        INotifyInterceptor.Opt r4 = INotifyInterceptor.Opt.INTERCEPT;
        m().add(r12);
        m.l("ChannelNotifyInterceptor", "delayPbNotifyInterceptor, header: " + r16 + ", config: " + r12.a(), new Object[0]);
        d(this, i(this, r12, 0, 2, null), 0, 2, null);
        return r4;
    L13:
        return r1;
    L12:
        return r1;
    }

    private final long h(b r10, long r11) {
        if (p() == true) goto L5;
    L12:
        long r3 = Long.MAX_VALUE;
    L14:
        if (r10.a().getDelay_from_receive() <= 0) goto L21;
        long r5 = r10.a().getDelay_from_receive() - (r11 - r10.f());
        if (r3 > 0) goto L18;
    L19:
        r3 = r5;
        goto L21
    L18:
        if (r5 < r3) goto L19;
    L21:
        if (r10.a().getDelay_timeout() <= 0) goto L28;
        long r6 = r10.a().getDelay_timeout() - (r11 - r10.f());
        if (r3 > 0) goto L25;
    L26:
        r3 = r6;
        goto L28
    L25:
        if (r6 < r3) goto L26;
    L28:
        if (r3 <= 0) goto L30;
        return r3;
    L30:
        return this.b;
    L5:
        if (r10.a().getDelay_to_game_start() == false) goto L12;
        if (o() == false) goto L12;
        if (r10.a().getDelay_after_game() <= 0) goto L11;
        r3 = r10.a().getDelay_after_game() - (r11 - r10.c());
        goto L14
    L11:
        r3 = 0;
        goto L14
    }

    static /* synthetic */ long i(DelayChannelNotifyInterceptor r0, b r1, long r2, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = SystemClock.elapsedRealtime();
    L6:
        return r0.h(r1, r2);
    }

    private final ChannelDelayNotifyInterceptorConfig j() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_DELAY_NOTIFY_INTERCEPTOR);
        if ((r0 instanceof ChannelDelayNotifyInterceptorConfig) == true) goto L7;
        return null;
    L7:
        return (ChannelDelayNotifyInterceptorConfig) r0;
    }

    private final com.yy.base.event.kvo.helper.a k() {
        return (com.yy.base.event.kvo.helper.a) this.c.getValue();
    }

    private final long l(long r11) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = m().iterator();
        long r2 = 0;
    L4:
        if (r1.hasNext() == false) goto L11;
        b r4 = (b) r1.next();
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        long r5 = h(r4, r11);
        if (r5 < this.b) goto L7;
        if (r5 >= r2) goto L4;
        r2 = r5;
        goto L4
    L7:
        r0.add(r4);
        v(r4);
        goto L4
    L11:
        m().removeAll(r0);
        return r2;
    }

    private final CopyOnWriteArrayList<b> m() {
        return (CopyOnWriteArrayList) this.d.getValue();
    }

    private final Runnable n() {
        return (Runnable) this.e.getValue();
    }

    private final boolean o() {
        if (this.a.R2().yf().isParty3D() == true) goto L6;
        return true;
    L6:
        return this.a.M2().a().getLoadGameCompleted();
    }

    private final boolean p() {
        return this.a.R2().yf().isParty3D();
    }

    private final boolean q(b r9, long r10) {
        if (p() == false) goto L13;
        if (r9.a().getDelay_to_game_start() == false) goto L13;
        if (o() == true) goto L10;
        return false;
    L10:
        if (r9.a().getDelay_after_game() <= ((r10 - r9.c()) + this.b)) goto L13;
        return false;
    L13:
        if (r9.a().getDelay_from_receive() <= ((r10 - r9.f()) + this.b)) goto L16;
        return false;
    L16:
        if (r9.a().getDelay_timeout() <= ((r10 - r9.f()) + this.b)) goto L18;
        return false;
    L18:
        return true;
    }

    static /* synthetic */ boolean r(DelayChannelNotifyInterceptor r0, b r1, long r2, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = SystemClock.elapsedRealtime();
    L6:
        return r0.q(r1, r2);
    }

    private final ChannelDelayNotifyInterceptorConfig.DelayNotifyConfig t(DelayChannelNotify r12, a0 r13) {
        List r3 = r.e(new ChannelDelayNotifyInterceptorConfig.Service(r13.c(), r.e(Long.valueOf(r13.d()))));
        Boolean r0 = r12.delay_to_game_start;
        Intrinsics.checkNotNullExpressionValue(r0, "delayNotify.delay_to_game_start");
        boolean r4 = r0.booleanValue();
        Long r1 = r12.delay_after_game;
        Intrinsics.checkNotNullExpressionValue(r1, "delayNotify.delay_after_game");
        long r5 = r1.longValue();
        Long r2 = r12.delay_from_receive;
        Intrinsics.checkNotNullExpressionValue(r2, "delayNotify.delay_from_receive");
        long r7 = r2.longValue();
        Long r14 = r12.delay_timeout;
        Intrinsics.checkNotNullExpressionValue(r14, "delayNotify.delay_timeout");
        return new ChannelDelayNotifyInterceptorConfig.DelayNotifyConfig(r3, r4, r5, r7, r14.longValue());
    }

    private final void v(b r4) {
        m.l("ChannelNotifyInterceptor", "replayNotify, header: " + t.g(r4.b().a()) + ", config: " + r4.a(), new Object[0]);
        r4.e().a(r4.b(), r4.d());
    }

    @NotNull
    public final INotifyInterceptor.Opt f(@NotNull AndroidMessage<?, ?> r3, int r4, @NotNull a0 r5, @NotNull INotifyInterceptor.a r6) {
        Intrinsics.checkNotNullParameter(r3, "notify");
        Intrinsics.checkNotNullParameter(r5, "extra");
        Intrinsics.checkNotNullParameter(r6, "notifyReplay");
        INotifyInterceptor.Opt r0 = g(r3, r4, r5, r6);
        if (r0 != INotifyInterceptor.Opt.INTERCEPT) goto L5;
        return r0;
    L5:
        return e(r3, r4, r5, r6);
    }

    @KvoMethodAnnotation(name = "kvo_party_3d_in_game_completed", sourceClass = Party3dData.class)
    public final void on3DGameLoadCompleted(@Nullable com.yy.base.event.kvo.b r4) {
        boolean r0 = true;
        if (r4 == null) goto L9;
        Party3dData r5 = (Party3dData) r4.t();
        if (r5 == null) goto L9;
        if (r5.getLoadGameCompleted() != true) goto L9;
    L10:
        if (r0 == false) goto L18;
        long r1 = SystemClock.elapsedRealtime();
        Iterator<T> r6 = m().iterator();
    L13:
        if (r6.hasNext() == false) goto L15;
        ((b) r6.next()).g(r1);
        goto L13
    L15:
        b();
        return;
    L18:
        return;
    L9:
        r0 = false;
        goto L10
    }

    public final void s() {
        m().clear();
        this.f = 0;
        u.Z(n());
    }

    public final void u() {
        Party3dData r0 = this.a.M2().a();
        k().d(r0);
    }
}
