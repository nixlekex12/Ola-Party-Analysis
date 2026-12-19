package com.yy.webservice;

import android.os.Message;
import androidx.annotation.Nullable;
import com.yy.base.env.l;
import com.yy.base.g;
import com.yy.base.utils.p1;
import com.yy.framework.core.b;
import com.yy.framework.core.m;
import com.yy.framework.core.y;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.client.IWebServiceCallBack;
import com.yy.webservice.webwindow.webview.IWebIntentFilter;
import com.yy.webservice.webwindow.webview.IWebViewPermissionCallback;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public class WebController extends b implements WebDisplayController.ICallBack {
    private final ArrayList<IWebDisplayController> mCachedDisplayers;
    private IWebServiceCallBack mCallBack;
    private String mDefaultUa;
    private final ArrayList<IWebDisplayController> mDisplayers;
    private WebConfigure mWebConfigure;

    public WebController(m r2, String r3, WebConfigure r4, IWebServiceCallBack r5) {
        super(r2);
        this.mDisplayers = new ArrayList(5);
        this.mCachedDisplayers = new ArrayList(2);
        this.mDefaultUa = r3;
        this.mCallBack = r5;
        this.mWebConfigure = r4;
    }

    private IWebDisplayController createWebDisplayController(WebEnvSettings r14) {
        if (r14.isDialogLayer == false) goto L7;
        return new WebDisplayDialogController(getEnvironment(), r14, this.mWebConfigure, this, this.mDisplayers.size());
    L7:
        return new WebDisplayController(getEnvironment(), r14, this.mWebConfigure, this, this.mDisplayers.size());
    }

    @Override // com.yy.webservice.WebDisplayController.ICallBack
    public String appInfo() {
        IWebServiceCallBack r0 = this.mCallBack;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.appInfo();
    }

    @Override // com.yy.webservice.WebDisplayController.ICallBack
    public void cachedWhenWindowDetach(IWebDisplayController r6) {
        if (this.mCachedDisplayers.contains(r6) == true) goto L22;
        this.mCachedDisplayers.add(r6);
        if (g.a() != 3) goto L10;
        if (this.mCachedDisplayers.size() <= 3) goto L10;
    L8:
        boolean r0 = true;
    L18:
        if (r0 == false) goto L20;
        IWebDisplayController r1 = this.mCachedDisplayers.get(0);
        r1.releaseCache();
        this.mCachedDisplayers.remove(r1);
    L20:
        com.yy.base.logger.m.l("Web_WebController", "on webView cached, current size:%d, url:%s", new Object[]{Integer.valueOf(this.mCachedDisplayers.size()), r6.getWebEnvSettings().originUrl});
        return;
    L10:
        if (l.I() == false) goto L15;
        if (this.mCachedDisplayers.size() > 1) goto L8;
    L15:
        if (this.mCachedDisplayers.size() > 2) goto L8;
        r0 = false;
        goto L18
    }

    public void closeAllWindow() {
        ArrayList<IWebDisplayController> r0 = this.mDisplayers;
        monitor-enter(r0);
        Iterator<IWebDisplayController> r1 = this.mDisplayers.iterator();     // Catch: Throwable -> L16
        int r3 = 0;
    L6:
        if (r1.hasNext() == false) goto L13;
        IWebDisplayController r4 = r1.next();     // Catch: Throwable -> L16
        if (this.mDisplayers.size() != 1) goto L11;
        if (r3 != 0) goto L11;
        r4.closeWindow(true);     // Catch: Throwable -> L16
    L12:
        r3 = r3 + 1;     // Catch: Throwable -> L16
    L11:
        r4.closeWindow(false);     // Catch: Throwable -> L16
        goto L12
    L13:
        com.yy.base.logger.m.l("Web_WebController", "on webView added, current size:%d", new Object[]{Integer.valueOf(this.mDisplayers.size())});     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.webservice.WebDisplayController.ICallBack
    public void exited(IWebDisplayController r9, boolean r10, boolean r11) {
        ArrayList<IWebDisplayController> r0 = this.mDisplayers;
        monitor-enter(r0);
        this.mDisplayers.remove(r9);     // Catch: Throwable -> L17
        if (this.mDisplayers.size() <= 0) goto L7;
        ArrayList<IWebDisplayController> r1 = this.mDisplayers;     // Catch: Throwable -> L17
        IWebDisplayController r2 = r1.get(r1.size() - 1);     // Catch: Throwable -> L17
    L8:
        this.mCachedDisplayers.remove(r9);     // Catch: Throwable -> L17
        Object[] r5 = new Object[2];     // Catch: Throwable -> L17
        r5[0] = Integer.valueOf(this.mDisplayers.size());     // Catch: Throwable -> L17
        if (r9.getWebEnvSettings() == null) goto L11;
        String r12 = r9.getWebEnvSettings().originUrl;     // Catch: Throwable -> L17
    L12:
        r5[1] = r12;     // Catch: Throwable -> L17
        com.yy.base.logger.m.l("Web_WebController", "on webView destory, current size:%d, %s", r5);     // Catch: Throwable -> L17
        com.yy.base.logger.m.l("Web_WebController", "remove webView, current size:%d", new Object[]{Integer.valueOf(this.mCachedDisplayers.size())});     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        if (r2 == null) goto L22;
        r2.handleRefresh(r10, r11);
        return;
    L22:
        return;
    L11:
        r12 = "";
        goto L12
    L7:
        r2 = null;
    L17:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.webservice.WebDisplayController.ICallBack
    @Nullable
    public IWebIntentFilter getIntentFilter(String r2) {
        IWebServiceCallBack r0 = this.mCallBack;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getIntentFilter(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r1) {
        super.handleMessage(r1);
        ArrayList<IWebDisplayController> r2 = this.mDisplayers;
        if (r2 == null) goto L6;
        r2.size();
        return;
    }

    public void loadUrl(WebEnvSettings r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        IWebDisplayController r0 = null;
        if (this.mCachedDisplayers.size() <= 0) goto L22;
        Iterator<IWebDisplayController> r1 = this.mCachedDisplayers.iterator();
    L8:
        if (r1.hasNext() == false) goto L19;
        IWebDisplayController r2 = r1.next();
        if (p1.G(r2.getWebEnvSettings().originUrl) == false) goto L15;
        if (p1.k(r2.getWebEnvSettings().originUrl, r7.originUrl) == false) goto L15;
    L18:
        r0 = r2;
    L15:
        if (p1.G(r2.getWebEnvSettings().url) == false) goto L8;
        if (p1.k(r2.getWebEnvSettings().url, r7.url) == false) goto L8;
    L19:
        if (r0 == null) goto L22;
        this.mCachedDisplayers.remove(r0);
    L22:
        if (r0 != null) goto L40;
        if (p1.E(r7.defaultUa) == false) goto L26;
        String r3 = this.mDefaultUa;
    L27:
        r7.defaultUa = r3;
        IWebDisplayController r4 = createWebDisplayController(r7);
        if (r7.isDelayShow == false) goto L30;
        r4.delayShowWebWindow();
    L31:
        ArrayList<IWebDisplayController> r5 = this.mDisplayers;
        monitor-enter(r5);
        this.mDisplayers.add(r4);     // Catch: Throwable -> L36
        com.yy.base.logger.m.l("Web_WebController", "on webView added, current size:%d", new Object[]{Integer.valueOf(this.mDisplayers.size())});     // Catch: Throwable -> L36
        monitor-exit(r5);     // Catch: Throwable -> L36
        return;
    L36:
        th = move-exception;
        throw th;
    L30:
        r4.showWebWindow(false);
        goto L31
    L26:
        r3 = r7.defaultUa + this.mDefaultUa;
        goto L27
    L40:
        if (r7.isDelayShow == false) goto L42;
        r0.delayShowWebWindow();
    L43:
        com.yy.base.logger.m.l("Web_WebController", "use cached webView, originUrl:%s, url:%s", new Object[]{r0.getWebEnvSettings().originUrl, r0.getWebEnvSettings().url});
        return;
    L42:
        r0.showWebWindow(r0.getWebEnvSettings().webWindowAnimator);
        goto L43
    }

    @Override // com.yy.webservice.WebDisplayController.ICallBack
    public String myselfUserInfo() {
        IWebServiceCallBack r0 = this.mCallBack;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.myselfUserInfo();
    }

    @Override // com.yy.webservice.WebDisplayController.ICallBack
    public boolean nativeGetGameIsInstall(String r2) {
        IWebServiceCallBack r0 = this.mCallBack;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.nativeGetGameIsInstall(r2);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r1) {
        super.notify(r1);
    }

    @Override // com.yy.webservice.WebDisplayController.ICallBack
    public void onPermissionRequested(String r2, IWebViewPermissionCallback r3) {
        IWebServiceCallBack r0 = this.mCallBack;
        if (r0 == null) goto L6;
        r0.onPermissionRequested(r2, r3);
        return;
    }

    @Override // com.yy.webservice.WebDisplayController.ICallBack
    public void onWebBusinessCreated(IWebBusinessHandler r2) {
        IWebServiceCallBack r0 = this.mCallBack;
        if (r0 == null) goto L6;
        r0.onWebBusinessCreated(r2);
        return;
    }

    @Override // com.yy.webservice.WebDisplayController.ICallBack
    public void onWebBusinessDestroyed(IWebBusinessHandler r2) {
        IWebServiceCallBack r0 = this.mCallBack;
        if (r0 == null) goto L6;
        r0.onWebBusinessDestroyed(r2);
        return;
    }

    @Override // com.yy.webservice.WebDisplayController.ICallBack
    public void onWebHidden(IWebBusinessHandler r2) {
        IWebServiceCallBack r0 = this.mCallBack;
        if (r0 == null) goto L6;
        r0.onWebHidden(r2);
        return;
    }

    @Override // com.yy.webservice.WebDisplayController.ICallBack
    public void onWebShown(IWebBusinessHandler r4, boolean r5) {
        com.yy.base.logger.m.l("Web_WebController", "onWebShown webWindowFromCache:%d", new Object[]{Integer.valueOf(r5 ? 1 : 0)});
        IWebServiceCallBack r0 = this.mCallBack;
        if (r0 == null) goto L6;
        r0.onWebShown(r4, r5);
        return;
    }

    public void releaseCachedWebs(int r5) {
        int r0 = this.mCachedDisplayers.size();
        if (r0 > 0) goto L5;
        return;
    L5:
        IWebDisplayController r1 = null;
        if (l.t0 == true) goto L8;
        r1 = this.mCachedDisplayers.get(r0 - 1);
    L8:
        ArrayList r2 = new ArrayList(this.mCachedDisplayers.size());
        r2.addAll(this.mCachedDisplayers);
        Iterator r3 = r2.iterator();
    L10:
        if (r3.hasNext() == false) goto L15;
        IWebDisplayController r4 = (IWebDisplayController) r3.next();
        if (r4 == null) goto L10;
        if (r4 == r1) goto L10;
        r4.releaseCache();
        goto L10
    L15:
        this.mCachedDisplayers.clear();
        if (r1 == null) goto L18;
        this.mCachedDisplayers.add(r1);
    L18:
        Object[] r6 = new Object[4];
        r6[0] = Integer.valueOf(r5);
        r6[1] = Integer.valueOf(r0);
        r6[2] = Integer.valueOf(this.mCachedDisplayers.size());
        if (r1 != null) goto L21;
    L23:
        String r7 = "";
    L24:
        r6[3] = r7;
        com.yy.base.logger.m.l("Web_WebController", "releaseCachedWebs:%d, %d, %d, %s", r6);
        return;
    L21:
        if (r1.getWebEnvSettings() == null) goto L23;
        r7 = r1.getWebEnvSettings().url;
        goto L24
    }

    @Override // com.yy.webservice.WebDisplayController.ICallBack
    public String userToken() {
        IWebServiceCallBack r0 = this.mCallBack;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.userToken();
    }
}
