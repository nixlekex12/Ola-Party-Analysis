package com.yy.hiyo.game.framework.module.common.comhandlers;

import android.graphics.Color;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.webservice.WebEnvSettings;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class t0 implements IGameCallAppHandler {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public t0() {
    }

    public static /* synthetic */ void a(Object r0) {
        b(r0);
    }

    private static final void b(Object r7) {
        JSONObject r8 = com.yy.base.utils.json.a.f((String) r7);
        String r0 = r8.optString(RemoteMessageConst.Notification.URL);
        String r1 = r8.optString("title");
        int r2 = r8.optInt("orientation");
        String r3 = r8.optString("backgroundColor");
        boolean r4 = r8.optBoolean("isFullScreen");
        boolean r9 = r8.optBoolean("isShowNavigationBar", true);
        if (com.yy.base.utils.p1.E(r0) == false) goto L5;
        return;
    L5:
        WebEnvSettings r5 = new WebEnvSettings();
        r5.url = r0;
        r5.title = r1;
        r5.isFullScreen = r4;
        r5.webWindowAnimator = false;
        if (r4 == false) goto L8;
        r5.disablePullRefresh = true;
        r5.usePageTitle = false;
        r5.isShowBackBtn = true;
        r5.isShowStatusBar = false;
        r5.isShowNavigationBar = r9;
    L8:
        if (r2 == 0) goto L12;
        if (r2 != 1) goto L14;
        r5.orientation = 0;
    L14:
        if (TextUtils.isEmpty(r3) == true) goto L18;
        int r10 = com.yy.base.utils.i.c("#00000000");
        r5.webViewBackgroundColor = r10;
        if (Color.alpha(r10) >= 255) goto L18;
        r5.hideLastWindow = false;
    L18:
        ((com.yy.appbase.service.h0) ServiceManagerProxy.c().U(com.yy.appbase.service.h0.class)).loadUrl(r5);
        return;
    L12:
        r5.orientation = 3;
        goto L14
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(final E r3, @NotNull IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.base.logger.m.l("OpenWebPageHandler", "callApp json:%s", new Object[]{r3});
        if ((r3 instanceof String) == false) goto L6;
        com.yy.base.taskexecutor.u.q(new s0(r3));
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.openWebView;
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
        return "hg.showWebPage";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
