package com.yy.game.gamemodule.pkgame.gameresult.ad;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.u4;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.h;
import com.yy.socialplatformbase.callback.b;
import com.yy.socialplatformbase.callback.c;
import com.yy.socialplatformbase.data.AdShowConfigData;
import java.util.List;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class BannerAdHandler {

    @NotNull
    private final Context a;

    @NotNull
    private final j b;

    @Nullable
    private com.yy.hiyo.game.framework.callback.a c;

    @NotNull
    private final String d;

    public static final class a implements c {
        final /* synthetic */ BannerAdHandler a;
        final /* synthetic */ int b;
        final /* synthetic */ com.yy.hiyo.game.service.bean.j c;

        a(BannerAdHandler r1, int r2, com.yy.hiyo.game.service.bean.j r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void a() {
            b.i(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
            b.k(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void c(long r1, long r3) {
            b.d(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void d() {
            b.e(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void e(long r1, long r3) {
            b.f(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void f(long r1, long r3) {
            b.h(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        @NotNull
        public Map<String, String> g() {
            return com.yy.hiyo.game.service.bean.b.a(this.c);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void h() {
            b.n(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ String i() {
            return b.b(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void j() {
            b.o(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
            b.g(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ int l() {
            return b.a(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void m() {
            b.m(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(@NotNull com.yy.socialplatformbase.data.a r4) {
            Intrinsics.checkNotNullParameter(r4, "adEntity");
            m.l(this.a.d(), "load add success,ad:%s ，adid:%s", new Object[]{r4, Integer.valueOf(this.b)});
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "error");
            String r5 = p1.p("load banner ad fail,code:%d,error:%s,adid:%s, tag", new Object[]{Integer.valueOf(r3), r4, Integer.valueOf(this.b)});
            if (g.f == false) goto L5;
            ToastUtils.q(this.a.b(), r5, 0);
        L5:
            BannerAdHandler.a(this.a).setVisibility(8);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onInterstitialDismissed() {
            b.l(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoClosed() {
            b.p(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoCompleted() {
            b.q(this);
        }
    }

    public BannerAdHandler(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.b = k.b(new BannerAdHandler$mBannerContainer$2(this));
        this.d = "BannerAdHandler";
    }

    public static final /* synthetic */ YYRelativeLayout a(BannerAdHandler r0) {
        return r0.c();
    }

    private final YYRelativeLayout c() {
        return (YYRelativeLayout) this.b.getValue();
    }

    private final void f(int r4) {
        int r0 = w0.i();
        if (r4 != 0) goto L5;
        int r1 = 78;
    L6:
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(r0 - w0.d(r1), com.scwang.smartrefresh.layout.util.b.b(50.0f));
        if (r4 != 1) goto L9;
        int r5 = 12;
    L10:
        r2.addRule(r5);
        r2.addRule(14);
        c().setGravity(81);
        YYRelativeLayout r6 = c();
        if (r6.getParent() != null) goto L13;
    L21:
        com.yy.hiyo.game.framework.callback.a r7 = this.c;
        if (r7 == null) goto L29;
        ViewGroup r8 = r7.getContainer();
        if (r8 == null) goto L30;
        r8.addView(c(), r2);
        return;
    L30:
        return;
    L29:
        return;
    L13:
        if ((r6.getParent() instanceof ViewGroup) == false) goto L21;
        ViewParent r3 = r6.getParent();     // Catch: Exception -> L16
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L16
        ((ViewGroup) r3).removeView(r6);     // Catch: Exception -> L16
    L16:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L21;
        throw e;
    L9:
        r5 = 10;
        goto L10
    L5:
        r1 = 20;
        goto L6
    }

    private final boolean g() {
        int r0 = u4.c.b();
        if (com.yy.appbase.account.b.u() == true) goto L5;
    L8:
        return false;
    L5:
        if (d1.l("game_result_banner_ad_request_time", 0) >= r0) goto L8;
        return true;
    }

    @NotNull
    public final Context b() {
        return this.a;
    }

    @NotNull
    public final String d() {
        return this.d;
    }

    public final void e(int r3) {
        h r0 = (h) ServiceManagerProxy.getService(h.class);
        if (r0 == null) goto L5;
        r0.oq(r3);
    L5:
        c().setVisibility(8);
        YYRelativeLayout r4 = c();
        if (r4.getParent() != null) goto L8;
        return;
    L8:
        if ((r4.getParent() instanceof ViewGroup) == false) goto L19;
        ViewParent r1 = r4.getParent();     // Catch: Exception -> L11
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L11
        ((ViewGroup) r1).removeView(r4);     // Catch: Exception -> L11
        return;
    L11:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L21;
        throw e;
    L21:
        return;
    }

    public final void h(@Nullable com.yy.hiyo.game.framework.callback.a r1) {
        this.c = r1;
    }

    public final void i(@Nullable com.yy.hiyo.game.service.bean.j r12, int r13, int r14, @NotNull List<String> r15) {
        Intrinsics.checkNotNullParameter(r15, "gameUrls");
        m.l(this.d, "show banner ad params:%s", new Object[]{Integer.valueOf(r13)});
        if (g() == false) goto L7;
        d1.w("game_result_banner_ad_request_time", d1.l("game_result_banner_ad_request_time", 0) + 1);
        return;
    L7:
        if (a1.f().g() != 1) goto L9;
        return;
    L9:
        f(r14);
        if (r13 == (-1)) goto L14;
        c().setVisibility(0);
        AdShowConfigData r10 = new AdShowConfigData();
        r10.setBannerType(3);
        r10.setUrls(r15);
        h r5 = (h) ServiceManagerProxy.getService(h.class);
        if (r5 == null) goto L16;
        r5.xc(r13, c(), new a(this, r13, r12), true, r10);
        return;
    L16:
        return;
    L14:
        c().setVisibility(8);
    }
}
