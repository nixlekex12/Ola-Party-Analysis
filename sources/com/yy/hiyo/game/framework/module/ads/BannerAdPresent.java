package com.yy.hiyo.game.framework.module.ads;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.core.base.BaseGamePresenter;
import com.yy.hiyo.game.framework.core.base.GameMvpContext;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.wallet.base.h;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class BannerAdPresent extends BaseGamePresenter {

    @NotNull
    private final String i;
    private YYRelativeLayout j;
    private int k;

    @SourceDebugExtension
    public final class a implements IGameCallAppHandler {
        final /* synthetic */ BannerAdPresent a;

        public a(BannerAdPresent r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public <E> void callApp(E r3, @NotNull IComGameCallAppCallBack r4) {
            Intrinsics.checkNotNullParameter(r4, "callback");
            h r5 = (h) ServiceManagerProxy.getService(h.class);
            if (r5 == null) goto L5;
            r5.oq(this.a.nf());
        L5:
            this.a.rf(-1);
            YYRelativeLayout r6 = BannerAdPresent.kf(this.a);
            YYRelativeLayout r7 = null;
            if (r6 != null) goto L8;
            Intrinsics.x("mBannerContainer");
            r6 = null;
        L8:
            r6.setVisibility(8);
            YYRelativeLayout r8 = BannerAdPresent.kf(this.a);
            if (r8 != null) goto L11;
            Intrinsics.x("mBannerContainer");
        L13:
            if (r7.getParent() != null) goto L15;
            return;
        L15:
            if ((r7.getParent() instanceof ViewGroup) == false) goto L26;
            ViewParent r9 = r7.getParent();     // Catch: Exception -> L18
            Intrinsics.f(r9, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L18
            ((ViewGroup) r9).removeView(r7);     // Catch: Exception -> L18
            return;
        L18:
            e = move-exception;
            m.e("removeSelfFromParent", e);
            if (com.yy.base.g.f == false) goto L28;
            throw e;
        L28:
            return;
        L26:
            return;
        L11:
            r7 = r8;
            goto L13
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public CocosProxyType getEvent() {
            return CocosProxyType.hideBannerAd;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public CocosProxyType getEventCallback() {
            return null;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public int getPriority() {
            return IGameCallAppHandler.DefaultImpls.getPriority(this);
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @NotNull
        public String getType() {
            return "hg.hideBannerAd";
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public String getTypeCallback() {
            return null;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public boolean isBypass() {
            return IGameCallAppHandler.DefaultImpls.isBypass(this);
        }
    }

    public final class b implements IGameCallAppHandler {
        final /* synthetic */ BannerAdPresent a;

        public b(BannerAdPresent r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public <E> void callApp(E r2, @NotNull IComGameCallAppCallBack r3) {
            Intrinsics.checkNotNullParameter(r3, "callback");
            if ((r2 instanceof String) == false) goto L6;
            BannerAdPresent.mf(this.a, (String) r2, r3);
            return;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public CocosProxyType getEvent() {
            return CocosProxyType.showBannerAd;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public CocosProxyType getEventCallback() {
            return CocosProxyType.showBannerAdCallback;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public int getPriority() {
            return IGameCallAppHandler.DefaultImpls.getPriority(this);
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @NotNull
        public String getType() {
            return "hg.showBannerAd";
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public String getTypeCallback() {
            return "hg.showBannerAd.callback";
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public boolean isBypass() {
            return true;
        }
    }

    public static final class c extends com.yy.hiyo.game.framework.module.ads.a {
        final /* synthetic */ BannerAdPresent b;
        final /* synthetic */ int c;
        final /* synthetic */ IComGameCallAppCallBack d;

        c(BannerAdPresent r1, int r2, IComGameCallAppCallBack r3, j r4) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
            super(r4);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(@NotNull com.yy.socialplatformbase.data.a r5) {
            Intrinsics.checkNotNullParameter(r5, "adEntity");
            m.l(BannerAdPresent.lf(this.b), "load add success,ad:%s ，adid:%s", new Object[]{r5, Integer.valueOf(this.c)});
            JSONObject r6 = com.yy.base.utils.json.a.e();
            r6.put("errCode", 0);
            r6.put("errMsg", "");
            IComGameCallAppCallBack r0 = this.d;
            if (r0 == null) goto L6;
            r0.callGame(r6.toString());
            return;
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "error");
            String r6 = p1.p("load banner ad fail,code:%d,error:%s,adid:%s, tag", new Object[]{Integer.valueOf(r4), r5, Integer.valueOf(this.c)});
            JSONObject r7 = new JSONObject();
            r7.put("errCode", -1);
            r7.put("errMsg", r6);
            IComGameCallAppCallBack r0 = this.d;
            if (r0 == null) goto L6;
            r0.callGame(r7.toString());
        L6:
            if (com.yy.base.g.f == false) goto L9;
            ToastUtils.q(this.b.getEnv().getContext(), r6, 0);
            return;
        }
    }

    public BannerAdPresent() {
        this.i = "GameBannerAdPresent";
        this.k = -1;
    }

    public static final /* synthetic */ YYRelativeLayout kf(BannerAdPresent r0) {
        return r0.j;
    }

    public static final /* synthetic */ String lf(BannerAdPresent r0) {
        return r0.i;
    }

    public static final /* synthetic */ void mf(BannerAdPresent r0, String r1, IComGameCallAppCallBack r2) {
        r0.pf(r1, r2);
    }

    private final void pf(String r8, IComGameCallAppCallBack r9) {
        m.l(this.i, "show banner ad params:%s", new Object[]{r8});
        if (r8 != null) goto L8;
        JSONObject r10 = com.yy.base.utils.json.a.e();
        r10.put("errCode", -1);
        r10.put("errMsg", "params is null");
        if (r9 == null) goto L29;
        r9.callGame(r10.toString());
        return;
    L29:
        return;
    L8:
        JSONObject r11 = com.yy.base.utils.json.a.f(r8);
        int r5 = r11.optInt("adUnitId");
        qf(r11.optInt("position", 0));
        if (r5 == (-1)) goto L25;
        YYRelativeLayout r12 = this.j;
        YYRelativeLayout r0 = null;
        if (r12 != null) goto L13;
        Intrinsics.x("mBannerContainer");
        r12 = null;
    L13:
        r12.setVisibility(0);
        if (com.yy.base.utils.g.d() == true) goto L16;
    L18:
        this.k = r5;
        h r13 = (h) ServiceManagerProxy.getService(h.class);
        if (r13 == null) goto L30;
        YYRelativeLayout r3 = this.j;
        if (r3 != null) goto L23;
        Intrinsics.x("mBannerContainer");
    L24:
        r13.Za(r5, r0, new c(this, r5, r9, Ze()), true);
        return;
    L23:
        r0 = r3;
        goto L24
    L30:
        return;
    L16:
        if (com.yy.appbase.envsetting.a.j().l() == false) goto L18;
        r5 = 9997;
        goto L18
    L25:
        JSONObject r14 = com.yy.base.utils.json.a.e();
        r14.put("errCode", -1);
        r14.put("errMsg", "ad id is empty!");
        if (r9 == null) goto L32;
        r9.callGame(r14.toString());
        return;
    }

    private final void qf(int r5) {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, com.scwang.smartrefresh.layout.util.b.b(50.0f));
        r0.addRule(14);
        YYRelativeLayout r1 = null;
        if (r5 != 1) goto L8;
        YYRelativeLayout r6 = this.j;
        if (r6 != null) goto L7;
        Intrinsics.x("mBannerContainer");
        r6 = null;
    L7:
        r6.setGravity(49);
        int r7 = 10;
    L12:
        r0.addRule(r7);
        YYRelativeLayout r8 = this.j;
        if (r8 != null) goto L15;
        Intrinsics.x("mBannerContainer");
        r8 = null;
    L15:
        ViewParent r9 = r8.getParent();
        if ((r9 instanceof ViewGroup) == false) goto L21;
        ViewGroup r10 = (ViewGroup) r9;
        YYRelativeLayout r3 = this.j;
        if (r3 != null) goto L20;
        Intrinsics.x("mBannerContainer");
        r3 = null;
    L20:
        r10.removeView(r3);
    L21:
        com.yy.hiyo.game.framework.core.gameview.e<? extends com.yy.hiyo.game.framework.core.gameview.b> r11 = af().a;
        if (r11 == null) goto L33;
        com.yy.hiyo.game.framework.core.gameview.b r12 = r11.q();
        if (r12 == null) goto L34;
        ViewGroup r13 = r12.getFunContainer();
        if (r13 == null) goto L35;
        YYRelativeLayout r4 = this.j;
        if (r4 != null) goto L30;
        Intrinsics.x("mBannerContainer");
    L31:
        r13.addView(r1, r0);
        return;
    L30:
        r1 = r4;
        goto L31
    L35:
        return;
    L34:
        return;
    L33:
        return;
    L8:
        YYRelativeLayout r14 = this.j;
        if (r14 != null) goto L11;
        Intrinsics.x("mBannerContainer");
        r14 = null;
    L11:
        r14.setGravity(81);
        r7 = 12;
        goto L12
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter, com.yy.hiyo.game.base.module.ISupportHandler
    @NotNull
    public IGameCallAppHandler[] getSupportHandler() {
        return new IGameCallAppHandler[]{new b(this), new a(this)};
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter
    public void hf(@NotNull GameMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.hf(r2);
        this.j = new YYRelativeLayout(getEnv().getContext());
    }

    public final int nf() {
        return this.k;
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        YYRelativeLayout r0 = this.j;
        if (r0 != null) goto L6;
        Intrinsics.x("mBannerContainer");
        r0 = null;
    L6:
        if (r0.getParent() != null) goto L8;
        return;
    L8:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L19;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L11
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L11
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L11
        return;
    L11:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L21;
        throw e;
    L21:
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        hf((GameMvpContext) r1);
    }

    public final void rf(int r1) {
        this.k = r1;
    }
}
