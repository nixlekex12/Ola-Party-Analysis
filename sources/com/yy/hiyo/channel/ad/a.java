package com.yy.hiyo.channel.ad;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.zc;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.wallet.base.h;
import com.yy.socialplatformbase.callback.c;
import com.yy.socialplatformbase.data.AdvertiseType;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final a a = null;
    private static int b;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.ad.a$a, reason: collision with other inner class name */
    public static final class C1204a implements c {
        final /* synthetic */ int a;
        final /* synthetic */ Function0<Unit> b;
        final /* synthetic */ Function0<Unit> c;

        C1204a(int r1, Function0<Unit> r2, Function0<Unit> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void a() {
            com.yy.socialplatformbase.callback.b.i(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.k(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void c(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.d(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void d() {
            com.yy.socialplatformbase.callback.b.e(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void e(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.f(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void f(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.h(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ Map g() {
            return com.yy.socialplatformbase.callback.b.c(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void h() {
            com.yy.socialplatformbase.callback.b.n(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ String i() {
            return com.yy.socialplatformbase.callback.b.b(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void j() {
            com.yy.socialplatformbase.callback.b.o(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.g(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ int l() {
            return com.yy.socialplatformbase.callback.b.a(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void m() {
            com.yy.socialplatformbase.callback.b.m(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(@Nullable com.yy.socialplatformbase.data.a r1) {
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r3, @Nullable String r4) {
            m.l("ChannelAdHelper", "onError { " + r3 + ", " + r4 + " }", new Object[0]);
            Function0<Unit> r5 = this.c;
            if (r5 == null) goto L6;
            r5.invoke();
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onInterstitialDismissed() {
            m.l("ChannelAdHelper", "onInterstitialDismissed", new Object[0]);
            a.a(this.a);
            Function0<Unit> r0 = this.b;
            if (r0 == null) goto L6;
            r0.invoke();
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onRewardedVideoClosed() {
            m.l("ChannelAdHelper", "onRewardedVideoClosed", new Object[0]);
            a.a(this.a);
            Function0<Unit> r0 = this.b;
            if (r0 == null) goto L6;
            r0.invoke();
            return;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoCompleted() {
            com.yy.socialplatformbase.callback.b.q(this);
        }
    }

    static {
        a = new a();
    }

    private a() {
    }

    @JvmStatic
    public static final void a(int r3) {
        ((h) ServiceManagerProxy.getService(h.class)).el(r3, AdvertiseType.interstitial.type, null);
    }

    @JvmStatic
    public static final int b(@NotNull ChannelPluginData r1) {
        Intrinsics.checkNotNullParameter(r1, "pluginData");
        if (r1.isVideoMode() == false) goto L5;
    L11:
        Integer r2 = zc.c.f();
        if (r2 != null) goto L17;
        return 1019;
    L17:
        return r2.intValue();
    L5:
        if (ChannelDefine.k(r1.mode) == true) goto L11;
        r2 = zc.c.g();
        if (r2 != null) goto L17;
        return 1018;
    }

    @JvmStatic
    public static final int d() {
        Integer r0 = zc.c.i();
        if (r0 != null) goto L7;
        return 1020;
    L7:
        return r0.intValue();
    }

    @JvmStatic
    public static final void f(int r2, @Nullable Function0<Unit> r3, @Nullable Function0<Unit> r4) {
        ((h) ServiceManagerProxy.getService(h.class)).x9(r2, null, new C1204a(r2, r3, r4));
    }

    public static /* synthetic */ void g(int r1, Function0 r2, Function0 r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = null;
    L8:
        f(r1, r2, r3);
    }

    public final int c() {
        return b;
    }

    public final void e() {
        b++;
    }

    public final void h() {
        b = 0;
    }
}
