package tv.athena.live.api.activitybar.service;

import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import java.util.HashMap;
import tv.athena.live.api.activitybar.bean.WebViewFeature;

/* JADX INFO: loaded from: classes12.dex */
public interface IWebViewFragment {
    void addJsApiModule(IJsApiModule r1);

    void addJsInterface(Object r1, String r2);

    Fragment getFragment();

    WebView getWebView();

    void hideLoading();

    void loadJavaScript(String r1, ValueCallback<String> r2);

    void loadUrl(String r1);

    void loadUrl(String r1, HashMap<String, String> r2);

    void setDownloadListener(DownloadListener r1);

    void setIJsSupportWebApi(IJsSupportWebApi r1);

    void setLocalUrl(String r1);

    void setWebViewFeature(WebViewFeature r1);

    void setWebViewUIClient(IWebViewUIClient r1);

    void showLoading();
}
