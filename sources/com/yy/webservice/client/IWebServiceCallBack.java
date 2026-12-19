package com.yy.webservice.client;

import androidx.annotation.Nullable;
import com.yy.webservice.webwindow.webview.IWebIntentFilter;
import com.yy.webservice.webwindow.webview.IWebViewPermissionCallback;

/* JADX INFO: loaded from: classes10.dex */
public interface IWebServiceCallBack {
    String appInfo();

    @Nullable
    IWebIntentFilter getIntentFilter(String r1);

    String myselfUserInfo();

    boolean nativeGetGameIsInstall(String r1);

    void onPermissionRequested(String r1, IWebViewPermissionCallback r2);

    void onWebBusinessCreated(IWebBusinessHandler r1);

    void onWebBusinessDestroyed(IWebBusinessHandler r1);

    void onWebHidden(IWebBusinessHandler r1);

    void onWebShown(IWebBusinessHandler r1, boolean r2);

    String userToken();
}
