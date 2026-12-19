package com.yy.webservice.webwindow.webview;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.yy.webservice.event.parqam.IJsParam;

/* JADX INFO: loaded from: classes10.dex */
public interface ICallBack {
    String allSupportMethod();

    String appInfo();

    IJsParam callAppMethod(String r1, String r2, String r3, String r4, String r5);

    boolean enabledWebContentsDebugging();

    Activity getActivity();

    String getCurrentWebviewStyle();

    String getDefaultUA();

    @Nullable
    IWebIntentFilter getIntentFilter(String r1);

    void hideStatusView();

    String myselfUserInfo();

    boolean nativeGetGameIsInstall(String r1);

    void onDownloadStart(String r1, String r2, String r3, String r4, long r5);

    void onRefreshComplete(String r1, String r2);

    void requestExitWebView();

    void showLoading();

    void showNetError(String r1, int r2, String r3, String r4);

    String userToken();
}
