package com.yy.hiyo.game.framework.module.ads;

import android.content.DialogInterface;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.core.base.BaseGamePresenter;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.wallet.base.h;
import com.yy.socialplatformbase.data.AdvertiseType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class InterstitialAdPresent extends BaseGamePresenter {

    @NotNull
    private final String i;

    @Nullable
    private m0 j;

    public final class InterstitialAdHandler implements IGameCallAppHandler {
        final /* synthetic */ InterstitialAdPresent a;

        public static final class a extends u.i {
            final /* synthetic */ InterstitialAdPresent a;

            a(InterstitialAdPresent r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if ((getArg() instanceof Boolean) == false) goto L8;
                Object r0 = getArg();
                Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Boolean");
                if (((Boolean) r0).booleanValue() == false) goto L9;
                InterstitialAdPresent.qf(this.a);
                return;
            L9:
                return;
            }
        }

        public static final class b extends com.yy.hiyo.game.framework.module.ads.a {
            final /* synthetic */ int b;
            final /* synthetic */ InterstitialAdPresent c;
            final /* synthetic */ InterstitialAdHandler d;
            final /* synthetic */ Function2<Integer, String, Unit> e;

            /* JADX WARN: Multi-variable type inference failed */
            b(int r1, InterstitialAdPresent r2, InterstitialAdHandler r3, Function2<? super Integer, ? super String, Unit> r4, j r5) {
                this.b = r1;
                this.c = r2;
                this.d = r3;
                this.e = r4;
                super(r5);
            }

            @Override // com.yy.socialplatformbase.callback.e
            public void n(@NotNull com.yy.socialplatformbase.data.a r4) {
                Intrinsics.checkNotNullParameter(r4, "adEntity");
                m.l(InterstitialAdPresent.pf(this.c), p1.p("cache interstitial ad success,adid:%d", new Object[]{Integer.valueOf(this.b)}), new Object[0]);
                InterstitialAdHandler.a(this.d, this.b, this.e, false);
            }

            @Override // com.yy.socialplatformbase.callback.e
            public void onError(int r3, @NotNull String r4) {
                Intrinsics.checkNotNullParameter(r4, "error");
                if (r3 != 0) goto L5;
                r3 = 200000;
            L5:
                String r5 = p1.p("cache interstitial ad fail!!!,code:%d, error:%s, adid:%d", new Object[]{Integer.valueOf(r3), r4, Integer.valueOf(this.b)});
                m.d(InterstitialAdPresent.pf(this.c), r5, new Object[0]);
                Function2<Integer, String, Unit> r6 = this.e;
                Intrinsics.checkNotNullExpressionValue(r5, "tips");
                r6.invoke(-1, r5);
            }
        }

        public static final class c extends com.yy.hiyo.game.framework.module.ads.a {
            final /* synthetic */ InterstitialAdPresent b;
            final /* synthetic */ int c;
            final /* synthetic */ Function2<Integer, String, Unit> d;

            /* JADX WARN: Multi-variable type inference failed */
            c(InterstitialAdPresent r1, int r2, Function2<? super Integer, ? super String, Unit> r3, j r4) {
                this.b = r1;
                this.c = r2;
                this.d = r3;
                super(r4);
            }

            @Override // com.yy.hiyo.game.framework.module.ads.a, com.yy.socialplatformbase.callback.c
            public void h() {
                m.l(InterstitialAdPresent.pf(this.b), "load Interstitial ad success,adid:%d", new Object[]{Integer.valueOf(this.c)});
            }

            @Override // com.yy.hiyo.game.framework.module.ads.a, com.yy.socialplatformbase.callback.c
            public void m() {
            }

            @Override // com.yy.socialplatformbase.callback.e
            public void n(@Nullable com.yy.socialplatformbase.data.a r1) {
            }

            @Override // com.yy.socialplatformbase.callback.e
            public void onError(int r3, @NotNull String r4) {
                Intrinsics.checkNotNullParameter(r4, "error");
                String r5 = p1.p("load Interstitial ad fail!!!,code:%d, error:%s , adid:%d", new Object[]{Integer.valueOf(r3), r4, Integer.valueOf(this.c)});
                m.d(InterstitialAdPresent.pf(this.b), r5, new Object[0]);
                Function2<Integer, String, Unit> r6 = this.d;
                Intrinsics.checkNotNullExpressionValue(r5, "tips");
                r6.invoke(-1, r5);
            }

            @Override // com.yy.hiyo.game.framework.module.ads.a, com.yy.socialplatformbase.callback.c
            public void onInterstitialDismissed() {
                super.onInterstitialDismissed();
                m.l(InterstitialAdPresent.pf(this.b), "load Interstitial ad success,adid:%d", new Object[]{Integer.valueOf(this.c)});
                this.d.invoke(0, "");
                super.m();
            }
        }

        public InterstitialAdHandler(InterstitialAdPresent r1) {
            this.a = r1;
        }

        public static final /* synthetic */ void a(InterstitialAdHandler r0, int r1, Function2 r2, boolean r3) {
            r0.b(r1, r2, r3);
        }

        private final void b(int r9, Function2<? super Integer, ? super String, Unit> r10, boolean r11) {
            m.l(InterstitialAdPresent.pf(this.a), "show Interstitial video ad params:%s", new Object[]{Integer.valueOf(r9)});
            if (r9 == (-1)) goto L8;
            boolean r0 = ((h) ServiceManagerProxy.getService(h.class)).z6(r9);
            h r12 = (h) ServiceManagerProxy.getService(h.class);
            if (r0 == true) goto L7;
            r12.el(r9, AdvertiseType.interstitial.getValue(), new b(r9, this.a, this, r10, this.a.Ze()));
            return;
        L7:
            r12.cx(r9, new c(this.a, r9, r10, this.a.Ze()));
            return;
        L8:
            r10.invoke(-1, "ad id not valid,adid:" + r9);
        }

        static /* synthetic */ void c(InterstitialAdHandler r0, int r1, Function2 r2, boolean r3, int r4, Object r5) {
            if ((r4 & 4) == 0) goto L5;
            r3 = true;
        L5:
            r0.b(r1, r2, r3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public <E> void callApp(E r10, @NotNull final IComGameCallAppCallBack r11) {
            Intrinsics.checkNotNullParameter(r11, "callback");
            final a r0 = new a(this.a);
            r0.setArg(Boolean.TRUE);
            final InterstitialAdPresent r2 = this.a;
            final Function0<Unit> r1 = new InterstitialAdPresent$InterstitialAdHandler$callApp$hideLoading$1(r0, r2);
            if ((r10 instanceof String) == false) goto L15;
            final Ref$IntRef r3 = new Ref$IntRef();
            r3.element = new JSONObject((String) r10).optInt("adUnitId");
            if (com.yy.base.utils.g.e() == false) goto L10;
            if (com.yy.appbase.envsetting.a.j().l() == false) goto L10;
            r3.element = 9998;
        L10:
            if (com.yy.base.utils.g.d() == true) goto L12;
        L14:
            int r4 = r3.element;
            final InterstitialAdPresent r12 = this.a;
            c(this, r4, new InterstitialAdPresent$InterstitialAdHandler$callApp$1(r1, r12, r3, r11), false, 4, null);
            goto L15
        L12:
            if (com.yy.appbase.envsetting.a.j().l() == false) goto L14;
            r3.element = 7777;
        L15:
            u.X(r0, 50);
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public CocosProxyType getEvent() {
            return null;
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
            return "hg.interstitialAdShow";
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @NotNull
        public String getTypeCallback() {
            return "hg.interstitialAdShow.callback";
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public boolean isBypass() {
            return true;
        }
    }

    public InterstitialAdPresent() {
        this.i = "GameInterstitialAdPresent";
    }

    public static /* synthetic */ void kf(InterstitialAdPresent r0, DialogInterface r1) {
        vf(r0, r1);
    }

    public static /* synthetic */ void lf(InterstitialAdPresent r0) {
        sf(r0);
    }

    public static final /* synthetic */ void mf(InterstitialAdPresent r0) {
        r0.rf();
    }

    public static final /* synthetic */ String nf(InterstitialAdPresent r0, Object... r1) {
        return r0.tf(r1);
    }

    public static final /* synthetic */ String pf(InterstitialAdPresent r0) {
        return r0.i;
    }

    public static final /* synthetic */ void qf(InterstitialAdPresent r0) {
        r0.uf();
    }

    private final void rf() {
        if (this.j != null) goto L5;
        return;
    L5:
        u.W(new c(this));
    }

    private static final void sf(InterstitialAdPresent r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.j == null) goto L10;
        com.yy.hiyo.game.framework.core.gameview.e<? extends com.yy.hiyo.game.framework.core.gameview.b> r2 = r1.af().a;
        if (r2 == null) goto L11;
        com.yy.framework.core.ui.dialog.frame.h r3 = r2.getDialogLinkManager();
        if (r3 == null) goto L12;
        r3.a();
        return;
    L12:
        return;
    L11:
        return;
    }

    private final String tf(Object... r8) {
        if (r8.length != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L10;
        return "{}";
    L10:
        if ((r8.length % 2) != 0) goto L12;
        boolean r1 = true;
    L13:
        if (r1 == false) goto L24;
        JSONObject r2 = new JSONObject();     // Catch: JSONException -> L20
        int r4 = 0;
    L16:
        if (r4 >= (r8.length - 1)) goto L18;
        r2.put(r8[r4].toString(), r8[r4 + 1]);     // Catch: JSONException -> L20
        r4 = r4 + 2;     // Catch: JSONException -> L20
        goto L16
    L18:
        String r9 = r2.toString();     // Catch: JSONException -> L20
        Intrinsics.checkNotNullExpressionValue(r9, "jsonObject.toString()");     // Catch: JSONException -> L20
        return r9;
    L20:
        e = move-exception;
        m.c(this.i, "formatJson", e, new Object[0]);
        return "{}";
    L24:
        throw new IllegalArgumentException("format json params is illegal".toString());
    L12:
        r1 = false;
        goto L13
    L5:
        r0 = false;
        goto L7
    }

    private final void uf() {
        com.yy.hiyo.game.framework.core.gameview.e<? extends com.yy.hiyo.game.framework.core.gameview.b> r0 = af().a;
        if (r0 == null) goto L5;
        com.yy.framework.core.ui.dialog.frame.h r1 = r0.getDialogLinkManager();
    L7:
        if (this.j != null) goto L9;
        this.j = new m0("", false, false, new b(this));
    L9:
        if (r1 == null) goto L12;
        r1.x(this.j);
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L7
    }

    private static final void vf(InterstitialAdPresent r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.j = null;
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter, com.yy.hiyo.game.base.module.ISupportHandler
    @NotNull
    public IGameCallAppHandler[] getSupportHandler() {
        return new IGameCallAppHandler[]{new InterstitialAdHandler(this)};
    }
}
