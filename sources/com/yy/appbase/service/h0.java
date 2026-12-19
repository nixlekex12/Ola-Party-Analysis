package com.yy.appbase.service;

import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.client.IWebBusinessCallBack;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.NotifyJs;
import com.yy.webservice.webpanel.IWebPanelCallback;
import com.yy.webservice.webpanel.IWebPanelManager;

/* JADX INFO: loaded from: classes5.dex */
public interface h0 extends com.hgrouter.service.b {
    void Ai(@NonNull JsEvent r1);

    void Ih(String r1, NotifyJs r2, String r3);

    void Ze(IWebBusinessCallBack r1);

    String je(String r1);

    com.yy.appbase.service.web.a ku(com.yy.appbase.service.web.b r1, WebView r2);

    @Deprecated
    void loadPureJs(String r1);

    void loadUrl(WebEnvSettings r1);

    IWebPanelManager ny(ViewGroup r1, @Nullable IWebPanelCallback r2);

    void sw(String r1, String r2);
}
