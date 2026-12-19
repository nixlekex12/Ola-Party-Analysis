package com.yy.hiyo.game.framework.container.ad;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.scwang.smartrefresh.layout.util.b;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.GameMatchAdData;
import com.yy.appbase.unifyconfig.config.o4;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.h;
import com.yy.socialplatformbase.callback.t;
import com.yy.socialplatformbase.data.AdShowConfigData;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameMatchAdHandler {

    @NotNull
    private final Context a;

    @NotNull
    private final j b;

    @Nullable
    private com.yy.hiyo.game.framework.callback.a c;

    @NotNull
    private final String d;

    public static final class a extends t<GameMatchAdHandler> {
        final /* synthetic */ GameMatchAdHandler b;
        final /* synthetic */ int c;

        a(GameMatchAdHandler r1, int r2) {
            this.b = r1;
            this.c = r2;
            super(r1);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(@NotNull com.yy.socialplatformbase.data.a r4) {
            Intrinsics.checkNotNullParameter(r4, "adEntity");
            m.l(GameMatchAdHandler.b(this.b), "load add success,ad:%s ，adid:%s", new Object[]{r4, Integer.valueOf(this.c)});
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "error");
            String r5 = p1.p("load banner ad fail,code:%d,error:%s,adid:%s, tag", new Object[]{Integer.valueOf(r3), r4, Integer.valueOf(this.c)});
            if (g.f == false) goto L5;
            ToastUtils.q(g.b, r5, 0);
        L5:
            GameMatchAdHandler r6 = o().get();
            if (r6 == null) goto L11;
            YYRelativeLayout r7 = GameMatchAdHandler.a(r6);
            if (r7 == null) goto L12;
            r7.setVisibility(8);
            return;
        L12:
            return;
        }
    }

    public GameMatchAdHandler(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.b = k.b(new GameMatchAdHandler$mBannerContainer$2(this));
        this.d = "GameMatchAdHandler";
    }

    public static final /* synthetic */ YYRelativeLayout a(GameMatchAdHandler r0) {
        return r0.d();
    }

    public static final /* synthetic */ String b(GameMatchAdHandler r0) {
        return r0.d;
    }

    private final YYRelativeLayout d() {
        return (YYRelativeLayout) this.b.getValue();
    }

    private final void f(int r7) {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(b.b(320.0f), b.b(50.0f));
        if (r7 <= 1) goto L5;
        int r2 = (int) (Math.random() * ((double) 2));
    L6:
        m.l(this.d, "initBannerLayer bannerPos " + r7 + "  randomIndex " + r2, new Object[0]);
        if (r2 != 1) goto L9;
        int r8 = 12;
    L10:
        r0.addRule(r8);
        r0.addRule(14);
        d().setGravity(81);
        YYRelativeLayout r9 = d();
        if (r9.getParent() != null) goto L13;
    L21:
        com.yy.hiyo.game.framework.callback.a r10 = this.c;
        if (r10 == null) goto L29;
        ViewGroup r11 = r10.getContainer();
        if (r11 == null) goto L30;
        r11.addView(d(), r0);
        return;
    L30:
        return;
    L29:
        return;
    L13:
        if ((r9.getParent() instanceof ViewGroup) == false) goto L21;
        ViewParent r1 = r9.getParent();     // Catch: Exception -> L16
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L16
        ((ViewGroup) r1).removeView(r9);     // Catch: Exception -> L16
    L16:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L21;
        throw e;
    L9:
        r8 = 10;
        goto L10
    L5:
        r2 = r7;
        goto L6
    }

    private final boolean g() {
        int r0 = o4.c.b();
        if (com.yy.appbase.account.b.u() == true) goto L5;
    L8:
        return false;
    L5:
        if (d1.l("game_match_banner_ad_request_time", 0) >= r0) goto L8;
        return true;
    }

    private final void i(int r8, int r9, String r10) {
        m.l(this.d, "show banner ad params:%s", new Object[]{Integer.valueOf(r8)});
        if (g() == false) goto L7;
        d1.w("game_match_banner_ad_request_time", d1.l("game_match_banner_ad_request_time", 0) + 1);
        return;
    L7:
        if (a1.f().g() != 1) goto L9;
        return;
    L9:
        f(r9);
        if (r8 == (-1)) goto L17;
        d().setVisibility(0);
        if (g.f == false) goto L14;
        d().setBackgroundColor(x0.b(R.color.red_ff40_40a));
    L14:
        AdShowConfigData r6 = new AdShowConfigData();
        r6.setBannerType(4);
        r6.setUrls(r.e(r10));
        a r4 = new a(this, r8);
        h r1 = (h) ServiceManagerProxy.getService(h.class);
        if (r1 == null) goto L19;
        r1.xc(r8, d(), r4, true, r6);
        return;
    L19:
        return;
    L17:
        d().setVisibility(8);
    }

    @NotNull
    public final Context c() {
        return this.a;
    }

    public final void e(int r3) {
        h r0 = (h) ServiceManagerProxy.getService(h.class);
        if (r0 == null) goto L5;
        r0.oq(r3);
    L5:
        d().setVisibility(8);
        YYRelativeLayout r4 = d();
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

    public final void j(@NotNull GameMatchAdData r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "bean");
        Intrinsics.checkNotNullParameter(r3, "iconUrl");
        i(r2.getBannerId(), r2.getBannerPos(), r3);
    }
}
