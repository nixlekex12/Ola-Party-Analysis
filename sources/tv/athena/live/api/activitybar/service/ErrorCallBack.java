package tv.athena.live.api.activitybar.service;

import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes12.dex */
public interface ErrorCallBack {
    void onError(int r1);

    void onReceivedSslError(WebView r1, SslErrorHandler r2, SslError r3);
}
