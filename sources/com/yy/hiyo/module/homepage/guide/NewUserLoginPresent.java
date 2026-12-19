package com.yy.hiyo.module.homepage.guide;

import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.abtest.newab.d;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvomodule.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.i5;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.webservice.WebEnvSettings;
import java.net.URLEncoder;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class NewUserLoginPresent extends BasePresenter<h> implements t {

    @NotNull
    private final String a;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> b;

    public NewUserLoginPresent() {
        this.a = "NewUserLoginPresent";
        this.b = com.yy.appbase.safelivedata.a.m.a(Boolean.FALSE);
    }

    public static /* synthetic */ void Xe(Ref$LongRef r0, Ref$ObjectRef r1) {
        ef(r0, r1);
    }

    public static /* synthetic */ void Ye(NewUserLoginPresent r0) {
        bf(r0);
    }

    private final void af() {
        if (com.yy.appbase.account.b.s() == true) goto L5;
        return;
    L5:
        u.r(new a(this), 5000);
    }

    private static final void bf(NewUserLoginPresent r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        String r4 = d1.o("facebook_deeplink");
        Intrinsics.checkNotNullExpressionValue(r4, "deepLink");
        boolean r1 = true;
        if (r4.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L18;
        String r5 = Uri.parse(r4).getQueryParameter("game_id");
        if (r5 != null) goto L10;
    L13:
        if (r1 == true) goto L19;
        GameInfo r6 = ((i) ServiceManagerProxy.c().U(i.class)).getGameInfoByGid(r5);
        if (r6 == null) goto L20;
        ((IGameService) ServiceManagerProxy.c().U(IGameService.class)).Wf(r6, GameDownloadInfo.DownloadType.silent);
        return;
    L20:
        return;
    L19:
        return;
    L10:
        if (r5.length() == 0) goto L13;
        r1 = false;
        goto L13
    L18:
        return;
    L5:
        r0 = false;
        goto L6
    }

    private final void cf() {
        String r1 = d1.o("key_guide_login_gameid");
        Intrinsics.checkNotNullExpressionValue(r1, "getStringValue(KEY_GUIDE_LOGIN_GAMEID)");
        if (r1.length() <= 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == true) goto L8;
    L12:
        df();
    L14:
        if (Ze() == false) goto L17;
        d1.y("key_guide_login_gameid", "");
        return;
    L17:
        return;
    L8:
        if (com.yy.appbase.account.b.r() == true) goto L12;
        if (Ze() == false) goto L12;
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(com.yy.base.env.a.a() + "game/jumpGame?autoMatch=true&gameId=" + d1.o("key_guide_login_gameid") + "&openGameSource=7");
        goto L14
    L5:
        r2 = false;
        goto L6
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.String] */
    private final void df() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GUEST_LOGIN_CONFIG);
        final Ref$ObjectRef r1 = new Ref$ObjectRef();
        r1.element = "";
        if ((r0 instanceof i5) == false) goto L5;
        r1.element = ((i5) r0).a();
    L5:
        boolean r2 = false;
        boolean r3 = d1.g("key_has_guest_home_popwindow", false);
        if (Ze() == true) goto L8;
        return;
    L8:
        if (((CharSequence) r1.element).length() != 0) goto L10;
        r2 = true;
    L10:
        if (r2 == true) goto L18;
        if (r3 == false) goto L13;
        return;
    L13:
        if (com.yy.appbase.account.b.r() == false) goto L20;
        final Ref$LongRef r4 = new Ref$LongRef();
        u.q(new b(r4, r1));
        return;
    L20:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void ef(Ref$LongRef r8, Ref$ObjectRef r9) {
        Intrinsics.checkNotNullParameter(r8, "$hasPlayGameTime");
        Intrinsics.checkNotNullParameter(r9, "$deepLink");
        Iterator<GameInfo> r0 = ((i) ServiceManagerProxy.getService(i.class)).getAllGameInfoList().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        GameInfo r1 = r0.next();
        long r4 = r8.element + ((com.yy.hiyo.game.kvomodule.b) e.i(com.yy.hiyo.game.kvomodule.b.class)).P(r1.gid);
        r8.element = r4;
        if (r4 < 2) goto L4;
    L8:
        if (r8.element < 2) goto L17;
        WebEnvSettings r10 = new WebEnvSettings();
        r10.url = t1.a(UriProvider.o0(), "deeplink", URLEncoder.encode((String) r9.element));
        r10.isShowBackBtn = false;
        r10.isFullScreen = true;
        r10.disablePullRefresh = true;
        r10.usePageTitle = false;
        r10.webViewBackgroundColor = x0.b(R.color.transparent);
        r10.webWindowAnimator = false;
        r10.hideLastWindow = false;
        h0 r11 = (h0) ServiceManagerProxy.getService(h0.class);
        if (r11 == null) goto L12;
        r11.loadUrl(r10);
    L12:
        d1.u("key_has_guest_home_popwindow", true);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60086809").p("function_id", "pop_ups_show"));
        return;
    }

    public final boolean Ze() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GUEST_LOGIN_CONFIG);
        boolean r1 = r0 instanceof i5;
        if (r1 == false) goto L5;
        String r2 = ((i5) r0).a();
    L6:
        String r3 = Uri.parse(d1.o("facebook_deeplink")).getQueryParameter("game_id");
        String r4 = Uri.parse(r2).getQueryParameter("game_id");
        if (r1 == true) goto L9;
        return false;
    L9:
        if (p1.G(r3) == true) goto L11;
        return false;
    L11:
        if (kotlin.text.h.A(r3, r4, false, 2, null) == true) goto L13;
        return false;
    L13:
        if (Intrinsics.c(d.P.getTest(), com.yy.appbase.abtest.newab.a.f) == false) goto L19;
        return true;
    L19:
        return false;
    L5:
        r2 = "";
        goto L6
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        if (r2.a != com.yy.framework.core.e.q) goto L12;
        com.yy.appbase.safelivedata.a<Boolean> r3 = this.b;
        if (com.yy.appbase.account.b.r() == true) goto L7;
    L9:
        boolean r0 = false;
    L10:
        r3.n(Boolean.valueOf(r0));
        return;
    L7:
        if (Ze() == false) goto L9;
        r0 = true;
        goto L10
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onInit(@NotNull h r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
        af();
        com.yy.appbase.safelivedata.a<Boolean> r3 = this.b;
        if (com.yy.appbase.account.b.r() == true) goto L5;
    L7:
        boolean r0 = false;
    L8:
        r3.n(Boolean.valueOf(r0));
        z.i().p(com.yy.framework.core.e.q, this);
        return;
    L5:
        if (Ze() == false) goto L7;
        r0 = true;
        goto L8
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onShow() {
        cf();
    }
}
