package com.yy.hiyo.wallet.base.action;

import android.os.Message;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.d;
import com.yy.framework.core.v;
import com.yy.webservice.WebEnvSettings;

/* JADX INFO: loaded from: classes9.dex */
public class a {

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.base.action.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C2455a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ActivityAction.LinkShowType.values().length];
            a = r0;
            r0[ActivityAction.LinkShowType.DIALOG.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[ActivityAction.LinkShowType.NEW_WINDOW.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[ActivityAction.LinkShowType.TRANSPARENT_H5.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[ActivityAction.LinkShowType.NOTHING.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    private a() {
    }

    public static a a() {
        return new a();
    }

    private void c(ActivityAction r6) {
        m.l("ActionManager", "openTransparentWebView %s", new Object[]{r6});
        WebEnvSettings r1 = new WebEnvSettings();
        r1.url = r6.linkUrl;
        r1.isShowBackBtn = true;
        r1.isFullScreen = true;
        r1.disablePullRefresh = true;
        r1.usePageTitle = false;
        r1.webViewBackgroundColor = x0.b(R.color.common_pressed);
        r1.webWindowAnimator = false;
        r1.hideLastWindow = false;
        r1.type = r6.originType;
        ((h0) ServiceManagerProxy.d().U(h0.class)).loadUrl(r1);
    }

    private void d(ActivityAction r4) {
        m.l("ActionManager", "openWebDialog %s", new Object[]{r4});
        Message r0 = Message.obtain();
        r0.what = d.SHOW_PANEL_DIALOG_WEB_VIEW;
        r0.obj = r4.linkUrl;
        v.r().v(r0);
    }

    private void e(ActivityAction r4) {
        m.l("ActionManager", "openWebWindow %s", new Object[]{r4});
        if (r4.linkUrl.startsWith("http") == false) goto L5;
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = r4.linkUrl;
        r0.title = r4.title;
        r0.type = r4.originType;
        ((h0) ServiceManagerProxy.d().U(h0.class)).loadUrl(r0);
        return;
    L5:
        ((i0) ServiceManagerProxy.d().U(i0.class)).nO(r4.linkUrl);
    }

    public void b(ActivityAction r3) {
        if (r.e(r3.linkUrl) == false) goto L5;
        return;
    L5:
        if (com.yy.base.env.a.b(r3.linkUrl) == false) goto L7;
        ((i0) ServiceManagerProxy.d().U(i0.class)).nO(r3.linkUrl);
        return;
    L7:
        int r0 = C2455a.a[r3.linkType.ordinal()];
        if (r0 != 1) goto L10;
        d(r3);
        return;
    L10:
        if (r0 != 2) goto L12;
        e(r3);
        return;
    L12:
        if (r0 != 3) goto L22;
        c(r3);
        return;
    }
}
