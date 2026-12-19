package com.tradplus.ads.common;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.tradplus.ads.common.util.Drawables;
import com.tradplus.ads.common.util.LogUtil;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes4.dex */
class BrowserWebViewClient extends WebViewClient {
    private static final EnumSet<UrlAction> SUPPORTED_URL_ACTIONS = null;
    private TPBrowser mTPBrowser;

    static {
        SUPPORTED_URL_ACTIONS = EnumSet.of(UrlAction.HANDLE_PHONE_SCHEME, new UrlAction[]{UrlAction.OPEN_APP_MARKET, UrlAction.OPEN_IN_APP_BROWSER, UrlAction.HANDLE_SHARE_TWEET, UrlAction.FOLLOW_DEEP_LINK_WITH_FALLBACK, UrlAction.FOLLOW_DEEP_LINK});
    }

    public BrowserWebViewClient(TPBrowser r1) {
        this.mTPBrowser = r1;
    }

    static /* synthetic */ TPBrowser access$000(BrowserWebViewClient r0) {
        return r0.mTPBrowser;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView r2, String r3) {
        super.onPageFinished(r2, r3);
        if (r2.canGoBack() == false) goto L5;
        Drawables r4 = Drawables.LEFT_ARROW;
    L6:
        Drawable r5 = r4.createDrawable(this.mTPBrowser);
        this.mTPBrowser.getBackButton().setImageDrawable(r5);
        if (r2.canGoForward() == false) goto L9;
        Drawables r6 = Drawables.RIGHT_ARROW;
    L10:
        Drawable r7 = r6.createDrawable(this.mTPBrowser);
        this.mTPBrowser.getForwardButton().setImageDrawable(r7);
        return;
    L9:
        r6 = Drawables.UNRIGHT_ARROW;
        goto L10
    L5:
        r4 = Drawables.UNLEFT_ARROW;
        goto L6
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView r1, String r2, Bitmap r3) {
        super.onPageStarted(r1, r2, r3);
        this.mTPBrowser.getForwardButton().setImageDrawable(Drawables.UNRIGHT_ARROW.createDrawable(this.mTPBrowser));
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView r1, int r2, String r3, String r4) {
        LogUtil.show("TPBrowser error: " + r3);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView r4, String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L7;
        return false;
    L7:
        return new UrlHandler.Builder().withSupportedUrlActions(SUPPORTED_URL_ACTIONS).withoutTPBrowser().withResultActions(new AnonymousClass1(this)).build().handleResolvedUrl(this.mTPBrowser.getApplicationContext(), r5, true, null);
    }
}
