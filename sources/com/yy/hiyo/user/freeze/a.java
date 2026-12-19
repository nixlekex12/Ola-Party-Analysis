package com.yy.hiyo.user.freeze;

import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.base.logger.m;
import com.yy.webservice.WebEnvSettings;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements com.yy.hiyo.user.base.freeze.a {

    @NotNull
    private static final C2390a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.user.freeze.a$a, reason: collision with other inner class name */
    private static final class C2390a {
        private C2390a() {
        }

        public /* synthetic */ C2390a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new C2390a(null);
    }

    public a() {
    }

    @Override // com.yy.hiyo.user.base.freeze.a
    public void LA(int r5) {
        m.l("UserFreezeService", "showAccountFreezeDialog", new Object[0]);
        WebEnvSettings r1 = new WebEnvSettings();
        r1.url = UriProvider.l(r5);
        r1.isShowBackBtn = false;
        r1.isFullScreen = true;
        r1.disablePullRefresh = true;
        r1.usePageTitle = false;
        r1.webWindowAnimator = false;
        r1.hideLastWindow = false;
        r1.webViewBackgroundColor = 0;
        ((h0) ServiceManagerProxy.getService(h0.class)).loadUrl(r1);
    }
}
