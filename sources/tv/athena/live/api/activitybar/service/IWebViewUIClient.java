package tv.athena.live.api.activitybar.service;

import android.graphics.Bitmap;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes12.dex */
public interface IWebViewUIClient {
    void onPageFinished(WebView r1, String r2);

    void onPageStarted(WebView r1, String r2, Bitmap r3);

    void onReceivedTitle(WebView r1, String r2);

    boolean shouldOverrideUrlLoading(WebView r1, String r2);
}
