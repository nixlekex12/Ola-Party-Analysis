package com.yy.webservice.webwindow.webview.js;

import android.webkit.JavascriptInterface;
import com.yy.webservice.event.parqam.IJsParam;
import com.yy.webservice.event.parqam.JsReturn;

/* JADX INFO: loaded from: classes10.dex */
public class YYJsInterface {
    private IJsInterfaceCallback mJsCallback;

    public YYJsInterface(IJsInterfaceCallback r1) {
        this.mJsCallback = r1;
    }

    @JavascriptInterface
    public String invoke(String r7, String r8, String r9, String r10) {
        IJsParam r11 = this.mJsCallback.callAppMethod(r7, r8, "yy_js_interface_context", r9, r10);
        if (r11 == null) goto L7;
        return r11.toJson();
    L7:
        return JsReturn.DEFAULT_ERROR_JSON;
    }
}
